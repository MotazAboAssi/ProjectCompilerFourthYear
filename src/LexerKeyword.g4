lexer grammar LexerKeyword;

// ═══════════════════════════════════════════════════════════════════════════
// 1.  RESERVED KEYWORDS
//     Listed before ID so equal-length matches prefer the keyword.
// ═══════════════════════════════════════════════════════════════════════════
VAR        : 'var'        ;
LET        : 'let'        ;   // contextual in sloppy mode; lexed as keyword
CONST      : 'const'      ;
FUNCTION   : 'function'   ;
RETURN     : 'return'     ;

IF         : 'if'         ;
ELSE       : 'else'       ;
SWITCH     : 'switch'     ;
CASE       : 'case'       ;
DEFAULT    : 'default'    ;
BREAK      : 'break'      ;
CONTINUE   : 'continue'   ;

FOR        : 'for'        ;
WHILE      : 'while'      ;
DO         : 'do'         ;

TRY        : 'try'        ;
CATCH      : 'catch'      ;
FINALLY    : 'finally'    ;
THROW      : 'throw'      ;

CLASS      : 'class'      ;
EXTENDS    : 'extends'    ;
SUPER      : 'super'      ;
NEW        : 'new'        ;
THIS       : 'this'       ;
TYPEOF     : 'typeof'     ;
INSTANCEOF : 'instanceof' ;
VOID       : 'void'       ;
DELETE     : 'delete'     ;

ASYNC      : 'async'      ;  // contextual keyword
AWAIT      : 'await'      ;  // contextual keyword
YIELD      : 'yield'      ;  // contextual keyword

DEBUGGER   : 'debugger'   ;
EXPORT     : 'export'     ;
IMPORT     : 'import'     ;
IN         : 'in'         ;
OF         : 'of'         ;  // contextual keyword (for..of)
WITH       : 'with'       ;
STATIC     : 'static'     ;  // contextual keyword

// Future reserved words (fixed spelling from original)
ENUM       : 'enum'       ;
IMPLEMENTS : 'implements' ;  // was IMPLEMENT (typo fixed)
INTERFACE  : 'interface'  ;
PACKAGE    : 'package'    ;
PRIVATE    : 'private'    ;
PROTECTED  : 'protected'  ;  // was PROTECT (typo fixed)
PUBLIC     : 'public'     ;

// ═══════════════════════════════════════════════════════════════════════════
// 2.  BOOLEAN AND SPECIAL LITERALS
// ═══════════════════════════════════════════════════════════════════════════
BOOLEAN_LIT : 'true' | 'false' ;
NULL_LIT    : 'null'            ;

// ═══════════════════════════════════════════════════════════════════════════
// 3.  OPERATORS
//     Longer alternatives are listed first within each group so ANTLR's
//     longest-match rule selects the correct token automatically.
// ═══════════════════════════════════════════════════════════════════════════

// --- Equality ---------------------------------------------------------------
STRICT_EQ     : '===' ;   // 3 chars before 2-char EQ
STRICT_NOT_EQ : '!==' ;
EQ            : '=='  ;
NOT_EQ        : '!='  ;

// --- Bitwise shift ----------------------------------------------------------
URSHIFT_ASSIGN : '>>>=' ;  // 4 chars (longest)
URSHIFT        : '>>>'  ;  // 3 chars
RSHIFT_ASSIGN  : '>>='  ;  // 3 chars
RSHIFT         : '>>'   ;  // 2 chars
LSHIFT_ASSIGN  : '<<='  ;
LSHIFT         : '<<'   ;

// --- Comparison -------------------------------------------------------------
LTE : '<=' ;
GTE : '>=' ;
LT  : '<'  ;
GT  : '>'  ;

// --- Exponentiation ---------------------------------------------------------
EXP_ASSIGN : '**=' ;   // 3 chars before 2-char EXP
EXP        : '**'  ;

// --- Compound assignment ----------------------------------------------------
MUL_ASSIGN : '*='  ;
DIV_ASSIGN : '/='  ;
MOD_ASSIGN : '%='  ;
ADD_ASSIGN : '+='  ;
SUB_ASSIGN : '-='  ;

// --- Bitwise compound assignment --------------------------------------------
BIT_AND_ASSIGN : '&='  ;
BIT_OR_ASSIGN  : '|='  ;
BIT_XOR_ASSIGN : '^='  ;

// --- Logical compound assignment (ES2021) -----------------------------------
NULLISH_ASSIGN : '??=' ;   // 3 chars before 2-char NULLISH
AND_ASSIGN     : '&&=' ;   // 3 chars before 2-char AND
OR_ASSIGN      : '||=' ;   // 3 chars before 2-char OR

// --- Increment / decrement --------------------------------------------------
INC : '++' ;
DEC : '--' ;

// --- Logical ----------------------------------------------------------------
AND     : '&&' ;
OR      : '||' ;
NULLISH : '??' ;

// --- Special punctuator-like operators --------------------------------------
ARROW  : '=>'  ;
SPREAD : '...' ;   // 3 dots; beats lone DOT by length

// --- OPTIONAL_CHAIN ('?.') is intentionally NOT defined here ---------------
// A pure grammar cannot distinguish  a?.b  from  a?.5  without a semantic
// predicate.  The two characters '?' + '.' are emitted as QUESTION + DOT;
// the parser grammar recognises optional chaining from that pair.

// --- Arithmetic -------------------------------------------------------------
ADD : '+' ;
SUB : '-' ;
MUL : '*' ;
DIV : '/' ;   // also the start of a comment; handled by comment rules
MOD : '%' ;

// --- Bitwise ----------------------------------------------------------------
BIT_AND : '&' ;
BIT_OR  : '|' ;
BIT_XOR : '^' ;
BIT_NOT : '~' ;

// --- Logical NOT ------------------------------------------------------------
NOT : '!' ;

// --- Assignment -------------------------------------------------------------
ASSIGN : '=' ;

// ═══════════════════════════════════════════════════════════════════════════
// 4.  PUNCTUATION / DELIMITERS
//     LBRACE '{' and RBRACE '}' live in LexerTemplate so they can carry
//     the pushMode / popMode actions needed for template literal nesting.
// ═══════════════════════════════════════════════════════════════════════════
SEMI     : ';' ;
COMMA    : ',' ;
DOT      : '.' ;
QUESTION : '?' ;
COLON    : ':' ;
LPAREN   : '(' ;
RPAREN   : ')' ;
LBRACK   : '[' ;
RBRACK   : ']' ;

// ═══════════════════════════════════════════════════════════════════════════
// 5.  IDENTIFIERS
//     Because keywords are listed above, any name matched by both a keyword
//     rule and ID on the SAME number of characters uses the keyword (first
//     rule wins).  For longer strings (e.g. 'variable' vs 'var'), longest
//     match picks ID correctly.
//
//     Unicode: IdentifierStart includes any Unicode letter or letter-number
//     (e.g. Arabic, Cyrillic, CJK).  IdentifierPart additionally allows
//     Unicode decimal digits, combining marks, and connector punctuation.
// ═══════════════════════════════════════════════════════════════════════════
ID : IdentifierStart IdentifierPart* ;

fragment IdentifierStart
    : [\p{L}\p{Nl}_$]                                      // any Unicode letter, '_' or '$'
    | '\\' 'u' [0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F]  // \uXXXX escape
    | '\\' 'u' '{' [0-9a-fA-F]+ '}'                       // \u{X…} escape
    ;

fragment IdentifierPart
    : [\p{L}\p{Nl}\p{Nd}\p{Mn}\p{Mc}\p{Pc}$]             // letters, digits, marks, '_' (Pc), '$'
    | '\\' 'u' [0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F]
    | '\\' 'u' '{' [0-9a-fA-F]+ '}'
    ;
