#!/bin/bash
# Regression tests: each case = source text | expected token TYPES (hidden/whitespace excluded unless noted).
# Run from the project root after building:  bash tests/run_tests.sh
CP="out:lib/antlr4-runtime-4.13.2.jar"
pass=0; fail=0
input=$(mktemp)
trap 'rm -f "$input"' EXIT
t() {
  printf '%s' "$1" > "$input"
  got=$(java -Dstdout.encoding=UTF-8 -cp "$CP" Main --tokens "$input" 2>&1 | awk -F'\t' '/^line [0-9]+:/{print "<<ERROR>>"; next} NF<2 {next} {print $2}' | tr '\n' ' ' | sed 's/ $//')
  if [ "$got" == "$2" ]; then pass=$((pass+1)); else fail=$((fail+1)); echo "FAIL: $1"; echo "   expected: $2"; echo "   got:      $got"; fi
}
t 'var t = `a ${ x } b`; y = 2;'            'VAR ID ASSIGN TEMPLATE_SUBST ID RBRACE TEMPLATE_END SEMI ID ASSIGN INTEGER SEMI'
t 'var t = `a ${ "}" } b`;'                  'VAR ID ASSIGN TEMPLATE_SUBST STRING RBRACE TEMPLATE_END SEMI'
t 'var t = `v: ${ {a:{b:1}}.a.b } !`;'       'VAR ID ASSIGN TEMPLATE_SUBST LBRACE ID COLON LBRACE ID COLON INTEGER RBRACE RBRACE DOT ID DOT ID RBRACE TEMPLATE_END SEMI'
t 'var t = `a ${ `}` } b`;'                  'VAR ID ASSIGN TEMPLATE_SUBST TEMPLATE_END RBRACE TEMPLATE_END SEMI'
t 'var t = `1 ${ `2 ${ `3 ${x}` }` } end`;'  'VAR ID ASSIGN TEMPLATE_SUBST TEMPLATE_SUBST TEMPLATE_SUBST ID RBRACE TEMPLATE_END RBRACE TEMPLATE_END RBRACE TEMPLATE_END SEMI'
t 'var t = `\${a}`;'                         'VAR ID ASSIGN TEMPLATE_END SEMI'
t 'x = 1/2/3;'                               'ID ASSIGN INTEGER DIV INTEGER DIV INTEGER SEMI'
t 'var e5 = 1; var ee = e5;'                 'VAR ID ASSIGN INTEGER SEMI VAR ID ASSIGN ID SEMI'
t 'x = 1e3 + .5 + 1. + 0xFF + 123n;'        'ID ASSIGN FLOAT ADD FLOAT ADD FLOAT ADD HEX_NUMBER ADD BIGINT SEMI'
t 'z = a?.5:1; y = a?.b;'                    'ID ASSIGN ID QUESTION FLOAT COLON INTEGER SEMI ID ASSIGN ID QUESTION DOT ID SEMI'
t 'var é = 1; var دالة = 2;'                  'VAR ID ASSIGN INTEGER SEMI VAR ID ASSIGN INTEGER SEMI'
t '/* never closed
var s = 1;'                                  '<<ERROR>>'
t 'a /* ok */ b // c'                        'ID ID'
t 'var s = "abc
var after = 1;'                              'VAR ID ASSIGN <<ERROR>> STRING VAR ID ASSIGN INTEGER SEMI'
t 'var t = `open ${a}
x = 1;'                                      'VAR ID ASSIGN TEMPLATE_SUBST ID RBRACE <<ERROR>>'
t 'x = y >>>= 2; z = a ??= b; w = a ** b;'   'ID ASSIGN ID URSHIFT_ASSIGN INTEGER SEMI ID ASSIGN ID NULLISH_ASSIGN ID SEMI ID ASSIGN ID EXP ID SEMI'
t 'if (a) { return {k:1}; }'                 'IF LPAREN ID RPAREN LBRACE RETURN LBRACE ID COLON INTEGER RBRACE SEMI RBRACE'
t 'a } b;'                                  'ID RBRACE ID SEMI'
t 'var x = 5 @ 6;'                           'VAR ID ASSIGN INTEGER <<ERROR>> INTEGER SEMI'
echo "passed=$pass failed=$fail"; [ $fail -eq 0 ]
