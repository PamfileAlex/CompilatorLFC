grammar gramatica;

fragment TIP_INT : 'intreg';
fragment TIP_REAL : 'real';
fragment TIP_CARACTER : 'character';
fragment TIP_SIR : 'sir';
fragment TIP_VID : 'vid';

fragment LITERA_MICA : [a-z];
fragment LITERA_MARE : [A-Z];
fragment LITERA : LITERA_MICA | LITERA_MARE;
fragment CIFRA : [0-9];
fragment CIFRA_NENULA : [1-9];
fragment SEMN : ('+' | '-');

declarareVariabila
 : TIP_DATA VARIABILA ATRIBUIRE expr PUNCT_VIRGULA
 | TIP_DATA VARIABILA PUNCT_VIRGULA
;

declarareFunctie
 : FUNCTIE VARIABILA PARANTEZA_D (TIP_DATA (DIEZ|AMPERSAND) VARIABILA)? PARANTEZA_I DOUA_PUNCTE TIP_DATA bloc
 ;
 
 apelareFunctie
 : VARIABILA PARANTEZA_D expr? PARANTEZA_I
 ;

INTREG
 : SEMN? CIFRA_NENULA CIFRA* | '0'
 ;

REAL
 : INTREG PUNCT CIFRA ('e' SEMN CIFRA_NENULA CIFRA)?
 ;

parsare
 : linie* EOF
 ;

bloc
 : ACOLADA_D (return_line|linie)* ACOLADA_I
 ;

return_line
: RETURN expr? PUNCT_VIRGULA
;

linie
 : declarareVariabila
 | bloc
 | declarareFunctie
 | apelareFunctie PUNCT_VIRGULA
 | atribuire
 | daca_parametrii
 | cat_timp_parametrii
 | scrie
 ;


atribuire
 : VARIABILA ATRIBUIRE expr PUNCT_VIRGULA
 | VARIABILA INCREMENTARE PUNCT_VIRGULA
 | VARIABILA DECREMENTARE PUNCT_VIRGULA
;

daca_parametrii
 : DACA bloc_conditie (ALTFEL DACA bloc_conditie)* (ALTFEL bloc_declaratii)?
 ;

bloc_conditie
 : expr bloc_declaratii
 ;

bloc_declaratii
 : bloc 
 | linie
 ;

cat_timp_parametrii
 : CAT_TIMP expr bloc_declaratii
 ;

scrie
 : SCRIERE expr PUNCT_VIRGULA
 ;

expr
 : MINUS expr
 | NU expr
 | expr op=(INMULTIRE | IMPARTIRE| PROCENT) expr
 | expr op=(PLUS | MINUS) expr
 | expr op=(MIC_EGAL |MARE_EGAL| MIC | MARE) expr
 | expr op=(EGAL | DIFERIT) expr
 | expr SI expr
 | expr SAU expr
 | atom
 ;

atom
 : PARANTEZA_D expr PARANTEZA_I
 | (INTREG | REAL)
 | VARIABILA
 | apelareFunctie
 | STRING
 ;

RETURN: 'returneaza';
SAU : '||';
SI : '&&';
NU : 'NU';
EGAL : '==';
DIFERIT : '!=';
MARE : '>';
MIC : '<';
MARE_EGAL : '>=';
MIC_EGAL : '<=';
PLUS : '+';
MINUS : '-';
INMULTIRE : '*';
IMPARTIRE : '/';
PLUS_ATR : '+=';
INCREMENTARE : '++';
MINUS_ATR : '-=';
DECREMENTARE : '--';
INMULTIRE_ATR : '*=';
IMPARITRE_ATR : '/=';
PROCENT : '%';
PUTERE : '^';

CITIRE : 'CITESTE';
SCRIERE : 'SCRIE';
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

TIP_DATA 
: TIP_INT | TIP_REAL | TIP_CARACTER | TIP_SIR | TIP_VID
;

VARIABILA
 : LITERA (LITERA | CIFRA)* 
 ;

STRING
 : '"' (~["\r\n] | '""')* '"'
 ;
SPACE
 : [ \t\r\n] -> skip
 ;
OTHER
 : . 
 ;