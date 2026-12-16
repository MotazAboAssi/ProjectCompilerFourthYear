// Generated from MyParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MyParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MyParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MyParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MyParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(MyParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code declarationStmt}
	 * labeled alternative in {@link MyParser#simpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationStmt(MyParser.DeclarationStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionStmt}
	 * labeled alternative in {@link MyParser#simpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionStmt(MyParser.FunctionStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code generatorStmt}
	 * labeled alternative in {@link MyParser#simpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeneratorStmt(MyParser.GeneratorStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expressionStmt}
	 * labeled alternative in {@link MyParser#simpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStmt(MyParser.ExpressionStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code emptyStmt}
	 * labeled alternative in {@link MyParser#simpleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStmt(MyParser.EmptyStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(MyParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#generatorBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeneratorBlock(MyParser.GeneratorBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#generatorStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeneratorStatement(MyParser.GeneratorStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#yieldStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYieldStatement(MyParser.YieldStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#functionHead}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionHead(MyParser.FunctionHeadContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(MyParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arrowParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowParameters(MyParser.ArrowParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#variableDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarator(MyParser.VariableDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#eos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEos(MyParser.EosContext ctx);
	/**
	 * Visit a parse tree produced by the {@code assignmentExpr}
	 * labeled alternative in {@link MyParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpr(MyParser.AssignmentExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrowExpr}
	 * labeled alternative in {@link MyParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowExpr(MyParser.ArrowExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code valueExpr}
	 * labeled alternative in {@link MyParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueExpr(MyParser.ValueExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#conditional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditional(MyParser.ConditionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#target}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTarget(MyParser.TargetContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryExpr}
	 * labeled alternative in {@link MyParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpr(MyParser.UnaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code binaryExpr}
	 * labeled alternative in {@link MyParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBinaryExpr(MyParser.BinaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code updateExpr}
	 * labeled alternative in {@link MyParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUpdateExpr(MyParser.UpdateExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code postfixExpr}
	 * labeled alternative in {@link MyParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixExpr(MyParser.PostfixExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code primaryExpr}
	 * labeled alternative in {@link MyParser#postfix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(MyParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code memberExpr}
	 * labeled alternative in {@link MyParser#postfix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberExpr(MyParser.MemberExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code callExpr}
	 * labeled alternative in {@link MyParser#postfix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallExpr(MyParser.CallExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code groupedExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupedExpr(MyParser.GroupedExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code nameExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNameExpr(MyParser.NameExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code literalExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralExpr(MyParser.LiteralExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code templateExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateExpr(MyParser.TemplateExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code arrayExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpr(MyParser.ArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code objectExpr}
	 * labeled alternative in {@link MyParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectExpr(MyParser.ObjectExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(MyParser.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(MyParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#templateLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(MyParser.TemplateLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link MyParser#identifierName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierName(MyParser.IdentifierNameContext ctx);
}