parser grammar MyParser;

options { tokenVocab=MyLexer; }

@members {
    private boolean lineTerminatorAhead() {
        for (int i = getCurrentToken().getTokenIndex() - 1; i >= 0; i--) {
            Token token = _input.get(i);
            if (token.getChannel() == Token.DEFAULT_CHANNEL) {
                // A recovered string can end with the line break that closed its lexer mode.
                return token.getType() == STRING &&
                        (token.getText().endsWith("\n") || token.getText().endsWith("\r"));
            }
            if (token.getType() == LINE_TERMINATOR ||
                (token.getType() == MULTI_LINE_COMMENT &&
                 token.getText().codePoints().anyMatch(c ->
                     c == '\r' || c == '\n' || c == 0x2028 || c == 0x2029))) {
                return true;
            }
        }
        return false;
    }

    private boolean adjacentOptionalChain() {
        Token question = _input.LT(1);
        Token dot = _input.LT(2);
        return question.getType() == QUESTION && dot.getType() == DOT
                && question.getStopIndex() + 1 == dot.getStartIndex();
    }

    private boolean templateSubstitutionAhead() {
        return _input.LA(1) == Template && _input.LT(1).getText().endsWith("${");
    }
}

program
    : statement[false]* EOF
    ;

statement[boolean inGenerator]
    : kind=(VAR | LET | CONST) variableDeclarator (COMMA variableDeclarator)* eos # declarationStmt
    | FUNCTION generator=MUL? ID LPAREN parameterList? RPAREN
        block[$generator != null]                                                # functionStmt
    | {$inGenerator}? YIELD ({!lineTerminatorAhead()}? expr)? eos                 # yieldStmt
    | block[$inGenerator]                                                        # blockStmt
    | expr eos                                                                   # expressionStmt
    | SEMI                                                                       # emptyStmt
    ;

block[boolean inGenerator]
    : LBRACE statement[$inGenerator]* RBRACE
    ;

parameterList
    : ID (COMMA ID)* COMMA?
    ;

arrowParameters
    : ID
    | LPAREN parameterList? RPAREN
    ;

variableDeclarator
    : ID (ASSIGN expr)?
    ;

eos
    : SEMI
    | {_input.LA(1) == EOF || _input.LA(1) == RBRACE || lineTerminatorAhead()}?
    ;

expr
    : target op=(ASSIGN | ADD_ASSIGN | SUB_ASSIGN | MUL_ASSIGN | DIV_ASSIGN |
                 MOD_ASSIGN | LSHIFT_ASSIGN | RSHIFT_ASSIGN | URSHIFT_ASSIGN |
                 BIT_AND_ASSIGN | BIT_OR_ASSIGN | BIT_XOR_ASSIGN | EXP_ASSIGN |
                 AND_ASSIGN | OR_ASSIGN | NULLISH_ASSIGN) expr                 # assignmentExpr
    | arrowParameters ARROW (block[false] | expr)                                # arrowExpr
    | conditional                                                               # valueExpr
    ;

conditional
    : value (QUESTION expr COLON expr)?
    ;

target
    : ID (DOT identifierName)*
    ;

value
    : op=(ADD | SUB | NOT | BIT_NOT | TYPEOF | VOID | DELETE) value               # unaryExpr
    | value op=(MUL | DIV | MOD) value                                           # binaryExpr
    | value op=(ADD | SUB) value                                                 # binaryExpr
    | value op=(LSHIFT | RSHIFT | URSHIFT) value                                  # binaryExpr
    | value op=(LT | LTE | GT | GTE | IN | INSTANCEOF) value                      # binaryExpr
    | value op=(EQ | NOT_EQ | STRICT_EQ | STRICT_NOT_EQ) value                    # binaryExpr
    | value op=AND value                                                         # binaryExpr
    | value op=OR value                                                          # binaryExpr
    | target {!lineTerminatorAhead()}? op=(INC | DEC)                            # updateExpr
    | postfix                                                                   # postfixExpr
    ;

postfix
    : postfix ({adjacentOptionalChain()}? optional=QUESTION)? DOT identifierName # memberExpr
    | postfix LPAREN arguments? RPAREN                                           # callExpr
    | primary                                                                   # primaryExpr
    ;

primary
    : LPAREN expr RPAREN                                                        # groupedExpr
    | ID                                                                        # nameExpr
    | token=(INTEGER | FLOAT | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER |
             BIGINT | STRING | BOOLEAN_LIT | NULL_LIT | REGEX_LITERAL | THIS)    # literalExpr
    | templateLiteral                                                           # templateExpr
    | LBRACK arguments? RBRACK                                                  # arrayExpr
    | LBRACE (property (COMMA property)* COMMA?)? RBRACE                         # objectExpr
    ;

property
    : identifierName COLON expr
    ;

arguments
    : expr (COMMA expr)* COMMA?
    ;

templateLiteral
    : ({templateSubstitutionAhead()}? Template expr RBRACE)*
      {!templateSubstitutionAhead()}? Template
    ;

identifierName
    : ID | BOOLEAN_LIT | NULL_LIT
    | VAR | LET | CONST | FUNCTION | RETURN | IF | ELSE | SWITCH | CASE | DEFAULT
    | BREAK | CONTINUE | FOR | WHILE | DO | TRY | CATCH | FINALLY | THROW
    | CLASS | EXTENDS | SUPER | NEW | THIS | TYPEOF | INSTANCEOF | VOID | DELETE
    | ASYNC | AWAIT | YIELD | DEBUGGER | EXPORT | IMPORT | IN | OF | WITH | STATIC
    | ENUM | IMPLEMENTS | INTERFACE | PACKAGE | PRIVATE | PROTECTED | PUBLIC
    ;
