#!/bin/bash
# Regenerate the lexer from the .g4 files, compile, and (optionally) run the tests.
#   ./build.sh          build only
#   ./build.sh test     build + run regression tests
#   ./build.sh run      build + lex src/input.js
set -e
cd "$(dirname "$0")"
RT=lib/antlr4-runtime-4.13.2.jar
TOOL=lib/antlr4-4.13.2-complete.jar
(cd src && java -jar ../$TOOL -Dlanguage=Java -no-listener -package gen -o gen MyLexer.g4)
rm -rf out && mkdir out
javac -cp $RT -d out src/gen/*.java src/SafeLexer.java src/Main.java
echo "Build OK"
[ "$1" == "test" ] && bash tests/run_tests.sh
[ "$1" == "run" ]  && java -Dstdout.encoding=UTF-8 -cp out:$RT Main src/input.js
exit 0
