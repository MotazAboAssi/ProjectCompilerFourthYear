import gen.MyLexer;
import gen.MyParser;
import gen.MyParserBaseVisitor;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.List;

final class SyntaxTree extends MyParserBaseVisitor<SyntaxTree.Node> {
    record Node(String label, List<Node> children, int line) {
        Node(String label, Node... children) {
            this(label, List.of(children));
        }

        Node(String label, List<Node> children) {
            this(label, children, 0);
        }

        Node atLine(int sourceLine) {
            return new Node(label, children, sourceLine);
        }

        void print() {
            System.out.println(label);
            printChildren("");
        }

        private void printChildren(String indent) {
            for (int i = 0; i < children.size(); i++) {
                Node child = children.get(i);
                boolean last = i == children.size() - 1;
                System.out.println(indent + (last ? "└─ " : "├─ ") + child.label);
                child.printChildren(indent + (last ? "   " : "│  "));
            }
        }
    }

    private List<Node> nodes(List<? extends ParseTree> contexts) {
        return contexts.stream().map(this::visit).toList();
    }

    @Override
    public Node visitProgram(MyParser.ProgramContext ctx) {
        return new Node("Program", ctx.statement().stream()
                .map(statement -> visit(statement).atLine(statement.getStart().getLine()))
                .toList());
    }

    @Override
    public Node visitDeclarationStmt(MyParser.DeclarationStmtContext ctx) {
        return new Node(ctx.kind.getText(), nodes(ctx.variableDeclarator()));
    }

    @Override
    public Node visitVariableDeclarator(MyParser.VariableDeclaratorContext ctx) {
        String name = ctx.ID().getText();
        return ctx.expr() == null ? new Node(name) : new Node(name, visit(ctx.expr()));
    }

    @Override
    public Node visitExpressionStmt(MyParser.ExpressionStmtContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Node visitEmptyStmt(MyParser.EmptyStmtContext ctx) {
        return new Node("Empty statement");
    }

    @Override
    public Node visitFunctionStmt(MyParser.FunctionStmtContext ctx) {
        return function("Function ", ctx.functionHead(), ctx.block());
    }

    @Override
    public Node visitGeneratorStmt(MyParser.GeneratorStmtContext ctx) {
        return function("Function* ", ctx.functionHead(), ctx.generatorBlock());
    }

    private Node function(String kind, MyParser.FunctionHeadContext head, ParseTree body) {
        return new Node(kind + head.ID().getText(), parameters(head.parameterList()), visit(body));
    }

    private Node parameters(MyParser.ParameterListContext ctx) {
        return new Node("Parameters", ctx == null ? List.of()
                : ctx.ID().stream().map(id -> new Node(id.getText())).toList());
    }

    @Override
    public Node visitBlock(MyParser.BlockContext ctx) {
        return new Node("Block", nodes(ctx.statement()));
    }

    @Override
    public Node visitGeneratorBlock(MyParser.GeneratorBlockContext ctx) {
        return new Node("Block", nodes(ctx.generatorStatement()));
    }

    @Override
    public Node visitYieldStatement(MyParser.YieldStatementContext ctx) {
        return ctx.expr() == null ? new Node("Yield") : new Node("Yield", visit(ctx.expr()));
    }

    @Override
    public Node visitAssignmentExpr(MyParser.AssignmentExprContext ctx) {
        String operator = ctx.op.getType() == MyLexer.ASSIGN ? "" : ctx.op.getText() + " ";
        return new Node("Assign " + operator + ctx.target().getText(), visit(ctx.expr()));
    }

    @Override
    public Node visitArrowExpr(MyParser.ArrowExprContext ctx) {
        MyParser.ArrowParametersContext arguments = ctx.arrowParameters();
        Node params = arguments.ID() == null ? parameters(arguments.parameterList())
                : new Node("Parameters", new Node(arguments.ID().getText()));
        return new Node("Arrow =>", params, visit(ctx.block() == null ? ctx.expr() : ctx.block()));
    }

    @Override
    public Node visitValueExpr(MyParser.ValueExprContext ctx) {
        return visit(ctx.conditional());
    }

    @Override
    public Node visitConditional(MyParser.ConditionalContext ctx) {
        Node test = visit(ctx.value());
        if (ctx.QUESTION() == null) {
            return test;
        }
        return new Node("Conditional ?:", new Node("Test", test),
                new Node("Then", visit(ctx.expr(0))), new Node("Else", visit(ctx.expr(1))));
    }

    @Override
    public Node visitUpdateExpr(MyParser.UpdateExprContext ctx) {
        return new Node("Postfix " + ctx.op.getText(), new Node(ctx.target().getText()));
    }

    @Override
    public Node visitPostfixExpr(MyParser.PostfixExprContext ctx) {
        Node result = visit(ctx.postfix());
        MyParser.PostfixContext part = ctx.postfix();
        while (true) {
            if (part instanceof MyParser.MemberExprContext member) {
                if (member.optional != null) {
                    return new Node("Optional chain", result);
                }
                part = member.postfix();
            } else if (part instanceof MyParser.CallExprContext call) {
                part = call.postfix();
            } else {
                return result;
            }
        }
    }

    @Override
    public Node visitPrimaryExpr(MyParser.PrimaryExprContext ctx) {
        return visit(ctx.primary());
    }

    private String staticPath(MyParser.PostfixContext ctx) {
        if (ctx instanceof MyParser.PrimaryExprContext primary &&
                primary.primary() instanceof MyParser.NameExprContext name) {
            return name.ID().getText();
        }
        if (ctx instanceof MyParser.MemberExprContext member && member.optional == null) {
            String receiver = staticPath(member.postfix());
            return receiver == null ? null : receiver + "." + member.identifierName().getText();
        }
        return null;
    }

    @Override
    public Node visitMemberExpr(MyParser.MemberExprContext ctx) {
        String path = staticPath(ctx);
        if (path != null) {
            return new Node(path);
        }
        String operator = ctx.optional == null ? "." : "?.";
        return new Node("Member " + operator + ctx.identifierName().getText(), visit(ctx.postfix()));
    }

    @Override
    public Node visitCallExpr(MyParser.CallExprContext ctx) {
        String path = staticPath(ctx.postfix());
        List<Node> arguments = ctx.arguments() == null ? List.of() : nodes(ctx.arguments().expr());
        if (path != null) {
            return new Node("Call " + path, arguments);
        }
        List<Node> children = new ArrayList<>();
        children.add(new Node("Callee", visit(ctx.postfix())));
        children.addAll(arguments);
        return new Node("Call", children);
    }

    @Override
    public Node visitArrayExpr(MyParser.ArrayExprContext ctx) {
        return new Node("Array", ctx.arguments() == null ? List.of() : nodes(ctx.arguments().expr()));
    }

    @Override
    public Node visitObjectExpr(MyParser.ObjectExprContext ctx) {
        return new Node("Object", nodes(ctx.property()));
    }

    @Override
    public Node visitProperty(MyParser.PropertyContext ctx) {
        return new Node("Property " + ctx.identifierName().getText(), visit(ctx.expr()));
    }

    @Override
    public Node visitUnaryExpr(MyParser.UnaryExprContext ctx) {
        return new Node(ctx.op.getText(), visit(ctx.value()));
    }

    @Override
    public Node visitBinaryExpr(MyParser.BinaryExprContext ctx) {
        return new Node(ctx.op.getText(), visit(ctx.value(0)), visit(ctx.value(1)));
    }

    @Override
    public Node visitGroupedExpr(MyParser.GroupedExprContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Node visitNameExpr(MyParser.NameExprContext ctx) {
        return new Node(ctx.ID().getText());
    }

    @Override
    public Node visitLiteralExpr(MyParser.LiteralExprContext ctx) {
        String prefix = ctx.token.getType() == MyLexer.REGEX_LITERAL ? "Regex " : "";
        return new Node(prefix + oneLine(ctx.token.getText()));
    }

    @Override
    public Node visitTemplateExpr(MyParser.TemplateExprContext ctx) {
        MyParser.TemplateLiteralContext template = ctx.templateLiteral();
        List<Node> parts = new ArrayList<>();
        for (int i = 0; i < template.TEMPLATE_SUBST().size(); i++) {
            String raw = template.TEMPLATE_SUBST(i).getText();
            parts.add(new Node("Text ‹" + oneLine(raw.substring(i == 0 ? 1 : 0, raw.length() - 2)) + "›"));
            parts.add(new Node("Interpolation", visit(template.expr(i))));
        }
        String tail = template.TEMPLATE_END().getText();
        int tailStart = template.TEMPLATE_SUBST().isEmpty() ? 1 : 0;
        parts.add(new Node("Text ‹" + oneLine(tail.substring(tailStart, tail.length() - 1)) + "›"));
        return new Node("Template", parts);
    }

    private static String oneLine(String text) {
        return text.replace("\r\n", "⏎").replace("\r", "⏎").replace("\n", "⏎")
                   .replace("\u2028", "⏎").replace("\u2029", "⏎");
    }
}
