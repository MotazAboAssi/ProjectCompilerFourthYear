# Show the syntax tree in IntelliJ

1. Extract the archive to a new folder. Open the folder containing `src` and `.idea`.
2. Select your installed Java 21 JDK in **File → Project Structure → Project**.
3. Choose **Show Syntax Tree** from the run configurations and press **Run**.
   The same result is available by running `Main.main()` with the project folder
   as the working directory.
4. The viewer shows the syntax tree as boxes connected by branches. Its controls
   support scrolling, zooming, and saving an image. The **Run** console prints
   the same AST in text. The graph labels top-level statements with source lines.

`src/tree_input.js` contains the 45 valid statements from parts A–D of the supplied
example. Edit this file to try a shorter input. To use a different file for the
graph, set program arguments to `--gui path/to/file.js`. For console output alone,
pass the file path without `--gui`. For lexer tokens, use `--tokens path/to/file.js`.

`src/input.js` contains the entire interview fixture, including the intentional
errors in part E. The compiler reports errors and exits with status 1 when
parsing that file. Tests verify that the lexer recovers after the unterminated
string on line 155 and reads the valid declaration on line 156.

The generated ANTLR files and tool JAR are included. After editing a grammar,
`./build.sh` regenerates and compiles it in Bash. `./build.sh test` runs the lexer
and parser checks, including a comparison with the reference AST for A–D.

The grammar covers the supplied examples, including generators, arrows, objects,
arrays, optional access, conditionals, postfix updates, and shift assignments.
It remains a JavaScript subset. The ANTLR Preview tool shows its own grammar-level
parse tree, while the Java runner creates the compact syntax tree from the AST visitor.

## ANTLR modes and syntax rules

- `LexerTemplate.g4` uses the mode stack for nested templates. The
  `TEMPLATE_SUBST` and `TEMPLATE_END` tokens let `MyParser.g4` parse a template
  without inspecting the text of its tokens in Java.
- `LexerVariable.g4` uses `BLOCK_COMMENT_MODE` for block comments. Completed
  comments stay on the hidden channel so the parser can check for line breaks.
  `INVALID_NUMBER` matches malformed numeric literals and reports their start.
- The parser uses separate generator and ordinary block rules. An ordinary
  function inside a generator has its own block, where a yield statement is
  invalid. The AST visitor handles the new grammar contexts.
- Java predicates handle slash context, automatic semicolon insertion, and
  adjacency checks for optional chaining and postfix operators. Small lexer
  actions issue diagnostic messages. The runtime checks the mode stack for
  unmatched braces and templates that reach EOF. Java also builds and displays
  the AST.

---

## Historical lexer review

The design decisions and commands below describe the previous lexer-only revision.

Tool: ANTLR 4.13.2.  Rule followed: **no Java code inside any .g4 file** (no `@members`,
no actions, no predicates) - only ANTLR syntax (rules, fragments, modes, channels).

## Design decisions
| Topic | Decision | Why |
|---|---|---|
| Regex vs division | `/` is **always `DIV`**. `REGEX_LITERAL` / `LexerRegex.g4` removed. The **parser** recognises a regex literal where an expression is expected. | A lexer cannot know the previous token without Java state. This was producing wrong tokens (`1/2/3` gave a regex). |
| Optional chaining | `?.` is `QUESTION` + `DOT`; the parser reads the pair as optional chaining. | `a?.5:1` must be `?` then `.5`. Impossible to separate from `a?.b` without a predicate. |
| Token names | Kept the specific names (`VAR`, `ID`, `LPAREN`, ...). | The parser needs distinct token types; category names (KEYWORD/PUNCTUATOR) can be derived later. |
| Template literals | Rebuilt with lexer **modes** and the mode stack. | See bug 1. |
| Whitespace/comments | `-> skip` in `LexerVariable.g4` (no token produced). | `Main.java` stays a plain runner. If the parser stage needs line breaks for automatic semicolon insertion, change `LINE_TERMINATOR` to `-> channel(HIDDEN)`. |

## Bugs fixed (all confirmed by running the old lexer first)
1. **Templates broken (critical).** `{` / `}` had no mode actions, so `}` never returned to the
   template and the lexer swallowed the rest of the file silently. Now `{` pushes and `}` pops a mode level.
   Works for nested objects, `"}"` strings and 3-level nested templates.
2. **Regex/division ambiguity.** `1/2/3`, `a/b //c`, `(a) /2/ 3` were mis-lexed. Fixed (above).
3. **`e1`..`e9` lexed as a number token.** `EXPOTENTIAL` was a standalone token. Now the fragment `Exponent`.
4. **Numeric separators.** `1__0` and `1_` were accepted. Each `_` must now be followed by a digit.
5. **Unterminated block comment** was lexed as `/` `*` ... Now `UNTERMINATED_COMMENT`.
6. **Unicode identifiers** (`é`, `دالة`) were rejected. Now any Unicode letter/digit/mark is allowed.
7. **Lexer stuck after an unterminated string** (hidden by bug 1): every following line became an error.
   Now a line break/EOF in a string gives one `UNTERMINATED_STRING` token and lexing recovers.
8. **Unterminated template at EOF** was silent. Now `UNTERMINATED_TEMPLATE`.
9. **Duplicate `WS`** in `StringLexer.g4` overrode the correct one. Removed.
10. **Typos / mistakes:** `PROTECT`->`PROTECTED`, `IMPLEMENT`->`IMPLEMENTS`, `EXPOTENTIAL`, `ENDs`,
    `DOUBLEQOAT/SINGLEQOAT` mode names, unused `Punctuator`/`Identifier` token declarations.
11. **Stray `}` at top level** crashed ANTLR (`EmptyStackException`). New `SafeLexer.java` (outside the
    grammar) reports `unmatched '}'` and continues.

## Removed / cleaned
`Main.java` is now only a runner (prints `line:col  TYPE  text`); all handling lives in the `.g4` files, except `SafeLexer.java` (stray `}`).
`Test.g4` (unused CSV experiment), `LexerRegex.g4`, stale `src/gen` and `out/`, stale `.idea` entries
pointing to files that do not exist.  `MyParser.g4` is untouched (next stage).

## Known limitations (by design, for the parser stage)
- Regex literals and `?.` are assembled by the parser (see decisions).
- A number glued to a name (`3in`, `1__0`, `0b102`) is **not** a lexer error; it gives two adjacent tokens
  (`INTEGER IN`, `INTEGER ID`, `BINARY_NUMBER INTEGER`) that the parser rejects.
- `1.toString()` lexes as `FLOAT(1.)` `ID` (JavaScript rejects this; the parser should too).
- `yield/async/await/let/static/of` are always keywords; the parser must accept them as names where JS allows.
- Unclosed `${ ...` at EOF gives no lexer error (the parser sees the missing `}`).

## How to build / test
    ./build.sh test      # regenerate, compile, run 19 regression tests
    ./build.sh run       # lex src/input.js
    java -Dstdout.encoding=UTF-8 -cp out:lib/antlr4-runtime-4.13.2.jar Main src/input.js
In IntelliJ: generate from `MyLexer.g4` with package `gen` (output `src/gen`), use `SafeLexer` as the token source.
