lexer grammar MyLexer;
import LexerTemplate;

@members {
    private Token previousSignificantToken;
    private boolean previousWasPropertyName;

    @Override
    public void reset() {
        super.reset();
        previousSignificantToken = null;
        previousWasPropertyName = false;
    }

    @Override
    public Token emit() {
        Token token = super.emit();
        if (token.getChannel() == Token.DEFAULT_CHANNEL) {
            if (previousSignificantToken != null && isNumber(previousSignificantToken.getType())
                    && previousSignificantToken.getStopIndex() + 1 == token.getStartIndex()) {
                int first = token.getText().codePointAt(0);
                if (Character.isUnicodeIdentifierStart(first) || Character.isDigit(first)
                        || first == '_' || first == '$' || first == '\\') {
                    reportLexicalError("invalid numeric literal");
                }
            }
            previousWasPropertyName = previousSignificantToken != null
                    && previousSignificantToken.getType() == DOT;
            previousSignificantToken = token;
        }
        return token;
    }

    private boolean isNumber(int type) {
        return type == INTEGER || type == FLOAT || type == BIGINT || type == HEX_NUMBER
                || type == OCTAL_NUMBER || type == BINARY_NUMBER;
    }

    private void reportLexicalError(String message) {
        getErrorListenerDispatch().syntaxError(this, null, _tokenStartLine,
                _tokenStartCharPositionInLine, message, null);
    }

    @Override
    public Token nextToken() {
        Token token = super.nextToken();
        if (token.getType() == Token.EOF &&
                (_mode == TEMPLATE_MODE || _modeStack.contains(TEMPLATE_MODE))) {
            getErrorListenerDispatch().syntaxError(this, null, getLine(),
                    getCharPositionInLine(), "unterminated template literal", null);
            _modeStack.clear();
            mode(DEFAULT_MODE);
        }
        return token;
    }

    private boolean regexAllowed() {
        if (previousSignificantToken == null) {
            return true;
        }
        if (previousWasPropertyName) {
            return false;
        }
        switch (previousSignificantToken.getType()) {
            case Template:
                return previousSignificantToken.getText().endsWith("${");
            case LPAREN: case LBRACK: case LBRACE:
            case COMMA: case SEMI: case COLON: case QUESTION:
            case RETURN: case YIELD: case THROW: case CASE: case ELSE: case DO: case ARROW:
            case TYPEOF: case VOID: case DELETE: case IN: case INSTANCEOF:
            case ASSIGN: case ADD_ASSIGN: case SUB_ASSIGN: case MUL_ASSIGN:
            case DIV_ASSIGN: case MOD_ASSIGN: case EXP_ASSIGN:
            case BIT_AND_ASSIGN: case BIT_OR_ASSIGN: case BIT_XOR_ASSIGN:
            case LSHIFT_ASSIGN: case RSHIFT_ASSIGN: case URSHIFT_ASSIGN:
            case AND_ASSIGN: case OR_ASSIGN: case NULLISH_ASSIGN:
            case ADD: case SUB: case MUL: case DIV: case MOD: case EXP:
            case AND: case OR: case NULLISH: case NOT:
            case BIT_AND: case BIT_OR: case BIT_XOR: case BIT_NOT:
            case EQ: case NOT_EQ: case STRICT_EQ: case STRICT_NOT_EQ:
            case LT: case LTE: case GT: case GTE:
            case LSHIFT: case RSHIFT: case URSHIFT:
                return true;
            default:
                return false;
        }
    }

    @Override
    public int popMode() {
        // Leave an unmatched closing brace in the token stream for the parser.
        return _modeStack.isEmpty() ? _mode : super.popMode();
    }
}

REGEX_LITERAL
    : {regexAllowed()}? '/' RegexFirst RegexChar* '/' IdentifierPart*
    ;

fragment RegexFirst
    : ~[*/\\\u005B\r\n\u2028\u2029] | RegexEscape | RegexClass
    ;

fragment RegexChar
    : ~[/\\\u005B\r\n\u2028\u2029] | RegexEscape | RegexClass
    ;

fragment RegexEscape
    : '\\' ~[\r\n\u2028\u2029]
    ;

fragment RegexClass
    : '[' ( ~[\\\u005D\r\n\u2028\u2029] | RegexEscape )* ']'
    ;
