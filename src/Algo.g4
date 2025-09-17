grammar Algo;

program: lexicon function ;

lexicon: (ID ':' TYPE LF)* ;

function: FONCTION ID '(' arg_list_def ')' (':' TYPE)? LF DÉBUT LF code (return LF)? FIN ;

arg_list_def: (ID ':' TYPE (',' ID ':' TYPE)* )? ;

code: (statement LF)* ;

return: RETOURNE expression ;

statement
	: assign
	| expression
	| if
	| while
	| for ;

assign: lvalue FLÈCHE_GAUCHE expression ;

lvalue: ID ;

if: SI expression ALORS LF code (SINON SI expression ALORS LF code)* (SINON LF code)? FSI ;

while: TANT_QUE expression FAIRE LF code FTQ ;

for: POUR ID DE expression À expression FAIRE LF code FPOUR ;

expression
	: '(' expression ')'
	| lvalue
	| NOMBRE
	| fun_call
	| sign=('+' | '-') expression
	| expression op=('*' | '/') expression
	| expression op=('+' | '-') expression
	| expression op=('=' | '!=' | '≠' | '<' | '<=' | '≤' | '>' | '>=' | '≥') expression
	| NON expression
	| expression ET expression
	| expression OU expression ;

fun_call: ID '(' arg_list ')' ;

arg_list: (expression (',' expression)*)? ;

FLÈCHE_GAUCHE: '<-' | '←' ;
FONCTION: 'fonction' ;
TYPE: 'entier' | 'chaîne' ;
NON: 'non' ;
ET: 'et' ;
OU: 'ou' ;
DÉBUT: 'début' ;
FIN: 'fin' ;
FSI: 'fsi' ;
FTQ: 'ftq' ;
FPOUR: 'fpour' ;
RETOURNE: 'retourne' ;
SI: 'si' ;
ALORS: 'alors' ;
SINON: 'sinon' ;
TANT_QUE: 'tant que' ;
POUR: 'pour' ;
FAIRE: 'faire' ;
DE: 'de' ;
À: 'à' ;
LF: '\n'+ ;
ID: [\p{Alpha}\p{General_Category=Other_Letter}_] [\p{Alnum}\p{General_Category=Other_Letter}_]* ;
NOMBRE : [0-9]+ ;
COMMENTAIRE : '/*' .*? '*/' -> skip;
WS : [ \t\r]+ -> skip ;
