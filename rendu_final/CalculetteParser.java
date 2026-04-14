// Generated from Calculette.g4 by ANTLR 4.9.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class CalculetteParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.9.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, NEWLINE=33, TYPEV=34, RETURN=35, BREAK=36, CONTINUE=37, FLOAT=38, 
		ENTIER=39, BOOL=40, IDENTIFIANT=41, WS=42, COMMENT_LINE=43, COMMENT_BLOCK=44, 
		UNMATCH=45;
	public static final int
		RULE_start = 0, RULE_calcul = 1, RULE_args = 2, RULE_params = 3, RULE_fonction = 4, 
		RULE_branchements = 5, RULE_boucles = 6, RULE_decl = 7, RULE_bloc = 8, 
		RULE_instruction = 9, RULE_finInstruction = 10, RULE_assignation = 11, 
		RULE_expr = 12;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "calcul", "args", "params", "fonction", "branchements", "boucles", 
			"decl", "bloc", "instruction", "finInstruction", "assignation", "expr"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "','", "'::'", "':='", "'('", "')'", "'{'", "'}'", "'if'", "'then'", 
			"'else'", "'while'", "'for'", "';'", "'='", "'get'", "'put'", "'++'", 
			"'--'", "'+'", "'-'", "'*'", "'/'", "'dcdc%'", "'<'", "'<='", "'>'", 
			"'>='", "'=='", "'!='", "'not'", "'and'", "'or'", null, null, "'return'", 
			"'break'", "'continue'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, "NEWLINE", "TYPEV", 
			"RETURN", "BREAK", "CONTINUE", "FLOAT", "ENTIER", "BOOL", "IDENTIFIANT", 
			"WS", "COMMENT_LINE", "COMMENT_BLOCK", "UNMATCH"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Calculette.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }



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
	        // bool -> int : même représentation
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

	public CalculetteParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}
	public static class StartContext extends ParserRuleContext {
		public CalculContext calcul() {
			return getRuleContext(CalculContext.class,0);
		}
		public TerminalNode EOF() { return getToken(CalculetteParser.EOF, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitStart(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(26);
			calcul();
			setState(27);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class CalculContext extends ParserRuleContext {
		public String code;
		public DeclContext decl;
		public FonctionContext fonction;
		public InstructionContext instruction;
		public List<DeclContext> decl() {
			return getRuleContexts(DeclContext.class);
		}
		public DeclContext decl(int i) {
			return getRuleContext(DeclContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public List<FonctionContext> fonction() {
			return getRuleContexts(FonctionContext.class);
		}
		public FonctionContext fonction(int i) {
			return getRuleContext(FonctionContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public CalculContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_calcul; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterCalcul(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitCalcul(this);
		}
	}

	public final CalculContext calcul() throws RecognitionException {
		CalculContext _localctx = new CalculContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_calcul);
		 ((CalculContext)_localctx).code =  new String(); 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(29);
					((CalculContext)_localctx).decl = decl();
					 _localctx.code += ((CalculContext)_localctx).decl.code; 
					}
					} 
				}
				setState(36);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			 _localctx.code += "  JUMP Start\n"; 
			setState(41);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(38);
					match(NEWLINE);
					}
					} 
				}
				setState(43);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(49);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TYPEV) {
				{
				{
				setState(44);
				((CalculContext)_localctx).fonction = fonction();
				 _localctx.code += ((CalculContext)_localctx).fonction.code; 
				}
				}
				setState(51);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(55);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(52);
					match(NEWLINE);
					}
					} 
				}
				setState(57);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			}
			 _localctx.code += "LABEL Start\n"; 
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << T__3) | (1L << T__5) | (1L << T__7) | (1L << T__10) | (1L << T__11) | (1L << T__12) | (1L << T__14) | (1L << T__15) | (1L << T__18) | (1L << T__19) | (1L << T__29) | (1L << NEWLINE) | (1L << RETURN) | (1L << BREAK) | (1L << CONTINUE) | (1L << FLOAT) | (1L << ENTIER) | (1L << BOOL) | (1L << IDENTIFIANT))) != 0)) {
				{
				{
				setState(59);
				((CalculContext)_localctx).instruction = instruction();
				 _localctx.code += ((CalculContext)_localctx).instruction.code; 
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			 _localctx.code += "  HALT\n"; 
			}
			_ctx.stop = _input.LT(-1);
			 System.out.println(_localctx.code); 
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ArgsContext extends ParserRuleContext {
		public String code;
		public int words;
		public ExprContext expr;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public ArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_args; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterArgs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitArgs(this);
		}
	}

	public final ArgsContext args() throws RecognitionException {
		ArgsContext _localctx = new ArgsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_args);
		 ((ArgsContext)_localctx).code =  new String(); ((ArgsContext)_localctx).words =  0; 
		int _la;
		try {
			setState(81);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__4:
				enterOuterAlt(_localctx, 1);
				{
				}
				break;
			case T__3:
			case T__18:
			case T__19:
			case T__29:
			case FLOAT:
			case ENTIER:
			case BOOL:
			case IDENTIFIANT:
				enterOuterAlt(_localctx, 2);
				{
				setState(70);
				((ArgsContext)_localctx).expr = expr(0);

				            ((ArgsContext)_localctx).code =  ((ArgsContext)_localctx).expr.code;
				            _localctx.words += VariableInfo.getSize(((ArgsContext)_localctx).expr.type);
				        
				setState(78);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__0) {
					{
					{
					setState(72);
					match(T__0);
					setState(73);
					((ArgsContext)_localctx).expr = expr(0);

					            _localctx.code += ((ArgsContext)_localctx).expr.code;
					            _localctx.words += VariableInfo.getSize(((ArgsContext)_localctx).expr.type);
					        
					}
					}
					setState(80);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ParamsContext extends ParserRuleContext {
		public Token IDENTIFIANT;
		public Token TYPEV;
		public List<TerminalNode> IDENTIFIANT() { return getTokens(CalculetteParser.IDENTIFIANT); }
		public TerminalNode IDENTIFIANT(int i) {
			return getToken(CalculetteParser.IDENTIFIANT, i);
		}
		public List<TerminalNode> TYPEV() { return getTokens(CalculetteParser.TYPEV); }
		public TerminalNode TYPEV(int i) {
			return getToken(CalculetteParser.TYPEV, i);
		}
		public ParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitParams(this);
		}
	}

	public final ParamsContext params() throws RecognitionException {
		ParamsContext _localctx = new ParamsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			((ParamsContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
			setState(84);
			match(T__1);
			setState(85);
			((ParamsContext)_localctx).TYPEV = match(TYPEV);

			            tablesSymboles.addParam((((ParamsContext)_localctx).IDENTIFIANT!=null?((ParamsContext)_localctx).IDENTIFIANT.getText():null), (((ParamsContext)_localctx).TYPEV!=null?((ParamsContext)_localctx).TYPEV.getText():null));
			        
			setState(94);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(87);
				match(T__0);
				setState(88);
				((ParamsContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(89);
				match(T__1);
				setState(90);
				((ParamsContext)_localctx).TYPEV = match(TYPEV);

				                tablesSymboles.addParam((((ParamsContext)_localctx).IDENTIFIANT!=null?((ParamsContext)_localctx).IDENTIFIANT.getText():null), (((ParamsContext)_localctx).TYPEV!=null?((ParamsContext)_localctx).TYPEV.getText():null));
				            
				}
				}
				setState(96);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FonctionContext extends ParserRuleContext {
		public String code;
		public Token TYPEV;
		public Token IDENTIFIANT;
		public DeclContext decl;
		public InstructionContext instruction;
		public TerminalNode TYPEV() { return getToken(CalculetteParser.TYPEV, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public ParamsContext params() {
			return getRuleContext(ParamsContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public List<DeclContext> decl() {
			return getRuleContexts(DeclContext.class);
		}
		public DeclContext decl(int i) {
			return getRuleContext(DeclContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public FonctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fonction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterFonction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitFonction(this);
		}
	}

	public final FonctionContext fonction() throws RecognitionException {
		FonctionContext _localctx = new FonctionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_fonction);

		    tablesSymboles.enterFunction();
		    ((FonctionContext)_localctx).code =  "";

		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			((FonctionContext)_localctx).TYPEV = match(TYPEV);
			setState(98);
			match(T__2);
			setState(99);
			((FonctionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);

			            tablesSymboles.addFunction((((FonctionContext)_localctx).IDENTIFIANT!=null?((FonctionContext)_localctx).IDENTIFIANT.getText():null), (((FonctionContext)_localctx).TYPEV!=null?((FonctionContext)_localctx).TYPEV.getText():null));
			        
			setState(101);
			match(T__3);
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIANT) {
				{
				setState(102);
				params();
				}
			}

			setState(105);
			match(T__4);
			setState(106);
			match(T__5);
			 ((FonctionContext)_localctx).code =  "LABEL " + (((FonctionContext)_localctx).IDENTIFIANT!=null?((FonctionContext)_localctx).IDENTIFIANT.getText():null) + "\n"; 
			setState(109);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				{
				setState(108);
				match(NEWLINE);
				}
				break;
			}
			setState(116);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(111);
					((FonctionContext)_localctx).decl = decl();
					 _localctx.code += ((FonctionContext)_localctx).decl.code; 
					}
					} 
				}
				setState(118);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}
			setState(122);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(119);
					match(NEWLINE);
					}
					} 
				}
				setState(124);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			}
			setState(130);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << T__3) | (1L << T__5) | (1L << T__7) | (1L << T__10) | (1L << T__11) | (1L << T__12) | (1L << T__14) | (1L << T__15) | (1L << T__18) | (1L << T__19) | (1L << T__29) | (1L << NEWLINE) | (1L << RETURN) | (1L << BREAK) | (1L << CONTINUE) | (1L << FLOAT) | (1L << ENTIER) | (1L << BOOL) | (1L << IDENTIFIANT))) != 0)) {
				{
				{
				setState(125);
				((FonctionContext)_localctx).instruction = instruction();
				 _localctx.code += ((FonctionContext)_localctx).instruction.code; 
				}
				}
				setState(132);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(133);
			match(T__6);
			setState(137);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(134);
					match(NEWLINE);
					}
					} 
				}
				setState(139);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			}
			 _localctx.code += "RETURN\n"; 
			}
			_ctx.stop = _input.LT(-1);

			    tablesSymboles.exitFunction();

		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class BranchementsContext extends ParserRuleContext {
		public String code;
		public ExprContext e;
		public InstructionContext a;
		public InstructionContext b;
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public BranchementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_branchements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterBranchements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitBranchements(this);
		}
	}

	public final BranchementsContext branchements() throws RecognitionException {
		BranchementsContext _localctx = new BranchementsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_branchements);
		try {
			setState(160);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(142);
				match(T__7);
				setState(143);
				match(T__3);
				setState(144);
				((BranchementsContext)_localctx).e = expr(0);
				setState(145);
				match(T__4);
				setState(146);
				match(T__8);
				setState(147);
				((BranchementsContext)_localctx).a = instruction();

				        String fin = newLabel();
				        ((BranchementsContext)_localctx).code =  caster(((BranchementsContext)_localctx).e.code, ((BranchementsContext)_localctx).e.type, "bool") + "JUMPF " + fin + "\n"
				              + ((BranchementsContext)_localctx).a.code + "LABEL " + fin + "\n";
				      
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(150);
				match(T__7);
				setState(151);
				match(T__3);
				setState(152);
				((BranchementsContext)_localctx).e = expr(0);
				setState(153);
				match(T__4);
				setState(154);
				match(T__8);
				setState(155);
				((BranchementsContext)_localctx).a = instruction();
				setState(156);
				match(T__9);
				setState(157);
				((BranchementsContext)_localctx).b = instruction();

				        String sinon = newLabel();
				        String fin   = newLabel();
				        ((BranchementsContext)_localctx).code =  caster(((BranchementsContext)_localctx).e.code, ((BranchementsContext)_localctx).e.type, "bool") + "JUMPF " + sinon + "\n"
				              + ((BranchementsContext)_localctx).a.code + "JUMP " + fin + "\n"
				              + "LABEL " + sinon + "\n" + ((BranchementsContext)_localctx).b.code + "LABEL " + fin + "\n";
				      
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class BouclesContext extends ParserRuleContext {
		public String code;
		public ExprContext e;
		public InstructionContext instruction;
		public AssignationContext a;
		public AssignationContext b;
		public InstructionContext instruction() {
			return getRuleContext(InstructionContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public List<AssignationContext> assignation() {
			return getRuleContexts(AssignationContext.class);
		}
		public AssignationContext assignation(int i) {
			return getRuleContext(AssignationContext.class,i);
		}
		public BouclesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_boucles; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterBoucles(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitBoucles(this);
		}
	}

	public final BouclesContext boucles() throws RecognitionException {
		BouclesContext _localctx = new BouclesContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_boucles);
		try {
			setState(182);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__10:
				enterOuterAlt(_localctx, 1);
				{
				setState(162);
				match(T__10);
				setState(163);
				match(T__3);
				setState(164);
				((BouclesContext)_localctx).e = expr(0);
				setState(165);
				match(T__4);

				            String deb = newLabel();
				            String fin = newLabel();
				            bouclePile.push(new BoucleLabels(deb,fin, null));
				        
				setState(167);
				((BouclesContext)_localctx).instruction = instruction();

				            BoucleLabels bl = bouclePile.pop();
				            ((BouclesContext)_localctx).code =  "LABEL " + bl.debLabel + "\n"
				                + caster(((BouclesContext)_localctx).e.code, ((BouclesContext)_localctx).e.type, "bool")
				                + "JUMPF " + bl.finLabel + "\n"
				                + ((BouclesContext)_localctx).instruction.code
				                + "JUMP " + bl.debLabel + "\n"
				                + "LABEL " + bl.finLabel + "\n";
				        
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 2);
				{
				setState(170);
				match(T__11);
				setState(171);
				match(T__3);
				setState(172);
				((BouclesContext)_localctx).a = assignation();
				setState(173);
				match(T__12);
				setState(174);
				((BouclesContext)_localctx).e = expr(0);
				setState(175);
				match(T__12);
				setState(176);
				((BouclesContext)_localctx).b = assignation();
				setState(177);
				match(T__4);

				            String deb  = newLabel();
				            String fin  = newLabel();
				            String incr = newLabel();   //en cas de continue pour passer à la suite du code et ne pas revenir au label de début pour évité une boucle infinie
				            bouclePile.push(new BoucleLabels(deb, fin, incr));
				        
				setState(179);
				((BouclesContext)_localctx).instruction = instruction();

				            BoucleLabels bl = bouclePile.pop();
				            ((BouclesContext)_localctx).code =  ((BouclesContext)_localctx).a.code
				                    + "LABEL " + bl.debLabel  + "\n"
				                    + caster(((BouclesContext)_localctx).e.code, ((BouclesContext)_localctx).e.type, "bool")
				                    + "JUMPF " + bl.finLabel  + "\n"
				                    + ((BouclesContext)_localctx).instruction.code
				                    + "LABEL " + bl.incrLabel + "\n"   
				                    + ((BouclesContext)_localctx).b.code
				                    + "JUMP "  + bl.debLabel  + "\n"
				                    + "LABEL " + bl.finLabel  + "\n";
				        
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class DeclContext extends ParserRuleContext {
		public String code;
		public Token IDENTIFIANT;
		public Token TYPEV;
		public ExprContext expr;
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public TerminalNode TYPEV() { return getToken(CalculetteParser.TYPEV, 0); }
		public FinInstructionContext finInstruction() {
			return getRuleContext(FinInstructionContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public DeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitDecl(this);
		}
	}

	public final DeclContext decl() throws RecognitionException {
		DeclContext _localctx = new DeclContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_decl);
		try {
			setState(198);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(184);
				((DeclContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(185);
				match(T__1);
				setState(186);
				((DeclContext)_localctx).TYPEV = match(TYPEV);
				setState(187);
				finInstruction();

				            tablesSymboles.addVarDecl((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null), (((DeclContext)_localctx).TYPEV!=null?((DeclContext)_localctx).TYPEV.getText():null));
				            ((DeclContext)_localctx).code =  (((DeclContext)_localctx).TYPEV!=null?((DeclContext)_localctx).TYPEV.getText():null).equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(190);
				((DeclContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(191);
				match(T__13);
				setState(192);
				((DeclContext)_localctx).expr = expr(0);
				setState(193);
				match(T__1);
				setState(194);
				((DeclContext)_localctx).TYPEV = match(TYPEV);
				setState(195);
				finInstruction();

				            tablesSymboles.addVarDecl((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null), (((DeclContext)_localctx).TYPEV!=null?((DeclContext)_localctx).TYPEV.getText():null));
				            ((DeclContext)_localctx).code =  (((DeclContext)_localctx).TYPEV!=null?((DeclContext)_localctx).TYPEV.getText():null).equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
				            VariableInfo vi = tablesSymboles.getVar((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null));
				            _localctx.code += caster(((DeclContext)_localctx).expr.code, ((DeclContext)_localctx).expr.type, (((DeclContext)_localctx).TYPEV!=null?((DeclContext)_localctx).TYPEV.getText():null));
				            _localctx.code += genererSTORE(vi);
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class BlocContext extends ParserRuleContext {
		public String code;
		public InstructionContext i;
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public BlocContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterBloc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitBloc(this);
		}
	}

	public final BlocContext bloc() throws RecognitionException {
		BlocContext _localctx = new BlocContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_bloc);
		 ((BlocContext)_localctx).code =  new String(); 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(200);
			match(T__5);
			setState(206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << T__3) | (1L << T__5) | (1L << T__7) | (1L << T__10) | (1L << T__11) | (1L << T__12) | (1L << T__14) | (1L << T__15) | (1L << T__18) | (1L << T__19) | (1L << T__29) | (1L << NEWLINE) | (1L << RETURN) | (1L << BREAK) | (1L << CONTINUE) | (1L << FLOAT) | (1L << ENTIER) | (1L << BOOL) | (1L << IDENTIFIANT))) != 0)) {
				{
				{
				setState(201);
				((BlocContext)_localctx).i = instruction();
				 _localctx.code += ((BlocContext)_localctx).i.code; 
				}
				}
				setState(208);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(209);
			match(T__6);
			setState(213);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(210);
					match(NEWLINE);
					}
					} 
				}
				setState(215);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class InstructionContext extends ParserRuleContext {
		public String code;
		public ExprContext expr;
		public BranchementsContext branchements;
		public BouclesContext boucles;
		public BlocContext bloc;
		public Token IDENTIFIANT;
		public ExprContext e;
		public AssignationContext assignation;
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public FinInstructionContext finInstruction() {
			return getRuleContext(FinInstructionContext.class,0);
		}
		public BranchementsContext branchements() {
			return getRuleContext(BranchementsContext.class,0);
		}
		public BouclesContext boucles() {
			return getRuleContext(BouclesContext.class,0);
		}
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public TerminalNode BREAK() { return getToken(CalculetteParser.BREAK, 0); }
		public TerminalNode CONTINUE() { return getToken(CalculetteParser.CONTINUE, 0); }
		public AssignationContext assignation() {
			return getRuleContext(AssignationContext.class,0);
		}
		public TerminalNode RETURN() { return getToken(CalculetteParser.RETURN, 0); }
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitInstruction(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_instruction);
		try {
			setState(263);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(216);
				((InstructionContext)_localctx).expr = expr(0);
				setState(217);
				finInstruction();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).expr.code;
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(220);
				((InstructionContext)_localctx).branchements = branchements();
				 ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).branchements.code; 
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(223);
				((InstructionContext)_localctx).boucles = boucles();
				 ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).boucles.code; 
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(226);
				((InstructionContext)_localctx).bloc = bloc();
				 ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).bloc.code; 
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(229);
				match(T__14);
				setState(230);
				match(T__3);
				setState(231);
				((InstructionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(232);
				match(T__4);
				setState(233);
				finInstruction();

				            VariableInfo vi = tablesSymboles.getVar((((InstructionContext)_localctx).IDENTIFIANT!=null?((InstructionContext)_localctx).IDENTIFIANT.getText():null));
				            String readInst = vi.type.equals("float") ? "READF\n" : "READ\n";
				            ((InstructionContext)_localctx).code =  readInst + genererSTORE(vi);
				        
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(236);
				match(BREAK);
				setState(237);
				finInstruction();

				        if (bouclePile.isEmpty()) {
				            System.err.println("Erreur: 'break' en dehors d'une boucle");
				            ((InstructionContext)_localctx).code =  "";
				        } else {
				            ((InstructionContext)_localctx).code =  "JUMP " + bouclePile.peek().finLabel + "\n";
				        }
				      
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(240);
				match(CONTINUE);
				setState(241);
				finInstruction();

				        if (bouclePile.isEmpty()) {
				            System.err.println("Erreur: 'continue' en dehors d'une boucle");
				            ((InstructionContext)_localctx).code =  "";
				        } else {
				            BoucleLabels bl = bouclePile.peek();
				            String cible = (bl.incrLabel != null) ? bl.incrLabel : bl.debLabel;
				            ((InstructionContext)_localctx).code =  "JUMP " + cible + "\n";
				        }
				    
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(244);
				match(T__15);
				setState(245);
				match(T__3);
				setState(246);
				((InstructionContext)_localctx).e = expr(0);
				setState(247);
				match(T__4);
				setState(248);
				finInstruction();

				            if (((InstructionContext)_localctx).e.type.equals("float"))
				                ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).e.code + "WRITEF\nFREE 2\n";
				            else
				                ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).e.code + "WRITE\nPOP\n";
				        
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(251);
				((InstructionContext)_localctx).assignation = assignation();
				setState(252);
				finInstruction();
				 ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).assignation.code; 
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(255);
				finInstruction();
				 ((InstructionContext)_localctx).code =  ""; 
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(258);
				match(RETURN);
				setState(259);
				((InstructionContext)_localctx).expr = expr(0);
				setState(260);
				finInstruction();

				            VariableInfo adrRetour = tablesSymboles.getReturn();
				            ((InstructionContext)_localctx).code =  caster(((InstructionContext)_localctx).expr.code, ((InstructionContext)_localctx).expr.type, adrRetour.type)
				                  + genererSTORE(adrRetour) + "RETURN\n";
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FinInstructionContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public FinInstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finInstruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterFinInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitFinInstruction(this);
		}
	}

	public final FinInstructionContext finInstruction() throws RecognitionException {
		FinInstructionContext _localctx = new FinInstructionContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_finInstruction);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(266); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(265);
					_la = _input.LA(1);
					if ( !(_la==T__12 || _la==NEWLINE) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(268); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class AssignationContext extends ParserRuleContext {
		public String code;
		public Token IDENTIFIANT;
		public ExprContext expr;
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public AssignationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterAssignation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitAssignation(this);
		}
	}

	public final AssignationContext assignation() throws RecognitionException {
		AssignationContext _localctx = new AssignationContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_assignation);
		try {
			setState(281);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(270);
				((AssignationContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(271);
				match(T__13);
				setState(272);
				((AssignationContext)_localctx).expr = expr(0);

				            VariableInfo vi = tablesSymboles.getVar((((AssignationContext)_localctx).IDENTIFIANT!=null?((AssignationContext)_localctx).IDENTIFIANT.getText():null));
				            ((AssignationContext)_localctx).code =  caster(((AssignationContext)_localctx).expr.code, ((AssignationContext)_localctx).expr.type, vi.type);
				            _localctx.code += genererSTORE(vi);
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(275);
				((AssignationContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(276);
				match(T__16);

				            VariableInfo vi = tablesSymboles.getVar((((AssignationContext)_localctx).IDENTIFIANT!=null?((AssignationContext)_localctx).IDENTIFIANT.getText():null));
				            ((AssignationContext)_localctx).code =  genererPUSH(vi) + "PUSHI 1\nADD\n" + genererSTORE(vi);
				        
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(278);
				((AssignationContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(279);
				match(T__17);

				            VariableInfo vi = tablesSymboles.getVar((((AssignationContext)_localctx).IDENTIFIANT!=null?((AssignationContext)_localctx).IDENTIFIANT.getText():null));
				            ((AssignationContext)_localctx).code =  genererPUSH(vi) + "PUSHI 1\nSUB\n" + genererSTORE(vi);
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExprContext extends ParserRuleContext {
		public String code;
		public String type;
		public ExprContext a;
		public ExprContext e;
		public Token ENTIER;
		public Token FLOAT;
		public Token BOOL;
		public Token IDENTIFIANT;
		public ArgsContext args;
		public Token TYPEV;
		public Token op;
		public ExprContext b;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode ENTIER() { return getToken(CalculetteParser.ENTIER, 0); }
		public TerminalNode FLOAT() { return getToken(CalculetteParser.FLOAT, 0); }
		public TerminalNode BOOL() { return getToken(CalculetteParser.BOOL, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}
		public TerminalNode TYPEV() { return getToken(CalculetteParser.TYPEV, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitExpr(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 24;
		enterRecursionRule(_localctx, 24, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				{
				setState(284);
				match(T__3);
				setState(285);
				((ExprContext)_localctx).e = expr(0);
				setState(286);
				match(T__4);
				 ((ExprContext)_localctx).code =  ((ExprContext)_localctx).e.code; ((ExprContext)_localctx).type =  ((ExprContext)_localctx).e.type; 
				}
				break;
			case 2:
				{
				setState(289);
				((ExprContext)_localctx).ENTIER = match(ENTIER);
				 ((ExprContext)_localctx).code =  "PUSHI " + (((ExprContext)_localctx).ENTIER!=null?((ExprContext)_localctx).ENTIER.getText():null) + "\n"; ((ExprContext)_localctx).type =  "int"; 
				}
				break;
			case 3:
				{
				setState(291);
				((ExprContext)_localctx).FLOAT = match(FLOAT);
				 ((ExprContext)_localctx).code =  "PUSHF " + (((ExprContext)_localctx).FLOAT!=null?((ExprContext)_localctx).FLOAT.getText():null)  + "\n"; ((ExprContext)_localctx).type =  "float"; 
				}
				break;
			case 4:
				{
				setState(293);
				((ExprContext)_localctx).BOOL = match(BOOL);
				 ((ExprContext)_localctx).code =  "PUSHI " + ((((ExprContext)_localctx).BOOL!=null?((ExprContext)_localctx).BOOL.getText():null).equals("False") ? "0" : "1") + "\n"; ((ExprContext)_localctx).type =  "bool"; 
				}
				break;
			case 5:
				{
				setState(295);
				((ExprContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(296);
				match(T__3);
				setState(297);
				((ExprContext)_localctx).args = args();
				setState(298);
				match(T__4);

				        String retType = tablesSymboles.getFunction((((ExprContext)_localctx).IDENTIFIANT!=null?((ExprContext)_localctx).IDENTIFIANT.getText():null));
				        ((ExprContext)_localctx).type =  retType;
				        ((ExprContext)_localctx).code =  retType.equals("float") ? "PUSHF 0.0\n" : "PUSHI 0\n";
				        _localctx.code += ((ExprContext)_localctx).args.code;
				        _localctx.code += "CALL " + (((ExprContext)_localctx).IDENTIFIANT!=null?((ExprContext)_localctx).IDENTIFIANT.getText():null) + "\n";
				        if (((ExprContext)_localctx).args.words > 0)
				            _localctx.code += "FREE " + ((ExprContext)_localctx).args.words + "\n";
				      
				}
				break;
			case 6:
				{
				setState(301);
				((ExprContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);

				        VariableInfo vi = tablesSymboles.getVar((((ExprContext)_localctx).IDENTIFIANT!=null?((ExprContext)_localctx).IDENTIFIANT.getText():null));
				        ((ExprContext)_localctx).code =  genererPUSH(vi);
				        ((ExprContext)_localctx).type =  vi.type;
				      
				}
				break;
			case 7:
				{
				setState(303);
				match(T__3);
				setState(304);
				((ExprContext)_localctx).TYPEV = match(TYPEV);
				setState(305);
				match(T__4);
				setState(306);
				((ExprContext)_localctx).e = expr(14);

				        ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).e.code, ((ExprContext)_localctx).e.type, (((ExprContext)_localctx).TYPEV!=null?((ExprContext)_localctx).TYPEV.getText():null));
				        ((ExprContext)_localctx).type =  (((ExprContext)_localctx).TYPEV!=null?((ExprContext)_localctx).TYPEV.getText():null);
				      
				}
				break;
			case 8:
				{
				setState(309);
				match(T__18);
				setState(310);
				((ExprContext)_localctx).e = expr(13);
				 ((ExprContext)_localctx).code =  ((ExprContext)_localctx).e.code; ((ExprContext)_localctx).type =  ((ExprContext)_localctx).e.type; 
				}
				break;
			case 9:
				{
				setState(313);
				match(T__19);
				setState(314);
				((ExprContext)_localctx).e = expr(12);

				        if (((ExprContext)_localctx).e.type.equals("float"))
				            ((ExprContext)_localctx).code =  "PUSHF 0.0\n" + ((ExprContext)_localctx).e.code + "FSUB\n";
				        else
				            ((ExprContext)_localctx).code =  "PUSHI 0\n"   + ((ExprContext)_localctx).e.code + "SUB\n";
				        ((ExprContext)_localctx).type =  ((ExprContext)_localctx).e.type;
				      
				}
				break;
			case 10:
				{
				setState(317);
				match(T__29);
				setState(318);
				((ExprContext)_localctx).a = expr(3);

				        ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).a.code, ((ExprContext)_localctx).a.type, "bool") + "PUSHI 0\nEQUAL\n";
				        ((ExprContext)_localctx).type =  "bool";
				      
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(375);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(373);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(323);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(324);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << T__20) | (1L << T__21) | (1L << T__22))) != 0)) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(325);
						((ExprContext)_localctx).b = expr(12);

						                  ((ExprContext)_localctx).type =  (((ExprContext)_localctx).a.type.equals("float") || ((ExprContext)_localctx).b.type.equals("float")) ? "float" : "int";
						                  ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).a.code, ((ExprContext)_localctx).a.type, _localctx.type);
						                  _localctx.code += caster(((ExprContext)_localctx).b.code, ((ExprContext)_localctx).b.type, _localctx.type);
						                  if (_localctx.type.equals("float")) {
						                      if ((((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("*"))      _localctx.code += "FMUL\n";
						                      else if ((((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("/")) _localctx.code += "FDIV\n";
						                      else                           _localctx.code += "MOD\n";
						                  } else {
						                      if ((((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("*"))      _localctx.code += "MUL\n";
						                      else if ((((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("/")) _localctx.code += "DIV\n";
						                      else                           _localctx.code += "MOD\n";
						                  }
						                
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(328);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(329);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__18 || _la==T__19) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(330);
						((ExprContext)_localctx).b = expr(11);

						                  ((ExprContext)_localctx).type =  (((ExprContext)_localctx).a.type.equals("float") || ((ExprContext)_localctx).b.type.equals("float")) ? "float" : "int";
						                  ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).a.code, ((ExprContext)_localctx).a.type, _localctx.type);
						                  _localctx.code += caster(((ExprContext)_localctx).b.code, ((ExprContext)_localctx).b.type, _localctx.type);
						                  if (_localctx.type.equals("float"))
						                      _localctx.code += (((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("+") ? "FADD\n" : "FSUB\n";
						                  else
						                      _localctx.code += (((ExprContext)_localctx).op!=null?((ExprContext)_localctx).op.getText():null).equals("+") ? "ADD\n"  : "SUB\n";
						                
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(333);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(334);
						match(T__23);
						setState(335);
						((ExprContext)_localctx).b = expr(10);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"INF",   "FINF");   ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(338);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(339);
						match(T__24);
						setState(340);
						((ExprContext)_localctx).b = expr(9);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"INFEQ", "FINFEQ"); ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 5:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(343);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(344);
						match(T__25);
						setState(345);
						((ExprContext)_localctx).b = expr(8);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"SUP",   "FSUP");   ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 6:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(348);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(349);
						match(T__26);
						setState(350);
						((ExprContext)_localctx).b = expr(7);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"SUPEQ", "FSUPEQ"); ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 7:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(353);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(354);
						match(T__27);
						setState(355);
						((ExprContext)_localctx).b = expr(6);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"EQUAL", "FEQUAL"); ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 8:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(358);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(359);
						match(T__28);
						setState(360);
						((ExprContext)_localctx).b = expr(5);
						 ((ExprContext)_localctx).code =  genererComparaison(((ExprContext)_localctx).a.code,((ExprContext)_localctx).a.type,((ExprContext)_localctx).b.code,((ExprContext)_localctx).b.type,"NEQ",   "FNEQ");   ((ExprContext)_localctx).type = "bool"; 
						}
						break;
					case 9:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(363);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(364);
						match(T__30);
						setState(365);
						((ExprContext)_localctx).b = expr(3);

						                  ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).a.code, ((ExprContext)_localctx).a.type, "bool") + caster(((ExprContext)_localctx).b.code, ((ExprContext)_localctx).b.type, "bool");
						                  _localctx.code += "MUL\nPUSHI 1\nEQUAL\n";
						                  ((ExprContext)_localctx).type =  "bool";
						                
						}
						break;
					case 10:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(368);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(369);
						match(T__31);
						setState(370);
						((ExprContext)_localctx).b = expr(2);

						                  ((ExprContext)_localctx).code =  caster(((ExprContext)_localctx).a.code, ((ExprContext)_localctx).a.type, "bool") + caster(((ExprContext)_localctx).b.code, ((ExprContext)_localctx).b.type, "bool");
						                  _localctx.code += "ADD\nPUSHI 1\nSUPEQ\n";
						                  ((ExprContext)_localctx).type =  "bool";
						                
						}
						break;
					}
					} 
				}
				setState(377);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 12:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 11);
		case 1:
			return precpred(_ctx, 10);
		case 2:
			return precpred(_ctx, 9);
		case 3:
			return precpred(_ctx, 8);
		case 4:
			return precpred(_ctx, 7);
		case 5:
			return precpred(_ctx, 6);
		case 6:
			return precpred(_ctx, 5);
		case 7:
			return precpred(_ctx, 4);
		case 8:
			return precpred(_ctx, 2);
		case 9:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3/\u017d\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\3\2\3\2\3\2\3\3\3\3\3\3\7\3#\n\3\f\3\16"+
		"\3&\13\3\3\3\3\3\7\3*\n\3\f\3\16\3-\13\3\3\3\3\3\3\3\7\3\62\n\3\f\3\16"+
		"\3\65\13\3\3\3\7\38\n\3\f\3\16\3;\13\3\3\3\3\3\3\3\3\3\7\3A\n\3\f\3\16"+
		"\3D\13\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\7\4O\n\4\f\4\16\4R\13\4\5"+
		"\4T\n\4\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\7\5_\n\5\f\5\16\5b\13\5\3"+
		"\6\3\6\3\6\3\6\3\6\3\6\5\6j\n\6\3\6\3\6\3\6\3\6\5\6p\n\6\3\6\3\6\3\6\7"+
		"\6u\n\6\f\6\16\6x\13\6\3\6\7\6{\n\6\f\6\16\6~\13\6\3\6\3\6\3\6\7\6\u0083"+
		"\n\6\f\6\16\6\u0086\13\6\3\6\3\6\7\6\u008a\n\6\f\6\16\6\u008d\13\6\3\6"+
		"\3\6\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3"+
		"\7\3\7\5\7\u00a3\n\7\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3"+
		"\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\5\b\u00b9\n\b\3\t\3\t\3\t\3\t\3\t\3\t\3"+
		"\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\5\t\u00c9\n\t\3\n\3\n\3\n\3\n\7\n\u00cf"+
		"\n\n\f\n\16\n\u00d2\13\n\3\n\3\n\7\n\u00d6\n\n\f\n\16\n\u00d9\13\n\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\5\13\u010a\n\13\3\f\6\f\u010d\n\f\r\f\16\f\u010e"+
		"\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\5\r\u011c\n\r\3\16\3\16\3"+
		"\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3"+
		"\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3"+
		"\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\5\16\u0144\n\16\3\16\3\16\3\16"+
		"\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16"+
		"\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16"+
		"\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16"+
		"\3\16\3\16\3\16\3\16\3\16\7\16\u0178\n\16\f\16\16\16\u017b\13\16\3\16"+
		"\2\3\32\17\2\4\6\b\n\f\16\20\22\24\26\30\32\2\5\4\2\17\17##\3\2\27\31"+
		"\3\2\25\26\2\u01a2\2\34\3\2\2\2\4$\3\2\2\2\6S\3\2\2\2\bU\3\2\2\2\nc\3"+
		"\2\2\2\f\u00a2\3\2\2\2\16\u00b8\3\2\2\2\20\u00c8\3\2\2\2\22\u00ca\3\2"+
		"\2\2\24\u0109\3\2\2\2\26\u010c\3\2\2\2\30\u011b\3\2\2\2\32\u0143\3\2\2"+
		"\2\34\35\5\4\3\2\35\36\7\2\2\3\36\3\3\2\2\2\37 \5\20\t\2 !\b\3\1\2!#\3"+
		"\2\2\2\"\37\3\2\2\2#&\3\2\2\2$\"\3\2\2\2$%\3\2\2\2%\'\3\2\2\2&$\3\2\2"+
		"\2\'+\b\3\1\2(*\7#\2\2)(\3\2\2\2*-\3\2\2\2+)\3\2\2\2+,\3\2\2\2,\63\3\2"+
		"\2\2-+\3\2\2\2./\5\n\6\2/\60\b\3\1\2\60\62\3\2\2\2\61.\3\2\2\2\62\65\3"+
		"\2\2\2\63\61\3\2\2\2\63\64\3\2\2\2\649\3\2\2\2\65\63\3\2\2\2\668\7#\2"+
		"\2\67\66\3\2\2\28;\3\2\2\29\67\3\2\2\29:\3\2\2\2:<\3\2\2\2;9\3\2\2\2<"+
		"B\b\3\1\2=>\5\24\13\2>?\b\3\1\2?A\3\2\2\2@=\3\2\2\2AD\3\2\2\2B@\3\2\2"+
		"\2BC\3\2\2\2CE\3\2\2\2DB\3\2\2\2EF\b\3\1\2F\5\3\2\2\2GT\3\2\2\2HI\5\32"+
		"\16\2IP\b\4\1\2JK\7\3\2\2KL\5\32\16\2LM\b\4\1\2MO\3\2\2\2NJ\3\2\2\2OR"+
		"\3\2\2\2PN\3\2\2\2PQ\3\2\2\2QT\3\2\2\2RP\3\2\2\2SG\3\2\2\2SH\3\2\2\2T"+
		"\7\3\2\2\2UV\7+\2\2VW\7\4\2\2WX\7$\2\2X`\b\5\1\2YZ\7\3\2\2Z[\7+\2\2[\\"+
		"\7\4\2\2\\]\7$\2\2]_\b\5\1\2^Y\3\2\2\2_b\3\2\2\2`^\3\2\2\2`a\3\2\2\2a"+
		"\t\3\2\2\2b`\3\2\2\2cd\7$\2\2de\7\5\2\2ef\7+\2\2fg\b\6\1\2gi\7\6\2\2h"+
		"j\5\b\5\2ih\3\2\2\2ij\3\2\2\2jk\3\2\2\2kl\7\7\2\2lm\7\b\2\2mo\b\6\1\2"+
		"np\7#\2\2on\3\2\2\2op\3\2\2\2pv\3\2\2\2qr\5\20\t\2rs\b\6\1\2su\3\2\2\2"+
		"tq\3\2\2\2ux\3\2\2\2vt\3\2\2\2vw\3\2\2\2w|\3\2\2\2xv\3\2\2\2y{\7#\2\2"+
		"zy\3\2\2\2{~\3\2\2\2|z\3\2\2\2|}\3\2\2\2}\u0084\3\2\2\2~|\3\2\2\2\177"+
		"\u0080\5\24\13\2\u0080\u0081\b\6\1\2\u0081\u0083\3\2\2\2\u0082\177\3\2"+
		"\2\2\u0083\u0086\3\2\2\2\u0084\u0082\3\2\2\2\u0084\u0085\3\2\2\2\u0085"+
		"\u0087\3\2\2\2\u0086\u0084\3\2\2\2\u0087\u008b\7\t\2\2\u0088\u008a\7#"+
		"\2\2\u0089\u0088\3\2\2\2\u008a\u008d\3\2\2\2\u008b\u0089\3\2\2\2\u008b"+
		"\u008c\3\2\2\2\u008c\u008e\3\2\2\2\u008d\u008b\3\2\2\2\u008e\u008f\b\6"+
		"\1\2\u008f\13\3\2\2\2\u0090\u0091\7\n\2\2\u0091\u0092\7\6\2\2\u0092\u0093"+
		"\5\32\16\2\u0093\u0094\7\7\2\2\u0094\u0095\7\13\2\2\u0095\u0096\5\24\13"+
		"\2\u0096\u0097\b\7\1\2\u0097\u00a3\3\2\2\2\u0098\u0099\7\n\2\2\u0099\u009a"+
		"\7\6\2\2\u009a\u009b\5\32\16\2\u009b\u009c\7\7\2\2\u009c\u009d\7\13\2"+
		"\2\u009d\u009e\5\24\13\2\u009e\u009f\7\f\2\2\u009f\u00a0\5\24\13\2\u00a0"+
		"\u00a1\b\7\1\2\u00a1\u00a3\3\2\2\2\u00a2\u0090\3\2\2\2\u00a2\u0098\3\2"+
		"\2\2\u00a3\r\3\2\2\2\u00a4\u00a5\7\r\2\2\u00a5\u00a6\7\6\2\2\u00a6\u00a7"+
		"\5\32\16\2\u00a7\u00a8\7\7\2\2\u00a8\u00a9\b\b\1\2\u00a9\u00aa\5\24\13"+
		"\2\u00aa\u00ab\b\b\1\2\u00ab\u00b9\3\2\2\2\u00ac\u00ad\7\16\2\2\u00ad"+
		"\u00ae\7\6\2\2\u00ae\u00af\5\30\r\2\u00af\u00b0\7\17\2\2\u00b0\u00b1\5"+
		"\32\16\2\u00b1\u00b2\7\17\2\2\u00b2\u00b3\5\30\r\2\u00b3\u00b4\7\7\2\2"+
		"\u00b4\u00b5\b\b\1\2\u00b5\u00b6\5\24\13\2\u00b6\u00b7\b\b\1\2\u00b7\u00b9"+
		"\3\2\2\2\u00b8\u00a4\3\2\2\2\u00b8\u00ac\3\2\2\2\u00b9\17\3\2\2\2\u00ba"+
		"\u00bb\7+\2\2\u00bb\u00bc\7\4\2\2\u00bc\u00bd\7$\2\2\u00bd\u00be\5\26"+
		"\f\2\u00be\u00bf\b\t\1\2\u00bf\u00c9\3\2\2\2\u00c0\u00c1\7+\2\2\u00c1"+
		"\u00c2\7\20\2\2\u00c2\u00c3\5\32\16\2\u00c3\u00c4\7\4\2\2\u00c4\u00c5"+
		"\7$\2\2\u00c5\u00c6\5\26\f\2\u00c6\u00c7\b\t\1\2\u00c7\u00c9\3\2\2\2\u00c8"+
		"\u00ba\3\2\2\2\u00c8\u00c0\3\2\2\2\u00c9\21\3\2\2\2\u00ca\u00d0\7\b\2"+
		"\2\u00cb\u00cc\5\24\13\2\u00cc\u00cd\b\n\1\2\u00cd\u00cf\3\2\2\2\u00ce"+
		"\u00cb\3\2\2\2\u00cf\u00d2\3\2\2\2\u00d0\u00ce\3\2\2\2\u00d0\u00d1\3\2"+
		"\2\2\u00d1\u00d3\3\2\2\2\u00d2\u00d0\3\2\2\2\u00d3\u00d7\7\t\2\2\u00d4"+
		"\u00d6\7#\2\2\u00d5\u00d4\3\2\2\2\u00d6\u00d9\3\2\2\2\u00d7\u00d5\3\2"+
		"\2\2\u00d7\u00d8\3\2\2\2\u00d8\23\3\2\2\2\u00d9\u00d7\3\2\2\2\u00da\u00db"+
		"\5\32\16\2\u00db\u00dc\5\26\f\2\u00dc\u00dd\b\13\1\2\u00dd\u010a\3\2\2"+
		"\2\u00de\u00df\5\f\7\2\u00df\u00e0\b\13\1\2\u00e0\u010a\3\2\2\2\u00e1"+
		"\u00e2\5\16\b\2\u00e2\u00e3\b\13\1\2\u00e3\u010a\3\2\2\2\u00e4\u00e5\5"+
		"\22\n\2\u00e5\u00e6\b\13\1\2\u00e6\u010a\3\2\2\2\u00e7\u00e8\7\21\2\2"+
		"\u00e8\u00e9\7\6\2\2\u00e9\u00ea\7+\2\2\u00ea\u00eb\7\7\2\2\u00eb\u00ec"+
		"\5\26\f\2\u00ec\u00ed\b\13\1\2\u00ed\u010a\3\2\2\2\u00ee\u00ef\7&\2\2"+
		"\u00ef\u00f0\5\26\f\2\u00f0\u00f1\b\13\1\2\u00f1\u010a\3\2\2\2\u00f2\u00f3"+
		"\7\'\2\2\u00f3\u00f4\5\26\f\2\u00f4\u00f5\b\13\1\2\u00f5\u010a\3\2\2\2"+
		"\u00f6\u00f7\7\22\2\2\u00f7\u00f8\7\6\2\2\u00f8\u00f9\5\32\16\2\u00f9"+
		"\u00fa\7\7\2\2\u00fa\u00fb\5\26\f\2\u00fb\u00fc\b\13\1\2\u00fc\u010a\3"+
		"\2\2\2\u00fd\u00fe\5\30\r\2\u00fe\u00ff\5\26\f\2\u00ff\u0100\b\13\1\2"+
		"\u0100\u010a\3\2\2\2\u0101\u0102\5\26\f\2\u0102\u0103\b\13\1\2\u0103\u010a"+
		"\3\2\2\2\u0104\u0105\7%\2\2\u0105\u0106\5\32\16\2\u0106\u0107\5\26\f\2"+
		"\u0107\u0108\b\13\1\2\u0108\u010a\3\2\2\2\u0109\u00da\3\2\2\2\u0109\u00de"+
		"\3\2\2\2\u0109\u00e1\3\2\2\2\u0109\u00e4\3\2\2\2\u0109\u00e7\3\2\2\2\u0109"+
		"\u00ee\3\2\2\2\u0109\u00f2\3\2\2\2\u0109\u00f6\3\2\2\2\u0109\u00fd\3\2"+
		"\2\2\u0109\u0101\3\2\2\2\u0109\u0104\3\2\2\2\u010a\25\3\2\2\2\u010b\u010d"+
		"\t\2\2\2\u010c\u010b\3\2\2\2\u010d\u010e\3\2\2\2\u010e\u010c\3\2\2\2\u010e"+
		"\u010f\3\2\2\2\u010f\27\3\2\2\2\u0110\u0111\7+\2\2\u0111\u0112\7\20\2"+
		"\2\u0112\u0113\5\32\16\2\u0113\u0114\b\r\1\2\u0114\u011c\3\2\2\2\u0115"+
		"\u0116\7+\2\2\u0116\u0117\7\23\2\2\u0117\u011c\b\r\1\2\u0118\u0119\7+"+
		"\2\2\u0119\u011a\7\24\2\2\u011a\u011c\b\r\1\2\u011b\u0110\3\2\2\2\u011b"+
		"\u0115\3\2\2\2\u011b\u0118\3\2\2\2\u011c\31\3\2\2\2\u011d\u011e\b\16\1"+
		"\2\u011e\u011f\7\6\2\2\u011f\u0120\5\32\16\2\u0120\u0121\7\7\2\2\u0121"+
		"\u0122\b\16\1\2\u0122\u0144\3\2\2\2\u0123\u0124\7)\2\2\u0124\u0144\b\16"+
		"\1\2\u0125\u0126\7(\2\2\u0126\u0144\b\16\1\2\u0127\u0128\7*\2\2\u0128"+
		"\u0144\b\16\1\2\u0129\u012a\7+\2\2\u012a\u012b\7\6\2\2\u012b\u012c\5\6"+
		"\4\2\u012c\u012d\7\7\2\2\u012d\u012e\b\16\1\2\u012e\u0144\3\2\2\2\u012f"+
		"\u0130\7+\2\2\u0130\u0144\b\16\1\2\u0131\u0132\7\6\2\2\u0132\u0133\7$"+
		"\2\2\u0133\u0134\7\7\2\2\u0134\u0135\5\32\16\20\u0135\u0136\b\16\1\2\u0136"+
		"\u0144\3\2\2\2\u0137\u0138\7\25\2\2\u0138\u0139\5\32\16\17\u0139\u013a"+
		"\b\16\1\2\u013a\u0144\3\2\2\2\u013b\u013c\7\26\2\2\u013c\u013d\5\32\16"+
		"\16\u013d\u013e\b\16\1\2\u013e\u0144\3\2\2\2\u013f\u0140\7 \2\2\u0140"+
		"\u0141\5\32\16\5\u0141\u0142\b\16\1\2\u0142\u0144\3\2\2\2\u0143\u011d"+
		"\3\2\2\2\u0143\u0123\3\2\2\2\u0143\u0125\3\2\2\2\u0143\u0127\3\2\2\2\u0143"+
		"\u0129\3\2\2\2\u0143\u012f\3\2\2\2\u0143\u0131\3\2\2\2\u0143\u0137\3\2"+
		"\2\2\u0143\u013b\3\2\2\2\u0143\u013f\3\2\2\2\u0144\u0179\3\2\2\2\u0145"+
		"\u0146\f\r\2\2\u0146\u0147\t\3\2\2\u0147\u0148\5\32\16\16\u0148\u0149"+
		"\b\16\1\2\u0149\u0178\3\2\2\2\u014a\u014b\f\f\2\2\u014b\u014c\t\4\2\2"+
		"\u014c\u014d\5\32\16\r\u014d\u014e\b\16\1\2\u014e\u0178\3\2\2\2\u014f"+
		"\u0150\f\13\2\2\u0150\u0151\7\32\2\2\u0151\u0152\5\32\16\f\u0152\u0153"+
		"\b\16\1\2\u0153\u0178\3\2\2\2\u0154\u0155\f\n\2\2\u0155\u0156\7\33\2\2"+
		"\u0156\u0157\5\32\16\13\u0157\u0158\b\16\1\2\u0158\u0178\3\2\2\2\u0159"+
		"\u015a\f\t\2\2\u015a\u015b\7\34\2\2\u015b\u015c\5\32\16\n\u015c\u015d"+
		"\b\16\1\2\u015d\u0178\3\2\2\2\u015e\u015f\f\b\2\2\u015f\u0160\7\35\2\2"+
		"\u0160\u0161\5\32\16\t\u0161\u0162\b\16\1\2\u0162\u0178\3\2\2\2\u0163"+
		"\u0164\f\7\2\2\u0164\u0165\7\36\2\2\u0165\u0166\5\32\16\b\u0166\u0167"+
		"\b\16\1\2\u0167\u0178\3\2\2\2\u0168\u0169\f\6\2\2\u0169\u016a\7\37\2\2"+
		"\u016a\u016b\5\32\16\7\u016b\u016c\b\16\1\2\u016c\u0178\3\2\2\2\u016d"+
		"\u016e\f\4\2\2\u016e\u016f\7!\2\2\u016f\u0170\5\32\16\5\u0170\u0171\b"+
		"\16\1\2\u0171\u0178\3\2\2\2\u0172\u0173\f\3\2\2\u0173\u0174\7\"\2\2\u0174"+
		"\u0175\5\32\16\4\u0175\u0176\b\16\1\2\u0176\u0178\3\2\2\2\u0177\u0145"+
		"\3\2\2\2\u0177\u014a\3\2\2\2\u0177\u014f\3\2\2\2\u0177\u0154\3\2\2\2\u0177"+
		"\u0159\3\2\2\2\u0177\u015e\3\2\2\2\u0177\u0163\3\2\2\2\u0177\u0168\3\2"+
		"\2\2\u0177\u016d\3\2\2\2\u0177\u0172\3\2\2\2\u0178\u017b\3\2\2\2\u0179"+
		"\u0177\3\2\2\2\u0179\u017a\3\2\2\2\u017a\33\3\2\2\2\u017b\u0179\3\2\2"+
		"\2\33$+\639BPS`iov|\u0084\u008b\u00a2\u00b8\u00c8\u00d0\u00d7\u0109\u010e"+
		"\u011b\u0143\u0177\u0179";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}