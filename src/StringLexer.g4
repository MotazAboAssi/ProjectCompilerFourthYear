lexer grammar StringLexer;
import LexerVariable;

tokens { STRING }

// Continue through escaped newlines. A raw newline reports the malformed string,
// returns to the previous mode, and keeps a STRING placeholder for recovery.
// The parser recognizes its final newline when applying ASI.
STRING_DOUBLE_START : '"'  -> more, pushMode(DOUBLE_QUOTE_MODE) ;
STRING_SINGLE_START : '\'' -> more, pushMode(SINGLE_QUOTE_MODE) ;

mode DOUBLE_QUOTE_MODE;
STR_ESCAPE_DOUBLE : '\\' (~[\r\n] | '\r' '\n'? | '\n') -> more ;
STR_TEXT_DOUBLE   : ~["\\\r\n] -> more ;
STRING_DOUBLE_END : '"' -> type(STRING), popMode ;
STR_BAD_DOUBLE_NL
    : ('\r' '\n'? | '\n') {reportLexicalError("unterminated string literal");}
      -> type(STRING), popMode
    ;
STR_BAD_DOUBLE_EOF
    : EOF {reportLexicalError("unterminated string literal");} -> skip, popMode
    ;

mode SINGLE_QUOTE_MODE;
STR_ESCAPE_SINGLE : '\\' (~[\r\n] | '\r' '\n'? | '\n') -> more ;
STR_TEXT_SINGLE   : ~['\\\r\n] -> more ;
STRING_SINGLE_END : '\'' -> type(STRING), popMode ;
STR_BAD_SINGLE_NL
    : ('\r' '\n'? | '\n') {reportLexicalError("unterminated string literal");}
      -> type(STRING), popMode
    ;
STR_BAD_SINGLE_EOF
    : EOF {reportLexicalError("unterminated string literal");} -> skip, popMode
    ;
