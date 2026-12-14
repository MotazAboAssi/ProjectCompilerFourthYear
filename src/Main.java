import gen.MyLexer;
import org.antlr.v4.runtime.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String file = args.length > 0 ? args[0] : "src/input.js";
        MyLexer lexer = new MyLexer(CharStreams.fromFileName(file));
        for (Token t = lexer.nextToken(); t.getType() != Token.EOF; t = lexer.nextToken()) {
            System.out.println(t.getLine() + ":" + t.getCharPositionInLine() + "\t"
                    + lexer.getVocabulary().getSymbolicName(t.getType()) + "\t" + t.getText());
        }
    }
}
