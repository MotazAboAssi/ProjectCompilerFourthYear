parser grammar MyParser ;
options{tokenVocab = 'LexerVariable';}

if_condition : IF LPAREN exp RPAREN LBRACE  RBRACE else_statment ;
else_statment : ELSE if_condition | ELSE LBRACE  RBRACE;
exp : LPAREN exp RPAREN | exp op exp | BOOLEAN_LIT | INTEGER | ID ;
op : ('*' | '/') | ('+' | '-');