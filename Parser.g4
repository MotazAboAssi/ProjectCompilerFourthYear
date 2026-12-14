parser grammar Parser;

options { tokenVocab=MainLexer; }

@members {
    private boolean lineTerminatorAhead() {
        int i = getCurrentToken().getTokenIndex() - 1;
        if (i < 0) return false;
        Token prev = _input.get(i);
        return prev.getChannel() == Token.HIDDEN_CHANNEL && prev.getType() == LINE_TERMINATOR;
    }
    private boolean closeBrace() {
        return _input.LA(1) == RBRACE;
    }
}

program
    : statement* EOF
    ;

statement
    : variableDeclaration
    | expressionStatement
    ;

variableDeclaration
    : (VAR | LET | CONST) variableDeclarator (',' variableDeclarator)* eos
    ;

variableDeclarator
    : ID (ASSIGN expr)?
    ;

expressionStatement
    : expr eos
    ;

eos
    : SEMI
    | EOF
    | {lineTerminatorAhead()}?
    | {closeBrace()}?
    ;

expr
    : expr op=('&&' | '||') expr             # logicalExpr
    | expr op=('==' | '!=') expr             # equalityExpr
    | expr op=('<' | '<=' | '>' | '>=') expr # relationalExpr
    | expr op=('*' | '/' | '%') expr         # multiplicativeExpr
    | expr op=('+' | '-') expr               # additiveExpr
    | '(' expr ')'                           # parenExpr
    | ID                                     # idExpr
    | INTEGER                                # intExpr
    | FLOAT                                  # floatExpr
    | STRING                                 # stringExpr
    | templateLiteral                        # templateExpr
    | BOOLEAN_LIT                            # boolExpr
    | NULL_LIT                               # nullExpr
    ;


templateLiteral
    : TEMPLATE_NO_SUBSTITUTION
    | TEMPLATE_HEAD expr (TEMPLATE_MIDDLE expr)* TEMPLATE_TAIL
    ;

identifierName
    : ID
    | reservedWord
    ;

reservedWord
    : keyword
    | BOOLEAN_LIT
    | NULL_LIT
    ;

keyword
    : VAR | LET | CONST
    | BREAK | CASE | CATCH | CLASS | CONTINUE | DEBUGGER | DEFAULT | DELETE
    | DO | ELSE | ENUM | EXPORT | EXTENDS | FINALLY | FOR | FUNCTION | IF
    | IMPORT | IN | INSTANCEOF | NEW | RETURN | SUPER | SWITCH | THIS | THROW
    | TRY | TYPEOF | VOID | WHILE | WITH
    ;
