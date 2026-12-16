import gen.MyLexer;
import gen.MyParser;
import org.antlr.v4.runtime.*;

import java.awt.GraphicsEnvironment;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        boolean tokensOnly = args.length > 0 && args[0].equals("--tokens");
        boolean guiRequested = args.length > 0 && args[0].equals("--gui");
        int fileArgument = tokensOnly || guiRequested ? 1 : 0;
        String file = args.length > fileArgument ? args[fileArgument]
                : tokensOnly ? "src/input.js" : "src/tree_input.js";

        Path input = Path.of(file).toAbsolutePath().normalize();
        if (!Files.isRegularFile(input)) {
            System.err.println("Input file not found: " + input);
            System.exit(1);
        }
        MyLexer lexer = new MyLexer(CharStreams.fromPath(input));
        if (tokensOnly) {
            for (Token token = lexer.nextToken(); token.getType() != Token.EOF; token = lexer.nextToken()) {
                if (token.getChannel() == Token.DEFAULT_CHANNEL) {
                    System.out.println(token.getLine() + ":" + token.getCharPositionInLine() + "\t"
                            + lexer.getVocabulary().getSymbolicName(token.getType()) + "\t" + token.getText());
                }
            }
            return;
        }

        LexerErrors lexerErrors = new LexerErrors();
        lexer.addErrorListener(lexerErrors);
        MyParser parser = new MyParser(new CommonTokenStream(lexer));
        MyParser.ProgramContext program = parser.program();
        if (lexerErrors.found || parser.getNumberOfSyntaxErrors() > 0) {
            System.exit(1);
        }
        SyntaxTree.Node tree = new SyntaxTree().visit(program);
        tree.print();
        if ((args.length == 0 || guiRequested) && !GraphicsEnvironment.isHeadless()) {
            TreeWindow.viewer(tree).open();
        }
    }

    private static final class LexerErrors extends BaseErrorListener {
        private boolean found;

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line,
                                int charPositionInLine, String msg, RecognitionException e) {
            found = true;
        }
    }
}
