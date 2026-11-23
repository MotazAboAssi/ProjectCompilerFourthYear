lexer grammar TemplateLiterals;

// نستورد فقط القواعد المشتركة التي تُعرّف التوكنات والمودات الأساسية (مثل DOUBLEQOAT, SINGLEQOAT, ID, الأرقام، إلخ)
import LexerVariable, LexerRegex;

tokens {
    INTERPOLATION_END,
    UNTERMINATED_TEMPLATE,
    UNTERMINATED_INTERPOLATION,
    UNTERMINATED_STRING,
    UNTERMINATED_COMMENT,
    INVALID_ESCAPE
}


TEMPLATE_START
    : '`' -> pushMode(TEMPLATE_MODE)
;

mode TEMPLATE_MODE;

TEMPLATE_END
    : '`' -> popMode
;

INTERPOLATION_START
    : '${' -> pushMode(EXPRESSION_MODE)
;

TEMPLATE_INVALID_ESCAPE
    : '\\' (
          'u' (
                '{' ~[0-9a-fA-F}] ~[}]* '}'?
              | ~[{0-9a-fA-F]
              | [0-9a-fA-F] (~[0-9a-fA-F] | [0-9a-fA-F] (~[0-9a-fA-F] | [0-9a-fA-F] ~[0-9a-fA-F]))
            )
        | 'x' (~[0-9a-fA-F] | [0-9a-fA-F] ~[0-9a-fA-F])
        | [1-9]
        | '0' [0-9]
      )
      -> type(INVALID_ESCAPE)
;

TEMPLATE_TEXT
    : (
          '\\' (
                ['"\\bfnrtv0`$\r\n]
              | '\r\n'
              | 'x' [0-9a-fA-F] [0-9a-fA-F]
              | 'u' [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F]
              | 'u{' [0-9a-fA-F] ('_'? [0-9a-fA-F])* '}'
              | ~[ux0-9'"\\bfnrtv`$\r\n]
          )
        | ~[`\\$]
        | '$' ~[{`\\$]
      )+
;

TEMPLATE_DOLLAR_END
    : '$' -> type(TEMPLATE_TEXT)
;

TEMPLATE_EOF
    : EOF -> type(UNTERMINATED_TEMPLATE)
;

mode EXPRESSION_MODE;

EXPR_TEMPLATE_START
    : '`' -> type(TEMPLATE_START), pushMode(TEMPLATE_MODE)
;

EXPR_LBRACE
    : '{' -> type(LBRACE), pushMode(BRACE_MODE)
;

EXPR_INTERPOLATION_END
    : '}' -> type(INTERPOLATION_END), popMode
;


EXPR_DOUBLE_QUOTE_START : '"'  -> more, pushMode(DOUBLEQOAT) ;
EXPR_SINGLE_QUOTE_START : '\'' -> more, pushMode(SINGLEQOAT) ;

EXPR_UNTERM_DOUBLE_STR
    : '"' ( '\\' . | ~["\\\r\n] )* ('\r'? '\n' | EOF) -> type(UNTERMINATED_STRING)
;

EXPR_UNTERM_SINGLE_STR
    : '\'' ( '\\' . | ~['\\\r\n] )* ('\r'? '\n' | EOF) -> type(UNTERMINATED_STRING)
;

EXPR_HASHBANG    : '#!' ~[\r\n]* -> skip ;
EXPR_SL_COMMENT  : '//' ~[\r\n]* -> skip ;
EXPR_ML_COMMENT  : '/*' .*? '*/' -> skip ;
EXPR_UNTERM_COMM : '/*' ( ~[*] | '*' ~[/] )* '*'? EOF -> type(UNTERMINATED_COMMENT) ;
EXPR_WS          : [ \t\u000B\f\u00A0\uFEFF\r\n\u2028\u2029]+ -> skip ;


EXPR_REGEX         : REGEX_LITERAL -> type(REGEX_LITERAL) ;
EXPR_BIGINT        : BIGINT -> type(BIGINT) ;
EXPR_HEX_NUMBER    : HEX_NUMBER -> type(HEX_NUMBER) ;
EXPR_OCTAL_NUMBER  : OCTAL_NUMBER -> type(OCTAL_NUMBER) ;
EXPR_BINARY_NUMBER : BINARY_NUMBER -> type(BINARY_NUMBER) ;
EXPR_FLOAT         : FLOAT -> type(FLOAT) ;
EXPR_INTEGER       : INTEGER -> type(INTEGER) ;

EXPR_BOOLEAN_LIT   : 'true' | 'false' -> type(BOOLEAN_LIT) ;
EXPR_NULL_LIT      : 'null' -> type(NULL_LIT) ;
EXPR_UNDEF_LIT     : 'undefined' -> type(UNDEF_LIT) ;
EXPR_ID            : IdentifierStart IdentifierPart* -> type(ID) ;

EXPR_LPAREN        : '(' -> type(LPAREN) ;
EXPR_RPAREN        : ')' -> type(RPAREN) ;
EXPR_LBRACK        : '[' -> type(LBRACK) ;
EXPR_RBRACK        : ']' -> type(RBRACK) ;
EXPR_SEMI          : ';' -> type(SEMI) ;
EXPR_COMMA         : ',' -> type(COMMA) ;
EXPR_DOT           : '.' -> type(DOT) ;
EXPR_QUESTION      : '?' -> type(QUESTION) ;
EXPR_COLON         : ':' -> type(COLON) ;

EXPR_EOF
    : EOF -> type(UNTERMINATED_INTERPOLATION)
;


mode BRACE_MODE;

BRACE_TEMPLATE_START : '`' -> type(TEMPLATE_START), pushMode(TEMPLATE_MODE) ;
BRACE_LBRACE         : '{' -> type(LBRACE), pushMode(BRACE_MODE) ;
BRACE_RBRACE         : '}' -> type(RBRACE), popMode ;

BRACE_DOUBLE_QUOTE   : '"'  -> more, pushMode(DOUBLEQOAT) ;
BRACE_SINGLE_QUOTE   : '\'' -> more, pushMode(SINGLEQOAT) ;
BRACE_UNTERM_DSTR    : '"' ( '\\' . | ~["\\\r\n] )* ('\r'? '\n' | EOF) -> type(UNTERMINATED_STRING) ;
BRACE_UNTERM_SSTR    : '\'' ( '\\' . | ~['\\\r\n] )* ('\r'? '\n' | EOF) -> type(UNTERMINATED_STRING) ;

BRACE_HASHBANG       : '#!' ~[\r\n]* -> skip ;
BRACE_SL_COMMENT     : '//' ~[\r\n]* -> skip ;
BRACE_ML_COMMENT     : '/*' .*? '*/' -> skip ;
BRACE_UNTERM_COMM    : '/*' ( ~[*] | '*' ~[/] )* '*'? EOF -> type(UNTERMINATED_COMMENT) ;
BRACE_WS             : [ \t\u000B\f\u00A0\uFEFF\r\n\u2028\u2029]+ -> skip ;

BRACE_REGEX          : REGEX_LITERAL -> type(REGEX_LITERAL) ;
BRACE_BIGINT         : BIGINT -> type(BIGINT) ;
BRACE_HEX_NUMBER     : HEX_NUMBER -> type(HEX_NUMBER) ;
BRACE_OCTAL_NUMBER   : OCTAL_NUMBER -> type(OCTAL_NUMBER) ;
BRACE_BINARY_NUMBER  : BINARY_NUMBER -> type(BINARY_NUMBER) ;
BRACE_FLOAT          : FLOAT -> type(FLOAT) ;
BRACE_INTEGER        : INTEGER -> type(INTEGER) ;