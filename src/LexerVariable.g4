lexer grammar LexerVariable;
import LexerKeyword;

// ═══════════════════════════════════════════════════════════════════════════
// NUMBERS
//
// Rule ordering matters:
//   BIGINT      – must come before the base-number rules so '123n' (longer)
//                 beats '123'.
//   HEX / OCT / BIN – before FLOAT/INTEGER so '0xFF' is not split into
//                 INTEGER('0') + something.
//   FLOAT       – before INTEGER so '1.5' (3 chars) beats '1' (1 char).
// ═══════════════════════════════════════════════════════════════════════════

// BigInt literal: hex, octal, binary or decimal followed by 'n'.
BIGINT : ( HexIntegerFragment
         | OctalIntegerFragment
         | BinaryIntegerFragment
         | DecimalDigits
         ) 'n' ;

HEX_NUMBER    : HexIntegerFragment    ;
OCTAL_NUMBER  : OctalIntegerFragment
              | '0' OctalDigit+       ;  // legacy octal (no separator allowed)
BINARY_NUMBER : BinaryIntegerFragment ;

// FLOAT covers four forms:
//   1.5    1.5e3    1.    1.e3     (integer-dot form)
//   .5     .5e3                   (dot-only form)
//   1e3    1E-3                   (integer-exponent form)
FLOAT : DecimalDigits '.' DecimalDigits? Exponent?
      | '.' DecimalDigits Exponent?
      | DecimalDigits Exponent
      ;

INTEGER : DecimalDigits ;

// ─── Numeric fragments ─────────────────────────────────────────────────────

// DecimalDigits: digits with optional '_' separators.
// Each '_' MUST be followed by a digit, which prevents:
//   - double underscore  (1__000)  – the second '_' finds no digit after it
//   - trailing underscore (1_)      – the '_' has no following digit
fragment DecimalDigits         : [0-9] ('_'? [0-9])* ;

fragment HexIntegerFragment    : '0' [xX] HexDigit ('_'? HexDigit)* ;
fragment OctalIntegerFragment  : '0' [oO] OctalDigit ('_'? OctalDigit)* ;
fragment BinaryIntegerFragment : '0' [bB] BinaryDigit ('_'? BinaryDigit)* ;

fragment HexDigit    : [0-9a-fA-F] ;
fragment OctalDigit  : [0-7]       ;
fragment BinaryDigit : [01]        ;

// *** KEY FIX ***
// Exponent is a FRAGMENT, not a standalone token.
// Previously it was a token named EXPOTENTIAL (also misspelled), so any
// identifier starting with 'e'/'E' followed by digits was wrongly tokenised
// as EXPOTENTIAL instead of ID.  As a fragment it is only reachable from
// within the FLOAT rule.
fragment Exponent : [eE] [+-]? DecimalDigits ;


// ═══════════════════════════════════════════════════════════════════════════
// COMMENTS
//   Skipped here in the grammar, so the driver and parser never see them.
// ═══════════════════════════════════════════════════════════════════════════
HASHBANG_COMMENT    : '#!' ~[\r\n]*  -> skip ;   // #!/usr/bin/env node
SINGLE_LINE_COMMENT : '//' ~[\r\n]*  -> skip ;
MULTI_LINE_COMMENT  : '/*' .*? '*/' -> skip ;
// '/*' with no closing '*/': matches up to end of file but can never be longer
// than a properly closed comment (the body cannot contain '*/'), so it only
// wins when the comment really is unterminated.  Visible to the parser as an error token.
//UNTERMINATED_COMMENT : '/*' ( ~'*' | '*'+ ~[*/] )* '*'* ;

// ═══════════════════════════════════════════════════════════════════════════
// WHITESPACE AND LINE TERMINATORS
//   Skipped here in the grammar (no token is produced).
//   WS covers all Unicode space separators (Zs category) plus control chars.
//   LINE_TERMINATOR is kept separate because ASI rules depend on it.
// ═══════════════════════════════════════════════════════════════════════════
WS : [ \t\u000B\f\u00A0\uFEFF\u1680\u2000-\u200A\u202F\u205F\u3000]+ -> skip ;

LINE_TERMINATOR : [\r\n\u2028\u2029] -> skip ;
