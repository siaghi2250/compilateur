grammar Calculette;

@members {

    private TablesSymboles tablesSymboles = new TablesSymboles();

    private int _cur_label = 1;
    private String newLabel() { return "Label"+(_cur_label++); }

    private String genererPUSH(VariableInfo vi) {
        String inst = (vi.scope == VariableInfo.Scope.GLOBAL) ? "PUSHG " : "PUSHL ";
        String code = inst + vi.address + "\n";
        if (vi.type.equals("float"))
            code += inst + (vi.address + 1) + "\n";
        return code;
    }

    private String genererSTORE(VariableInfo vi) {
        String inst = (vi.scope == VariableInfo.Scope.GLOBAL) ? "STOREG " : "STOREL ";
        if (vi.type.equals("float"))
            return inst + (vi.address + 1) + "\n" + inst + vi.address + "\n";
        return inst + vi.address + "\n";
    }

    private String caster(String code, String fromType, String toType) {
        if (fromType.equals(toType)) return code;

        if (toType.equals("float") && (fromType.equals("int") || fromType.equals("bool"))) {
            System.err.println("Warning : cast " + fromType + " -> float");
            return code + "ITOF\n";
        }
        if (toType.equals("int") && fromType.equals("float")) {
            System.err.println("Warning : cast float -> int");
            return code + "FTOI\n";
        }
        if (toType.equals("bool") && fromType.equals("float")) {
            System.err.println("Warning : cast float -> bool");
            return code + "PUSHF 0.0\nFNEQ\n";
        }
        if (toType.equals("bool") && fromType.equals("int")) {
            System.err.println("Warning : cast int -> bool");
            return code + "PUSHI 0\nNEQ\n";
        }
        return code;
    }

    private String genererComparaison(String codeA, String typeA, String codeB, String typeB, String opInt, String opFloat) {
        String t = (typeA.equals("float") || typeB.equals("float")) ? "float" : "int";
        return caster(codeA, typeA, t)
            + caster(codeB, typeB, t)
            + (t.equals("float") ? opFloat : opInt) + "\n";
    }

    private static class BoucleLabels {
    String debLabel;
    String finLabel;
    String incrLabel; // null pour while, label incrément pour for

    public BoucleLabels(String debut, String fin, String incr) {
        this.debLabel  = debut;
        this.finLabel  = fin;
        this.incrLabel = incr;
    }
}
    private java.util.Stack<BoucleLabels>  bouclePile = new java.util.Stack<>();
}

start : calcul EOF;
calcul returns [ String code ]
@init{ $code = new String(); }
@after{ System.out.println($code); }
    :   (decl { $code += $decl.code; })*
        { $code += "  JUMP Start\n"; }
        NEWLINE*

        (fonction { $code += $fonction.code; })*
        NEWLINE*

        { $code += "LABEL Start\n"; }
        (instruction { $code += $instruction.code; })*

        { $code += "  HALT\n"; }
    ;

args returns [ String code, int words ]
@init{ $code = new String(); $words = 0; }
    :   // cas vide
    | expr
        {
            $code = $expr.code;
            $words += VariableInfo.getSize($expr.type);
        }
        ( ',' expr
        {
            $code += $expr.code;
            $words += VariableInfo.getSize($expr.type);
        }
        )*
    ;

params
    : IDENTIFIANT '::' TYPEV
        {
            tablesSymboles.addParam($IDENTIFIANT.text, $TYPEV.text);
        }
        ( ',' IDENTIFIANT '::' TYPEV
            {
                tablesSymboles.addParam($IDENTIFIANT.text, $TYPEV.text);
            }
        )*
    ;

fonction returns [ String code ]
@init{
    tablesSymboles.enterFunction();
    $code = "";
}
@after{
    tablesSymboles.exitFunction();
}
    : TYPEV ':=' IDENTIFIANT
        {
            tablesSymboles.addFunction($IDENTIFIANT.text, $TYPEV.text);
        }
        '(' params? ')'
        '{'
        { $code = "LABEL " + $IDENTIFIANT.text + "\n"; }

        NEWLINE?
        (decl { $code += $decl.code; })*
        NEWLINE*
        (instruction { $code += $instruction.code; })*
        '}'
        NEWLINE*
        { $code += "RETURN\n"; }
    ;

branchements returns [String code]
    : 'if' '(' e=expr ')' 'then' a=instruction {
        String fin = newLabel();
        $code = caster($e.code, $e.type, "bool") + "JUMPF " + fin + "\n"
              + $a.code + "LABEL " + fin + "\n";
      }
    | 'if' '(' e=expr ')' 'then' a=instruction 'else' b=instruction {
        String sinon = newLabel();
        String fin   = newLabel();
        $code = caster($e.code, $e.type, "bool") + "JUMPF " + sinon + "\n"
              + $a.code + "JUMP " + fin + "\n"
              + "LABEL " + sinon + "\n" + $b.code + "LABEL " + fin + "\n";
      }
    ;

boucles returns [String code]
    : 'while' '(' e=expr ')'
        {
            String deb = newLabel();
            String fin = newLabel();
            bouclePile.push(new BoucleLabels(deb,fin, null));
        }
        instruction
        {
            BoucleLabels bl = bouclePile.pop();
            $code = "LABEL " + bl.debLabel + "\n"
                + caster($e.code, $e.type, "bool")
                + "JUMPF " + bl.finLabel + "\n"
                + $instruction.code
                + "JUMP " + bl.debLabel + "\n"
                + "LABEL " + bl.finLabel + "\n";
        }
    | 'for' '(' a=assignation ';' e=expr ';' b=assignation ')'
        {
            String deb  = newLabel();
            String fin  = newLabel();
            String incr = newLabel();   //en cas de continue pour passer à la suite du code et ne pas revenir au label de début pour évité une boucle infinie
            bouclePile.push(new BoucleLabels(deb, fin, incr));
        }
        instruction
        {
            BoucleLabels bl = bouclePile.pop();
            $code = $a.code
                    + "LABEL " + bl.debLabel  + "\n"
                    + caster($e.code, $e.type, "bool")
                    + "JUMPF " + bl.finLabel  + "\n"
                    + $instruction.code
                    + "LABEL " + bl.incrLabel + "\n"   
                    + $b.code
                    + "JUMP "  + bl.debLabel  + "\n"
                    + "LABEL " + bl.finLabel  + "\n";
        }
    ;

decl returns [ String code ]
    : IDENTIFIANT '::' TYPEV finInstruction
        {
            tablesSymboles.addVarDecl($IDENTIFIANT.text, $TYPEV.text);
            $code = $TYPEV.text.equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
        }
    | IDENTIFIANT '=' expr '::' TYPEV finInstruction
        {
            tablesSymboles.addVarDecl($IDENTIFIANT.text, $TYPEV.text);
            $code = $TYPEV.text.equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            $code += caster($expr.code, $expr.type, $TYPEV.text);
            $code += genererSTORE(vi);
        }
    ;

bloc returns [ String code ]
@init{ $code = new String(); }
    : '{'
         (i=instruction { $code += $i.code; })*
      '}'
      NEWLINE*
    ;

instruction returns [ String code ]
    : expr finInstruction
        {
            $code = $expr.code;
        }
    | branchements { $code = $branchements.code; }
    | boucles      { $code = $boucles.code; }
    | bloc         { $code = $bloc.code; }
    | 'get' '(' IDENTIFIANT ')' finInstruction
        {
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            String readInst = vi.type.equals("float") ? "READF\n" : "READ\n";
            $code = readInst + genererSTORE(vi);
        }

    | BREAK finInstruction {
        if (bouclePile.isEmpty()) {
            System.err.println("Erreur: 'break' en dehors d'une boucle");
            $code = "";
        } else {
            $code = "JUMP " + bouclePile.peek().finLabel + "\n";
        }
      }
    | CONTINUE finInstruction {
        if (bouclePile.isEmpty()) {
            System.err.println("Erreur: 'continue' en dehors d'une boucle");
            $code = "";
        } else {
            BoucleLabels bl = bouclePile.peek();
            String cible = (bl.incrLabel != null) ? bl.incrLabel : bl.debLabel;
            $code = "JUMP " + cible + "\n";
        }
    }

    | 'put' '(' e=expr ')' finInstruction
        {
            if ($e.type.equals("float"))
                $code = $e.code + "WRITEF\nFREE 2\n";
            else
                $code = $e.code + "WRITE\nPOP\n";
        }

    | assignation finInstruction { $code = $assignation.code; }

    | finInstruction { $code = ""; }

    | RETURN expr finInstruction
        {
            VariableInfo adrRetour = tablesSymboles.getReturn();
            $code = $expr.code
                   + genererSTORE(adrRetour) 
                   + "RETURN\n";
        }
    ;

finInstruction : ( NEWLINE | ';' )+ ;

assignation returns [ String code ]
    : IDENTIFIANT '=' expr
        {
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            $code = caster($expr.code, $expr.type, vi.type);
            $code += genererSTORE(vi);
        }
    | IDENTIFIANT '++'
        {
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            $code = genererPUSH(vi) + "PUSHI 1\nADD\n" + genererSTORE(vi);
        }
    | IDENTIFIANT '--'
        {
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            $code = genererPUSH(vi) + "PUSHI 1\nSUB\n" + genererSTORE(vi);
        }
    ;

expr returns [String code, String type]

    :'(' e=expr ')' { $code = $e.code; $type = $e.type; }
    | ENTIER         { $code = "PUSHI " + $ENTIER.text + "\n"; $type = "int"; }
    | FLOAT          { $code = "PUSHF " + $FLOAT.text  + "\n"; $type = "float"; }
    | BOOL           { $code = "PUSHI " + ($BOOL.text.equals("False") ? "0" : "1") + "\n"; $type = "bool"; }
    | IDENTIFIANT '(' args ')' {
        String retType = tablesSymboles.getFunction($IDENTIFIANT.text);
        $type = retType;
        $code  = retType.equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
        $code += $args.code;
        $code += "CALL " + $IDENTIFIANT.text + "\n";
        if ($args.words > 0)
            $code += "FREE " + $args.words + "\n";
      }
    | IDENTIFIANT {
        VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
        $code = genererPUSH(vi);
        $type = vi.type;
      }

    | '(' TYPEV ')' e=expr {
        $code = caster($e.code, $e.type, $TYPEV.text);
        $type = $TYPEV.text;
      }

    | '+' e=expr { $code = $e.code; $type = $e.type; }
    | '-' e=expr {
        if ($e.type.equals("float"))
            $code = "PUSHF 0.0\n" + $e.code + "FSUB\n";
        else
            $code = "PUSHI 0\n"   + $e.code + "SUB\n";
        $type = $e.type;
      }

    | a=expr op=('*' | '/' | '%') b=expr {
        $type = ($a.type.equals("float") || $b.type.equals("float")) ? "float" : "int";
        $code = caster($a.code, $a.type, $type);
        $code += caster($b.code, $b.type, $type);
        if ($type.equals("float")) {
            if ($op.text.equals("*"))      $code += "FMUL\n";
            else if ($op.text.equals("/")) $code += "FDIV\n";
            else                           $code += "MOD\n";
        } else {
            if ($op.text.equals("*"))      $code += "MUL\n";
            else if ($op.text.equals("/")) $code += "DIV\n";
            else                           $code += "MOD\n";
        }
      }

    | a=expr op=('+' | '-') b=expr {
        $type = ($a.type.equals("float") || $b.type.equals("float")) ? "float" : "int";
        $code = caster($a.code, $a.type, $type);
        $code += caster($b.code, $b.type, $type);
        if ($type.equals("float"))
            $code += $op.text.equals("+") ? "FADD\n" : "FSUB\n";
        else
            $code += $op.text.equals("+") ? "ADD\n"  : "SUB\n";
      }

    | a=expr '<'  b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"INF",   "FINF");   $type="bool"; }
    | a=expr '<=' b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"INFEQ", "FINFEQ"); $type="bool"; }
    | a=expr '>'  b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"SUP",   "FSUP");   $type="bool"; }
    | a=expr '>=' b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"SUPEQ", "FSUPEQ"); $type="bool"; }
    | a=expr '==' b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"EQUAL", "FEQUAL"); $type="bool"; }
    | a=expr '!=' b=expr { $code = genererComparaison($a.code,$a.type,$b.code,$b.type,"NEQ",   "FNEQ");   $type="bool"; }

    | 'not' a=expr {
        $code = caster($a.code, $a.type, "bool") + "PUSHI 0\nEQUAL\n";
        $type = "bool";
      }
    | a=expr 'and' b=expr {
        $code = caster($a.code, $a.type, "bool") + caster($b.code, $b.type, "bool");
        $code += "MUL\nPUSHI 1\nEQUAL\n";
        $type = "bool";
      }
    | a=expr 'or' b=expr {
        $code = caster($a.code, $a.type, "bool") + caster($b.code, $b.type, "bool");
        $code += "ADD\nPUSHI 1\nSUPEQ\n";
        $type = "bool";
      }
    ;


// Lexer


NEWLINE : '\r'? '\n' ;

TYPEV : 'int' | 'float' | 'bool' ;

RETURN : 'return' ;
BREAK   : 'break' ;
CONTINUE: 'continue' ;
FLOAT : ('0'..'9')+ '.' ('0'..'9')* ;
ENTIER : ('0'..'9')+ ;
BOOL : 'True' | 'False';
IDENTIFIANT : ('a'..'z' | 'A'..'Z' | '_')('a'..'z' | 'A'..'Z' | '_' | '0'..'9')* ;

WS : (' ' | '\t')+ -> skip ;

COMMENT_LINE  : '//' ~[\r\n]* -> skip ;
COMMENT_BLOCK : '/*' .*? '*/' -> skip ;

UNMATCH : . -> skip ;