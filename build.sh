#!/usr/bin/env bash
# ./build.sh           Regenerate and compile
# ./build.sh run [js]  Run the parser and print the syntax tree
# ./build.sh test      Run the parser and lexer regression tests
set -e
cd "$(dirname "$0")"
TOOL=lib/antlr4-4.13.2-complete.jar
(cd src && java -jar "../$TOOL" -Dlanguage=Java -no-listener -visitor -package gen -o gen MyLexer.g4 MyParser.g4)
mkdir -p out
javac -encoding UTF-8 -cp "$TOOL" -d out src/gen/*.java src/*.java
echo "Build OK"
case "${1-}" in
    test) bash tests/run_parser_tests.sh
          bash tests/run_tests.sh ;;
    run)  java -Dstdout.encoding=UTF-8 -cp "out:$TOOL" Main "${@:2}" ;;
esac
