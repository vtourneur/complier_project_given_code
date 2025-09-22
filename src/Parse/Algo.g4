grammar Algo;

algo: LF? (function LF)+ ;

lexicon: LEXIQUE LF (declaration (',' | LF))* ;

function: lexicon? FONCTION ID '(' argListDef ')' (':' type)? LF DÉBUT LF code FIN ;

argListDef: (declaration (',' declaration)*)? ;

code: (statement LF)* ;

statement
	: assign      # StatAssignation
	| declaration # StatDeclaration
	| expression  # StatExpression
	| if          # StatIf
	| while       # StatWhile
	| for         # StatFor
	| return      # StatReturn
	;

assign: ID FLÈCHE_GAUCHE expression ;

declaration: ID ':' type ;

type
	: BOOLÉEN # TypeBoolean
	| ENTIER  # TypeInteger
	| RÉEL    # TypeFloat
	| CHAÎNE  # TypeString
	;

if: SI expression ALORS LF code (SINON LF code)? FSI ;

while: TANT_QUE expression FAIRE LF code FTQ ;

for: POUR ID DE expression À expression FAIRE LF code FPOUR ;

return: RETOURNE expression ;

expression
	: '(' expression ')'                                 # ExprParen
	| ID                                                 # ExprID
	| bool=(VRAI | FAUX)                                 # ExprBooleanLiteral
	| NOMBRE_ENTIER                                      # ExprIntegerLiteral
	| NOMBRE_RÉEL                                        # ExprFloatLiteral
	| CHAÎNE_LIT                                         # ExprStringLiteral
	| funCall                                            # ExprFunctionCall
	| sign=('+' | '-') expression                        # ExprSign
	| expression op=('*' | '÷' | 'mod' | '/') expression # ExprMultBinOp
	| expression op=('+' | '-') expression               # ExprAddBinOp
	| expression op=('=' | '!=' | '≠'
		| '<' | '<=' | '≤' | '>' | '>='
		| '≥') expression                                  # ExprComp
	| NON expression                                     # ExprLogicalNot
	| expression ET expression                           # ExprLogicalAnd
	| expression OU expression                           # ExprLogicalOr
	;

funCall: ID '(' argList ')' ;

argList: (expression (',' expression)*)? ;

FLÈCHE_GAUCHE: '<-' | '←' ;
LEXIQUE: 'lexique' ;
FONCTION: 'fonction' ;
BOOLÉEN: 'booléen' ;
ENTIER: 'entier' ;
RÉEL: 'réel' ;
CHAÎNE: 'chaîne' ;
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
VRAI: 'vrai' ;
FAUX: 'faux' ;
NOMBRE_ENTIER : [0-9]+ ;
NOMBRE_RÉEL : [0-9]+'.'[0-9]* ;
CHAÎNE_LIT : '"' .*? '"';
ID: [\p{Alpha}\p{General_Category=Other_Letter}_] [\p{Alnum}\p{General_Category=Other_Letter}_]* ;
COMMENTAIRE : '/*' .*? '*/' -> skip;
WS : [ \t\r]+ -> skip ;
