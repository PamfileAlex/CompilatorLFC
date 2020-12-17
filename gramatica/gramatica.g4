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
 | incrementari_decrementari
 | cat_timp_parametrii
 | pentru_parametri
 | selectare_parametri
 | executa_pana_cand_parametri
 | scrie
 | INTRERUPE
 | PUNCT_VIRGULA
 ;


atribuire
 : VARIABILA ATRIBUIRE expr PUNCT_VIRGULA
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

pentru_parametri
 : PENTRU PARANTEZA_D (pentru_initializari)* PUNCT_VIRGULA (pentru_conditii)* PUNCT_VIRGULA (pentru_incrementari)* PARANTEZA_I ACOLADA_D (linie)* ACOLADA_I
 ; 

 pentru_conditii
 : (declarareVariabila | expr)
 ;

 pentru_initializari
 : (TIP_DATA)? VARIABILA ATRIBUIRE (INTREG | REAL) (VIRGULA)?
 ; 

 pentru_incrementari
 : incrementari_decrementari VIRGULA?
 ;

 incrementari_decrementari
 : VARIABILA INCREMENTARE
 | VARIABILA DECREMENTARE
 | INCREMENTARE VARIABILA 
 | DECREMENTARE VARIABILA 
 | VARIABILA (PLUS_ATR | MINUS_ATR | INMULTIRE_ATR | IMPARTIRE_ATR | ATRIBUIRE) ((operatie_algebrica? PARANTEZA_D operatie_numere PARANTEZA_I)+ | INTREG | REAL)
 ;

 operatie_numere
 : (INTREG|REAL) (operatie_algebrica (INTREG|REAL))*
 ;
 
 operatie_algebrica
 : PLUS | MINUS | INMULTIRE | IMPARTIRE | PUTERE | PROCENT
 ;

selectare_parametri
 : SELECTARE PARANTEZA_D (VARIABILA | INTREG) PARANTEZA_I ACOLADA_D bloc_caz_selectare* caz_implicit_selectare? ACOLADA_I
 ;

bloc_caz_selectare
 : CAZ INTREG DOUA_PUNCTE linie* INTRERUPE PUNCT_VIRGULA
 ;

caz_implicit_selectare
 : IMPLICIT DOUA_PUNCTE linie* INTRERUPE PUNCT_VIRGULA
 ;
 
executa_pana_cand_parametri
 : EXECUTA bloc PANA_CAND expr PUNCT_VIRGULA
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
IMPARTIRE_ATR : '/=';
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
IMPLICIT : 'IMPLICIT';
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