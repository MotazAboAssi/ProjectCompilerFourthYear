#!/usr/bin/env bash
set -euo pipefail

cp_path="out:lib/antlr4-4.13.2-complete.jar"
input=$(mktemp)
trap 'rm -f "$input"' EXIT
run() {
    java -Dstdout.encoding=UTF-8 -cp "$cp_path" Main "$@"
}

printf '%s\n' 'y = s.replace(/x/g, "y");' > "$input"
actual=$(run "$input")
expected=$(cat <<'TREE'
Program
└─ Assign y
   └─ Call s.replace
      ├─ Regex /x/g
      └─ "y"
TREE
)
[[ "$actual" == "$expected" ]]

tokens=$(run --tokens "$input" | cut -f2 | paste -sd ' ' -)
[[ "$tokens" == 'ID ASSIGN ID DOT ID LPAREN REGEX_LITERAL COMMA STRING RPAREN SEMI' ]]

printf '%s\n' 'x = 1/2/3;' 'x = (a) /2/ 3;' 'x = obj.return / 2 / 3;' > "$input"
tokens=$(run --tokens "$input" | cut -f2 | paste -sd ' ' -)
[[ "$tokens" == 'ID ASSIGN INTEGER DIV INTEGER DIV INTEGER SEMI ID ASSIGN LPAREN ID RPAREN DIV INTEGER DIV INTEGER SEMI ID ASSIGN ID DOT RETURN DIV INTEGER DIV INTEGER SEMI' ]]
run "$input" > /dev/null

printf '%s\n' 'x = /* comment */ /[a/b]+\//gi;' 'y = /ab+c/gi // comment' > "$input"
actual=$(run "$input")
[[ "$actual" == *'Regex /[a/b]+\//gi'* && "$actual" == *'Regex /ab+c/gi'* ]]

printf '%s\n' 'var x = 1 /* multiline' 'comment */' 'var y = x + 2' > "$input"
run "$input" > /dev/null

printf '%s\n' 'var x = 1 var y = 2;' > "$input"
if run "$input" >/dev/null 2>&1; then
    echo "Expected the parser to reject statements with no separator on the same line"
    exit 1
fi

printf '%s\n' 'a } b;' > "$input"
if run "$input" >/dev/null 2>&1; then
    echo "Expected the parser to reject an unmatched closing brace"
    exit 1
fi

# All 45 statements must produce the independently verified reference AST.
run src/tree_input.js | diff -u tests/expected_tree.txt -

if run src/input.js > /dev/null 2>"$input"; then
    echo "Expected the full interview fixture to be rejected"
    exit 1
fi
grep -q '^line 155:9 unterminated string literal' "$input"
if grep -q '^line 156:' "$input"; then
    echo "Unexpected error in the declaration after the malformed string"
    exit 1
fi
grep -q '^line 166:13 invalid numeric literal' "$input"
grep -q '^line 171:11 token recognition error' "$input"

printf '%s\n' 'var broken = "abc' 'var after1 = 1;' > "$input"
tokens=$(run --tokens "$input" 2>/dev/null | awk -F'\t' 'NF >= 2 {print $2}' | paste -sd ' ' -)
[[ "$tokens" == 'VAR ID ASSIGN STRING VAR ID ASSIGN INTEGER SEMI' ]]

echo "Parser regression tests passed"
