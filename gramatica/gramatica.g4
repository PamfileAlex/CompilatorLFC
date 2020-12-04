grammar gramatica;

program: linie+ EOF;

linie: VARIABILA EGAL (INTREG|REAL|CARACTER|STRING) PUNCT_VIRGULA;

fragment LITERA_MICA : [a-z];
fragment LITERA_MARE : [A-Z];
fragment LITERA : LITERA_MICA | LITERA_MARE;
fragment CIFRA : [0-9];
fragment CIFRA_NENULA : [1-9];
fragment SEMN : ('+' | '-');

PUNCT : '.';

INTREG : SEMN? CIFRA_NENULA CIFRA* | '0';
REAL : INTREG PUNCT CIFRA* ('e' SEMN CIFRA_NENULA CIFRA*)?;

CARACTER : '\'' ~('\'') '\'';
STRING: '"' ~('"')+ '"';

VID: 'vid';

VARIABILA: LITERA (LITERA | CIFRA)*;

+ : '+';
- : '-';
* : '*';
/ : '/';
= : '=';
+= : '+=';
++ : '++';
-= : '-=';
-- : '--';
*= : '*=';
/= : '=/';
% : '%';
^ : '^';
< : '<';
> : '>';
<= : '<=';
>= : '>=';
& : '&';
# : '#';

EGAL: '=';

VIRGULA : ',';

PUNCT_VIRGULA : ';';

COMENTARIU: '...' ~[\r\n]* -> skip;

SPATIU: (' ' | '\t' | '\n') -> skip;
