grammar gramatica;

program: linie+ EOF;

linie: VARIABILA ATRIBUIRE (INTREG|REAL|CARACTER|STRING) PUNCT_VIRGULA;

fragment LITERA_MICA : [a-z];
fragment LITERA_MARE : [A-Z];
fragment LITERA : LITERA_MICA | LITERA_MARE;
fragment CIFRA : [0-9];
fragment CIFRA_NENULA : [1-9];
fragment SEMN : ('+' | '-');

INTREG : SEMN? CIFRA_NENULA CIFRA* | '0';
REAL : INTREG PUNCT CIFRA* ('e' SEMN CIFRA_NENULA CIFRA*)?;

CARACTER : '\'' ~('\'') '\'';
STRING: '"' ~('"')+ '"';

VID: 'vid';

VARIABILA: LITERA (LITERA | CIFRA)*;

PLUS : '+';
MINUS : '-';
INMULTIRE : '*';
IMPARTIRE : '/';
PLUS_ATR : '+=';
INCREMENTARE : '++';
MINUS_ATR : '-=';
DECREMENTARE : '--';
INMULTIRE_ATR : '*=';
IMPARITRE_ATR : '=/';
PROCENT : '%';
PUTERE : '^';
MIC : '<';
MARE : '>';
MIC_EGAL : '<=';
MARE_EGAL : '>=';
AMPERSAND : '&';
DIEZ : '#';
PARANTEZA_D : '(';
PARANTEZA_I : ')';
ACOLADA_D : '{';
ACOLADA_I : '}';
DOUA_PUNCTE : ':';
PUNCT : '.';
ATRIBUIRE: '=';
VIRGULA : ',';
PUNCT_VIRGULA : ';';

SI : 'SI';
SAU : 'SAU';
NU : 'NU';
DIFERIT : 'DIFERIT';
EGAL : 'EGAL';

CITIRE : 'CITESTE';
SCRIERE : 'SCRIE';

DACA : 'DACA';
ALTFEL : 'ALTFEL';
PENTRU : 'PENTRU';
CAT_TIMP : 'CAT_TIMP';
EXECUTA : 'EXECUTA';
PANA_CAND : 'PANA_CAND';
SELECTARE : 'SELECTARE';
CAZ : 'CAZ';
INTRERUPE : 'INTRERUPE';

FUNCTIE : 'FUNCTIE';

COMENTARIU: '...' ~[\r\n]* -> skip;

SPATIU: (' ' | '\t' | '\n') -> skip;
