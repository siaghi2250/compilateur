================================================================================
            ALIRE - Rendu Final : Compilateur Calculette (MVàP)
================================================================================

Ce rendu final étend les capacités de la calculette pour en faire une version basique
de langage de programmation typé et structuré. Il s'appuie sur la base du 
deuxième rendu (variables, structures de contrôle) en y ajoutant la gestion 
des types, des fonctions et des ruptures de boucle.

--------------------------------------------------------------------------------
  NOUVEAUTÉS ET AMÉLIORATIONS
--------------------------------------------------------------------------------

* SUPPORT MULTI-TYPES (int, float, bool) ET CASTS:
  - Gestion native des flottants (FADD, FSUB, etc.). Un float occupe 2 mots.
  - Intégration du type booléen (True/False) pour les expressions logiques.
  - Cast explicite en mettant le type souhaité avant l'expression ((type)var)
  - Tolérance aux erreurs : Le compilateur gère les casts implicites (ex: 
    addition d'un int et d'un float) en injectant les opcodes ITOF/FTOI.
  - Émission de 'Warnings' sur la sortie d'erreur lors des conversions 
    automatiques pour prévenir l'utilisateur.

* CONTRÔLE DES BOUCLES (Break & Continue) :
  - Implémentation des instructions 'break' et 'continue'.
  - Utilisation d'une pile de labels (BoucleLabels) pour garantir que le 
    'continue' d'un 'for' saute correctement à l'étape d'incrémentation 
    et non au début de la boucle (évitant les boucles infinies).

* FACTORISATION ET GÉNÉRATION :
  - Le code de la grammaire a été factorisé avec des méthodes Java dédiées : 
    'genererSTORE', 'genererPUSH', 'caster' et 'genererComparaison'pour assurer
    une génération de code cohérente et lisible entre les différents types.

* FONCTIONS ET PORTÉE :
  - Définition de fonctions avec paramètres typés et valeur de retour.

--------------------------------------------------------------------------------
  TESTS ET VALIDATION (Benchmarks)
--------------------------------------------------------------------------------

Tous les benchmarks fournis lors du projet passent avec succès. 
Les preuves de bon fonctionnement pour les améliorations (Break, Continue, 
Casts) se trouvent dans le dossier 'benchmarks_ameliorations' :

benchmarks_ameliorations/
├── tests/                   # Fichiers sources de test (.txt)
│   ├── break_continue/      # Tests calc1 à calc6
│   └── casts_et_support/    # Test de types
└── resultats/               # Traces d'exécution complètes
    └── break_continue/      # Résultats des tests calc1 à calc6 
    └── casts_et_support/     #résultat du test de types

Chaque résultat contient le code généré, le log de l'assembleur et la 
trace finale de la pile d'exécution .

--------------------------------------------------------------------------------
  TESTER LA CALCULETTE
--------------------------------------------------------------------------------
Tout d'abord il faut se placer dans le répertoire : rendu_final$ et lancer les commandes suivantes :

1. Générer les fichiers ANTLR :
   antlr4 Calculette.g4

2. Compiler :
   javac *.java

3. Lancer la calculette :
   antlr4-grun Calculette calcul start -gui
   
Pour Lancer les benchmarks :
    LANG=C.utf8 tp-compil-autocor Calculette.g4 *.java



--------------------------------------------------------------------------------
  CE QUI N'A PAS ÉTÉ RÉALISÉ
--------------------------------------------------------------------------------

- Tableaux (non implémentés).
- Optimisations (détection et supression de code mort ou propagation de constantes etc...).
- Plus de tolérance  (réparer les faiblesses des humains etc...)
- Déclarations de fonctions locales (uniquement au niveau global).

================================================================================