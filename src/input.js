// =====================================================================
//  interview_experiments.js  --  INSTRUCTOR FILE (do not give to students)
//  Experiments to run on the STUDENT's lexer during the interview.
//  Method for each experiment:
//    1) Ask: "what do you expect?"   2) Run it   3) Ask: "why did it come out like this?"
//    4) Change one thing (see "MODIFY") and ask for the new expected output.
//  Valid experiments are in parts A-D. Part E has errors. Part F is commented out
//  (each one swallows the rest of the file: uncomment ONE, put it last, run).
// =====================================================================

// ---------------------------------------------------------------------
// PART A - experiments from the browser console (division / comment / strings)
// ---------------------------------------------------------------------

// [A1] Division or comment?
// EXPECT: line 1: a / b      line 2: a / b + LINE_COMMENT
//         line 3: a + LINE_COMMENT (the whole of ///f)      line 4: a + BLOCK_COMMENT + 7
// ASK: why is ///f one comment and not "//" then "/f"?  (longest match + "//" starts a comment)
// MODIFY: remove the space in "a /b" -> same tokens?  (yes: spaces are not part of the rule)
var a = 5, b = 2;
a /b
a/b //rt
a ///f
a /*ghhg*/ +7

// [A2] Operator glued together
// EXPECT: >>>=  is ONE operator;  then >>>  ;  then >>
// ASK: what if the grammar listed '>>' before '>>>='?  (longest match still picks >>>=)
x = a >>>= 2;
x = a >>> 2;
x = a >> 2;

// [A3] Escapes inside a one-line string: they are text, NOT a real tab/newline
// EXPECT: ONE STRING token, shown as written: 'tab\there\nnewline'
var s8 = 'tab\there\nnewline';

// [A4] Line continuation: backslash then a REAL newline continues the string
// EXPECT: m1 and m2 and m3 are each ONE STRING token spanning two lines
// m2: the backslash-space is an unknown escape (valid, means a space)
// m3: \\ is an escaped backslash, then \ + newline is the continuation
// ASK: how does the lexer know the string did not end at the line break?
// MODIFY: delete the final backslash in m1 -> now it is an error (unterminated string)
var m1 = "first line \
second line";
var m2 = "first line \ \n \t \
second line";
var m3 = "first line \ \n \t \\\
second line";

// [A5] Template literal: a real newline is allowed, escapes stay as written, Arabic text is fine
// EXPECT: TEMPLATE_START, TEMPLATE_STRING (tab<NL>    \there\nnewline), TEMPLATE_END
// then: TEMPLATE_START, TEMPLATE_STRING, TEMPLATE_EXPR_START, name, TEMPLATE_EXPR_END, TEMPLATE_END
var s9 = `tab
    \there\nnewline`;
var g = `مرحباً، ${name}`;

// [A6] ES2025 library features add NO new tokens
// EXPECT: library names (intersection, take, toArray ...) are IDENTIFIER, "." is PUNCTUATOR,
//         "function" "const" are KEYWORD, "yield" is CONTEXTUAL_KEYWORD, "*" is OPERATOR
// ASK: why did ES2025 not force any change in the lexer?
const common = setA.intersection(setB);
function* numbers() { yield 1; yield 2; yield 3; yield 4; }
const firstTwo = numbers().take(2).toArray();

// [A7] A comment between tokens in an arrow function
// EXPECT: the BLOCK_COMMENT is dropped from the default channel; + stays an OPERATOR
const add = (a, b) => a + /*ghkjk*/ 10 + b;

// [A8] Regex literal (bonus)
// EXPECT: /ab+c/gi is ONE REGEX token (after "=" a regex is allowed)
x = /ab+c/gi;

// ---------------------------------------------------------------------
// PART B - extra experiments: division vs comment vs regex
// ---------------------------------------------------------------------

// [B1] EXPECT: b, BLOCK_COMMENT, "/" (division), d
a = b /* c */ / d;
// [B2] EXPECT: b, then ONE LINE_COMMENT "// c / d"  (the second / is inside the comment)
a = b // c / d
// [B3] EXPECT: three STRING tokens, NO comments. ASK: why not a comment?  (the string rule started first)
s = "//"; t = '/*'; u = "*/";
// [B4] EXPECT: ONE STRING "a/*b*/c"
s = "a/*b*/c";
// [B5] EXPECT: 1 / 2 / 3 -> INTEGER, "/", INTEGER, "/", INTEGER  (NOT a regex: a number comes before)
x = 1/2/3;
// [B6] EXPECT: a, ++, "/", 2  (division after ++)
x = a++ / 2;
// [B7] EXPECT: (, a, ), "/", 2, "/", 3  (division after a closing parenthesis)
x = (a) /2/ 3;
// [B8] EXPECT: REGEX after "(" and after "return"   ASK: how does the lexer decide?  (the previous token)
y = s.replace(/x/g, "y");

// ---------------------------------------------------------------------
// PART C - strings and templates: the special cases
// ---------------------------------------------------------------------

// [C1] A "}" inside a STRING inside ${ }
// EXPECT: TEMPLATE_STRING "a ", EXPR_START, STRING "}", EXPR_END, TEMPLATE_STRING " b", TEMPLATE_END
// ASK: why does the "}" in the string NOT close the ${ }?  (the string rule consumed it first)
var t1 = `a ${ "}" } b`;

// [C2] A "}" as TEXT of a nested template
// EXPECT: the inner "}" is TEMPLATE_STRING; only the last "}" before " b" closes the outer ${
var t2 = `a ${ `}` } b`;

// [C3] Braces inside ${ }
// EXPECT: {a:{b:1}} are PUNCTUATOR; only the LAST "}" is TEMPLATE_EXPR_END
// ASK: what would break if the lexer did not count braces?
var t3 = `v: ${ {a:{b:1}}.a.b } !`;

// [C4] "$" alone, "$" before ${ , and an escaped ${
// EXPECT: `$` text only;  `$${a}`: "$" is text, then ${ starts an expression;  `\${a}` ONE TEMPLATE_STRING
var t4 = `$`;
var t5 = `$${a}`;
var t6 = `\${a}`;

// [C5] Escapes: hex, unicode, code point, and an unknown escape
// EXPECT: ONE STRING each
var e1 = "\x41 \u0041 \u{1F600} \q";

// [C6] Template with an expression that has a template with an expression
// EXPECT: 3 levels, tokens come back in the right order
var t7 = `1 ${ `2 ${ `3 ${x}` }` } end`;

// [C7] Empty string, empty template
var z1 = '', z2 = "", z3 = ``;

// ---------------------------------------------------------------------
// PART D - numbers and optional chaining
// ---------------------------------------------------------------------

// [D1] EXPECT: a ?. b   (optional chaining)     but   a ? .5 : 1   (? then a FLOAT)
// ASK: why is "?." not always one token?  (a digit after it means a conditional and .5)
x = a?.b;
x = a?.5:1;
x = a ? .5 : 1;

// [D2] EXPECT: FLOAT "1." then "." then IDENTIFIER toString ;  FLOAT "1.5" "." toFixed
x = 1..toString();
x = 1.5.toFixed();

// [D3] EXPECT: INTEGER, FLOAT, FLOAT, FLOAT, HEX_NUMBER, BIGINT, FLOAT (1e3), FLOAT (1E-3)
x = [42, 3.14, .5, 5., 0xFF, 123n, 1e3, 1E-3];

// [D4] Numeric separators
// EXPECT: INTEGER 1_000_000 and FLOAT 1_0.0_1
x = 1_000_000 + 1_0.0_1;

// ---------------------------------------------------------------------
// PART E - errors: the lexer must report and KEEP GOING
// ---------------------------------------------------------------------

// [E1] EXPECT: unterminated string error at the line end; the NEXT line is lexed normally
var e2 = "abc
var after1 = 1;

// [E2] EXPECT: 'don' STRING, t IDENTIFIER, then an unterminated string error for ';
// ASK: why is the error at the END of the line and not at the first quote?
var e3 = 'don't';

// [E3] EXPECT: one "invalid number" error each
// ASK: why not  3  then  in ?   (JavaScript forbids a number glued to a name)
var e4 = 3in;
var e5 = 1__0;
var e6 = 0b102;
var e7 = 1.toString();

// [E4] EXPECT: unexpected character errors for @ and #, lexing continues
var e8 = 5 @ 6;
var e9 = a # b;

// ---------------------------------------------------------------------
// PART F - commented out. Each one eats the rest of the file.
// Uncomment ONE, move it to the very end of the file, then run.
// ---------------------------------------------------------------------
// [F1] EXPECT: unterminated block comment error (the console said: Invalid or unexpected token)
//   /* this comment is never closed
//   var swallowed = 1;
//
// [F2] EXPECT: unterminated template literal error at EOF
//   var t = `never closed ${a}
//   x = 1;
