lexer grammar MainLexer;

import LexerTrivia, LexerVariable;

@members {
    
    private java.util.Deque<Integer> templateDepthStack = new java.util.ArrayDeque<>();

    public void enterTemplateExpr() {
        templateDepthStack.push(0);
    }

    public boolean inTemplateExpr() {
        return !templateDepthStack.isEmpty();
    }

    public void incrementBrace() {
        if (!templateDepthStack.isEmpty()) {
            templateDepthStack.push(templateDepthStack.pop() + 1);
        }
    }

    public boolean decrementBraceAndCheckTemplateEnd() {
        if (templateDepthStack.isEmpty()) return false;
        int depth = templateDepthStack.pop();
        if (depth == 0) {
            return true;
        } else {
            templateDepthStack.push(depth - 1);
            return false;
        }
    }
}

VAR        : 'var' ;
LET        : 'let' ;
CONST      : 'const' ;
BREAK      : 'break' ;
CASE       : 'case' ;
CATCH      : 'catch' ;
CLASS      : 'class' ;
CONTINUE   : 'continue' ;
DEBUGGER   : 'debugger' ;
DEFAULT    : 'default' ;
DELETE     : 'delete' ;
DO         : 'do' ;
ELSE       : 'else' ;
ENUM       : 'enum' ;
EXPORT     : 'export' ;
EXTENDS    : 'extends' ;
FINALLY    : 'finally' ;
FOR        : 'for' ;
FUNCTION   : 'function' ;
IF         : 'if' ;
IMPORT     : 'import' ;
IN         : 'in' ;
INSTANCEOF : 'instanceof' ;
NEW        : 'new' ;
RETURN     : 'return' ;
SUPER      : 'super' ;
SWITCH     : 'switch' ;
THIS       : 'this' ;
THROW      : 'throw' ;
TRY        : 'try' ;
TYPEOF     : 'typeof' ;
VOID       : 'void' ;
WHILE      : 'while' ;
WITH       : 'with' ;

BOOLEAN_LIT : 'true' | 'false' ;
NULL_LIT    : 'null' ;

LBRACE : '{' { incrementBrace(); } ;
RBRACE : '}' { if (decrementBraceAndCheckTemplateEnd()) { pushMode(TEMPLATE_MODE); } } ;

LPAREN : '(' ;
RPAREN : ')' ;
SEMI   : ';' ;
COMMA  : ',' ;
ASSIGN : '=' ;

// العوامل
AND    : '&&' ;
OR     : '||' ;
EQ     : '==' ;
NEQ    : '!=' ;
LT     : '<' ;
LTE    : '<=' ;
GT     : '>' ;
GTE    : '>=' ;
PLUS   : '+' ;
MINUS  : '-' ;
MUL    : '*' ;
DIV    : '/' ;
MOD    : '%' ;

STRING
    : '"' ( '\\' . | ~["\\\r\n] )* '"'
    | '\'' ( '\\' . | ~['\\\r\n] )* '\''
    ;

TEMPLATE_NO_SUBSTITUTION
    : '`' TEMPLATE_CHAR* '`'
    ;

TEMPLATE_HEAD
    : '`' TEMPLATE_CHAR* '${' { enterTemplateExpr(); }
    ;

fragment TEMPLATE_CHAR
    : '\\' ( ['"\\bfnrtv0`\$]
           | 'x' [0-9a-fA-F] [0-9a-fA-F]
           | 'u' [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F] [0-9a-fA-F]
           | 'u{' [0-9a-fA-F]+ '}'
           | '\r\n' | [\r\n\u2028\u2029]
           )
    | ~[`\\$]
    | '$' ~[{]
    ;

mode TEMPLATE_MODE;

TEMPLATE_MIDDLE
    : TEMPLATE_CHAR* '${' { enterTemplateExpr(); popMode(); }
    ;

TEMPLATE_TAIL
    : TEMPLATE_CHAR* '`' { popMode(); }
    ;
