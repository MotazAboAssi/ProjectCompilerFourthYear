lexer grammar LexerTemplate;
import StringLexer;

// ═══════════════════════════════════════════════════════════════════════════
// BRACE TRACKING  (this is what fixes template literals)
//   '{' pushes a mode level, '}' pops one.  A '}' that closes "${ ... }"
//   pops back into TEMPLATE_MODE, so the lexer resumes reading template text.
//   Nested objects/blocks and nested templates inside ${ } are balanced
//   automatically by the mode stack - no Java code needed.
// ═══════════════════════════════════════════════════════════════════════════
LBRACE : '{' -> pushMode(DEFAULT_MODE) ;
RBRACE : '}' -> popMode ;

// ═══════════════════════════════════════════════════════════════════════════
// TEMPLATE LITERALS
//   Template token pieces:  `text${   (head)   `text`  (no substitution)
//   The '}' that ends a substitution is emitted as RBRACE; the text after it
//   up to the next '${' or closing back-tick is TEMPLATE_SUBST or TEMPLATE_END.
// ═══════════════════════════════════════════════════════════════════════════
BACKTICK : '`' -> more, pushMode(TEMPLATE_MODE) ;

mode TEMPLATE_MODE;
TEMPLATE_CHARS  : ~[`\\$]+ -> more ;
TEMPLATE_ESCAPE : '\\' .   -> more ;
TEMPLATE_DOLLAR : '$'      -> more ;
TEMPLATE_SUBST  : '${'     -> pushMode(DEFAULT_MODE) ;
TEMPLATE_END    : '`'      -> popMode ;
