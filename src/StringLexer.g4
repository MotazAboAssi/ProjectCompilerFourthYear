lexer grammar StringLexer;
import LexerVariable;

tokens { STRING, UNTERMINATED_STRING }

// ═══════════════════════════════════════════════════════════════════════════
// STRING LITERALS  ("..." and '...')
//   The opening quote starts accumulating text with 'more'; the closing quote
//   emits one STRING token holding the whole literal (quotes included).
//   A raw newline inside a string is not allowed, so an unterminated string
//   reports a token-recognition error at the line break.
//   '\' followed by any character (including a newline = line continuation)
//   is accepted as an escape.
// ═══════════════════════════════════════════════════════════════════════════
STRING_DOUBLE_START : '"'  -> more, pushMode(DOUBLE_QUOTE_MODE) ;
STRING_SINGLE_START : '\'' -> more, pushMode(SINGLE_QUOTE_MODE) ;

mode DOUBLE_QUOTE_MODE;
STR_ESCAPE_DOUBLE : '\\' (~[\r\n] | '\r'? '\n') -> more ;
STR_TEXT_DOUBLE   : ~["\\\r\n]                  -> more ;
STRING_DOUBLE_END : '"'                         -> type(STRING), popMode ;
// Raw line break or end of file before the closing quote: emit one
// UNTERMINATED_STRING token and leave string mode, so lexing recovers.
//STR_BAD_DOUBLE_NL  : [\r\n]                     -> type(UNTERMINATED_STRING), popMode ;
//STR_BAD_DOUBLE_EOF : EOF                        -> type(UNTERMINATED_STRING), popMode ;

mode SINGLE_QUOTE_MODE;
STR_ESCAPE_SINGLE : '\\' (~[\r\n] | '\r'? '\n') -> more ;
STR_TEXT_SINGLE   : ~['\\\r\n]                  -> more ;
STRING_SINGLE_END : '\''                        -> type(STRING), popMode ;
//STR_BAD_SINGLE_NL  : [\r\n]                     -> type(UNTERMINATED_STRING), popMode ;
//STR_BAD_SINGLE_EOF : EOF                        -> type(UNTERMINATED_STRING), popMode ;
