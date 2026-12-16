// Generated from MyParser.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MyParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STRING=1, MULTI_LINE_COMMENT=2, REGEX_LITERAL=3, LBRACE=4, RBRACE=5, BIGINT=6, 
		HEX_NUMBER=7, OCTAL_NUMBER=8, BINARY_NUMBER=9, FLOAT=10, INTEGER=11, INVALID_NUMBER=12, 
		HASHBANG_COMMENT=13, SINGLE_LINE_COMMENT=14, WS=15, LINE_TERMINATOR=16, 
		VAR=17, LET=18, CONST=19, FUNCTION=20, RETURN=21, IF=22, ELSE=23, SWITCH=24, 
		CASE=25, DEFAULT=26, BREAK=27, CONTINUE=28, FOR=29, WHILE=30, DO=31, TRY=32, 
		CATCH=33, FINALLY=34, THROW=35, CLASS=36, EXTENDS=37, SUPER=38, NEW=39, 
		THIS=40, TYPEOF=41, INSTANCEOF=42, VOID=43, DELETE=44, ASYNC=45, AWAIT=46, 
		YIELD=47, DEBUGGER=48, EXPORT=49, IMPORT=50, IN=51, OF=52, WITH=53, STATIC=54, 
		ENUM=55, IMPLEMENTS=56, INTERFACE=57, PACKAGE=58, PRIVATE=59, PROTECTED=60, 
		PUBLIC=61, BOOLEAN_LIT=62, NULL_LIT=63, STRICT_EQ=64, STRICT_NOT_EQ=65, 
		EQ=66, NOT_EQ=67, URSHIFT_ASSIGN=68, URSHIFT=69, RSHIFT_ASSIGN=70, RSHIFT=71, 
		LSHIFT_ASSIGN=72, LSHIFT=73, LTE=74, GTE=75, LT=76, GT=77, EXP_ASSIGN=78, 
		EXP=79, MUL_ASSIGN=80, DIV_ASSIGN=81, MOD_ASSIGN=82, ADD_ASSIGN=83, SUB_ASSIGN=84, 
		BIT_AND_ASSIGN=85, BIT_OR_ASSIGN=86, BIT_XOR_ASSIGN=87, NULLISH_ASSIGN=88, 
		AND_ASSIGN=89, OR_ASSIGN=90, INC=91, DEC=92, AND=93, OR=94, NULLISH=95, 
		ARROW=96, SPREAD=97, ADD=98, SUB=99, MUL=100, DIV=101, MOD=102, BIT_AND=103, 
		BIT_OR=104, BIT_XOR=105, BIT_NOT=106, NOT=107, ASSIGN=108, SEMI=109, COMMA=110, 
		DOT=111, QUESTION=112, COLON=113, LPAREN=114, RPAREN=115, LBRACK=116, 
		RBRACK=117, ID=118, TEMPLATE_SUBST=119, TEMPLATE_END=120, STR_BAD_DOUBLE_EOF=121, 
		STR_BAD_SINGLE_EOF=122, BLOCK_COMMENT_EOF=123, BACKTICK=124, STRING_DOUBLE_START=125, 
		STRING_SINGLE_START=126, BLOCK_COMMENT_START=127, TEMPLATE_DOLLAR=128;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_simpleStatement = 2, RULE_block = 3, 
		RULE_generatorBlock = 4, RULE_generatorStatement = 5, RULE_yieldStatement = 6, 
		RULE_functionHead = 7, RULE_parameterList = 8, RULE_arrowParameters = 9, 
		RULE_variableDeclarator = 10, RULE_eos = 11, RULE_expr = 12, RULE_conditional = 13, 
		RULE_target = 14, RULE_value = 15, RULE_postfix = 16, RULE_primary = 17, 
		RULE_property = 18, RULE_arguments = 19, RULE_templateLiteral = 20, RULE_identifierName = 21;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "simpleStatement", "block", "generatorBlock", 
			"generatorStatement", "yieldStatement", "functionHead", "parameterList", 
			"arrowParameters", "variableDeclarator", "eos", "expr", "conditional", 
			"target", "value", "postfix", "primary", "property", "arguments", "templateLiteral", 
			"identifierName"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, "'{'", "'}'", null, null, null, null, null, null, 
			null, null, null, null, null, "'var'", "'let'", "'const'", "'function'", 
			"'return'", "'if'", "'else'", "'switch'", "'case'", "'default'", "'break'", 
			"'continue'", "'for'", "'while'", "'do'", "'try'", "'catch'", "'finally'", 
			"'throw'", "'class'", "'extends'", "'super'", "'new'", "'this'", "'typeof'", 
			"'instanceof'", "'void'", "'delete'", "'async'", "'await'", "'yield'", 
			"'debugger'", "'export'", "'import'", "'in'", "'of'", "'with'", "'static'", 
			"'enum'", "'implements'", "'interface'", "'package'", "'private'", "'protected'", 
			"'public'", null, "'null'", "'==='", "'!=='", "'=='", "'!='", "'>>>='", 
			"'>>>'", "'>>='", "'>>'", "'<<='", "'<<'", "'<='", "'>='", "'<'", "'>'", 
			"'**='", "'**'", "'*='", "'/='", "'%='", "'+='", "'-='", "'&='", "'|='", 
			"'^='", "'??='", "'&&='", "'||='", "'++'", "'--'", "'&&'", "'||'", "'??'", 
			"'=>'", "'...'", "'+'", "'-'", null, "'/'", "'%'", "'&'", "'|'", "'^'", 
			"'~'", "'!'", "'='", "';'", "','", "'.'", "'?'", "':'", "'('", "')'", 
			"'['", "']'", null, "'${'", null, null, null, null, null, null, null, 
			"'/*'", "'$'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STRING", "MULTI_LINE_COMMENT", "REGEX_LITERAL", "LBRACE", "RBRACE", 
			"BIGINT", "HEX_NUMBER", "OCTAL_NUMBER", "BINARY_NUMBER", "FLOAT", "INTEGER", 
			"INVALID_NUMBER", "HASHBANG_COMMENT", "SINGLE_LINE_COMMENT", "WS", "LINE_TERMINATOR", 
			"VAR", "LET", "CONST", "FUNCTION", "RETURN", "IF", "ELSE", "SWITCH", 
			"CASE", "DEFAULT", "BREAK", "CONTINUE", "FOR", "WHILE", "DO", "TRY", 
			"CATCH", "FINALLY", "THROW", "CLASS", "EXTENDS", "SUPER", "NEW", "THIS", 
			"TYPEOF", "INSTANCEOF", "VOID", "DELETE", "ASYNC", "AWAIT", "YIELD", 
			"DEBUGGER", "EXPORT", "IMPORT", "IN", "OF", "WITH", "STATIC", "ENUM", 
			"IMPLEMENTS", "INTERFACE", "PACKAGE", "PRIVATE", "PROTECTED", "PUBLIC", 
			"BOOLEAN_LIT", "NULL_LIT", "STRICT_EQ", "STRICT_NOT_EQ", "EQ", "NOT_EQ", 
			"URSHIFT_ASSIGN", "URSHIFT", "RSHIFT_ASSIGN", "RSHIFT", "LSHIFT_ASSIGN", 
			"LSHIFT", "LTE", "GTE", "LT", "GT", "EXP_ASSIGN", "EXP", "MUL_ASSIGN", 
			"DIV_ASSIGN", "MOD_ASSIGN", "ADD_ASSIGN", "SUB_ASSIGN", "BIT_AND_ASSIGN", 
			"BIT_OR_ASSIGN", "BIT_XOR_ASSIGN", "NULLISH_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", 
			"INC", "DEC", "AND", "OR", "NULLISH", "ARROW", "SPREAD", "ADD", "SUB", 
			"MUL", "DIV", "MOD", "BIT_AND", "BIT_OR", "BIT_XOR", "BIT_NOT", "NOT", 
			"ASSIGN", "SEMI", "COMMA", "DOT", "QUESTION", "COLON", "LPAREN", "RPAREN", 
			"LBRACK", "RBRACK", "ID", "TEMPLATE_SUBST", "TEMPLATE_END", "STR_BAD_DOUBLE_EOF", 
			"STR_BAD_SINGLE_EOF", "BLOCK_COMMENT_EOF", "BACKTICK", "STRING_DOUBLE_START", 
			"STRING_SINGLE_START", "BLOCK_COMMENT_START", "TEMPLATE_DOLLAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "MyParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    private boolean lineTerminatorAhead() {
	        for (int i = getCurrentToken().getTokenIndex() - 1; i >= 0; i--) {
	            Token token = _input.get(i);
	            if (token.getChannel() == Token.DEFAULT_CHANNEL) {
	                // A recovered string can end with the line break that closed its lexer mode.
	                return token.getType() == STRING &&
	                        (token.getText().endsWith("\n") || token.getText().endsWith("\r"));
	            }
	            if (token.getType() == LINE_TERMINATOR ||
	                (token.getType() == MULTI_LINE_COMMENT &&
	                 token.getText().codePoints().anyMatch(c ->
	                     c == '\r' || c == '\n' || c == 0x2028 || c == 0x2029))) {
	                return true;
	            }
	        }
	        return false;
	    }

	    private boolean adjacentOptionalChain() {
	        Token question = _input.LT(1);
	        Token dot = _input.LT(2);
	        return question.getType() == QUESTION && dot.getType() == DOT
	                && question.getStopIndex() + 1 == dot.getStartIndex();
	    }

	public MyParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(MyParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(47);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611656331611467814L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 7670531L) != 0)) {
				{
				{
				setState(44);
				statement();
				}
				}
				setState(49);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(50);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public SimpleStatementContext simpleStatement() {
			return getRuleContext(SimpleStatementContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(54);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(52);
				simpleStatement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				block();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SimpleStatementContext extends ParserRuleContext {
		public SimpleStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleStatement; }
	 
		public SimpleStatementContext() { }
		public void copyFrom(SimpleStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationStmtContext extends SimpleStatementContext {
		public Token kind;
		public List<VariableDeclaratorContext> variableDeclarator() {
			return getRuleContexts(VariableDeclaratorContext.class);
		}
		public VariableDeclaratorContext variableDeclarator(int i) {
			return getRuleContext(VariableDeclaratorContext.class,i);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public TerminalNode VAR() { return getToken(MyParser.VAR, 0); }
		public TerminalNode LET() { return getToken(MyParser.LET, 0); }
		public TerminalNode CONST() { return getToken(MyParser.CONST, 0); }
		public List<TerminalNode> COMMA() { return getTokens(MyParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MyParser.COMMA, i);
		}
		public DeclarationStmtContext(SimpleStatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitDeclarationStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStmtContext extends SimpleStatementContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionStmtContext(SimpleStatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitExpressionStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionStmtContext extends SimpleStatementContext {
		public TerminalNode FUNCTION() { return getToken(MyParser.FUNCTION, 0); }
		public FunctionHeadContext functionHead() {
			return getRuleContext(FunctionHeadContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FunctionStmtContext(SimpleStatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitFunctionStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GeneratorStmtContext extends SimpleStatementContext {
		public TerminalNode FUNCTION() { return getToken(MyParser.FUNCTION, 0); }
		public TerminalNode MUL() { return getToken(MyParser.MUL, 0); }
		public FunctionHeadContext functionHead() {
			return getRuleContext(FunctionHeadContext.class,0);
		}
		public GeneratorBlockContext generatorBlock() {
			return getRuleContext(GeneratorBlockContext.class,0);
		}
		public GeneratorStmtContext(SimpleStatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitGeneratorStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStmtContext extends SimpleStatementContext {
		public TerminalNode SEMI() { return getToken(MyParser.SEMI, 0); }
		public EmptyStmtContext(SimpleStatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitEmptyStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleStatementContext simpleStatement() throws RecognitionException {
		SimpleStatementContext _localctx = new SimpleStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_simpleStatement);
		int _la;
		try {
			int _alt;
			setState(80);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				_localctx = new DeclarationStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(56);
				((DeclarationStmtContext)_localctx).kind = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 917504L) != 0)) ) {
					((DeclarationStmtContext)_localctx).kind = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(57);
				variableDeclarator();
				setState(62);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(58);
						match(COMMA);
						setState(59);
						variableDeclarator();
						}
						} 
					}
					setState(64);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				}
				setState(65);
				eos();
				}
				break;
			case 2:
				_localctx = new FunctionStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(67);
				match(FUNCTION);
				setState(68);
				functionHead();
				setState(69);
				block();
				}
				break;
			case 3:
				_localctx = new GeneratorStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(71);
				match(FUNCTION);
				setState(72);
				match(MUL);
				setState(73);
				functionHead();
				setState(74);
				generatorBlock();
				}
				break;
			case 4:
				_localctx = new ExpressionStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(76);
				expr();
				setState(77);
				eos();
				}
				break;
			case 5:
				_localctx = new EmptyStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(79);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(MyParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MyParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(LBRACE);
			setState(86);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611656331611467814L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 7670531L) != 0)) {
				{
				{
				setState(83);
				statement();
				}
				}
				setState(88);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(89);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GeneratorBlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(MyParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MyParser.RBRACE, 0); }
		public List<GeneratorStatementContext> generatorStatement() {
			return getRuleContexts(GeneratorStatementContext.class);
		}
		public GeneratorStatementContext generatorStatement(int i) {
			return getRuleContext(GeneratorStatementContext.class,i);
		}
		public GeneratorBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_generatorBlock; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitGeneratorBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GeneratorBlockContext generatorBlock() throws RecognitionException {
		GeneratorBlockContext _localctx = new GeneratorBlockContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_generatorBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			match(LBRACE);
			setState(95);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611515594123112486L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 7670531L) != 0)) {
				{
				{
				setState(92);
				generatorStatement();
				}
				}
				setState(97);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(98);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GeneratorStatementContext extends ParserRuleContext {
		public SimpleStatementContext simpleStatement() {
			return getRuleContext(SimpleStatementContext.class,0);
		}
		public GeneratorBlockContext generatorBlock() {
			return getRuleContext(GeneratorBlockContext.class,0);
		}
		public YieldStatementContext yieldStatement() {
			return getRuleContext(YieldStatementContext.class,0);
		}
		public GeneratorStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_generatorStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitGeneratorStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GeneratorStatementContext generatorStatement() throws RecognitionException {
		GeneratorStatementContext _localctx = new GeneratorStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_generatorStatement);
		try {
			setState(103);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(100);
				simpleStatement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(101);
				generatorBlock();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(102);
				yieldStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class YieldStatementContext extends ParserRuleContext {
		public TerminalNode YIELD() { return getToken(MyParser.YIELD, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public YieldStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_yieldStatement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitYieldStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final YieldStatementContext yieldStatement() throws RecognitionException {
		YieldStatementContext _localctx = new YieldStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_yieldStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			match(YIELD);
			setState(108);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(106);
				if (!(!lineTerminatorAhead())) throw new FailedPredicateException(this, "!lineTerminatorAhead()");
				setState(107);
				expr();
				}
				break;
			}
			setState(110);
			eos();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionHeadContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(MyParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(MyParser.RPAREN, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public FunctionHeadContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionHead; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitFunctionHead(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionHeadContext functionHead() throws RecognitionException {
		FunctionHeadContext _localctx = new FunctionHeadContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_functionHead);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			match(ID);
			setState(113);
			match(LPAREN);
			setState(115);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(114);
				parameterList();
				}
			}

			setState(117);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(MyParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(MyParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MyParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MyParser.COMMA, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_parameterList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(119);
			match(ID);
			setState(124);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(120);
					match(COMMA);
					setState(121);
					match(ID);
					}
					} 
				}
				setState(126);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			}
			setState(128);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(127);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowParametersContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(MyParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(MyParser.RPAREN, 0); }
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public ArrowParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowParameters; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitArrowParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowParametersContext arrowParameters() throws RecognitionException {
		ArrowParametersContext _localctx = new ArrowParametersContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_arrowParameters);
		int _la;
		try {
			setState(136);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(130);
				match(ID);
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(131);
				match(LPAREN);
				setState(133);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(132);
					parameterList();
					}
				}

				setState(135);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclaratorContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(MyParser.ASSIGN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VariableDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclarator; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitVariableDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclaratorContext variableDeclarator() throws RecognitionException {
		VariableDeclaratorContext _localctx = new VariableDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_variableDeclarator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(138);
			match(ID);
			setState(141);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				{
				setState(139);
				match(ASSIGN);
				setState(140);
				expr();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EosContext extends ParserRuleContext {
		public TerminalNode SEMI() { return getToken(MyParser.SEMI, 0); }
		public EosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eos; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitEos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EosContext eos() throws RecognitionException {
		EosContext _localctx = new EosContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_eos);
		try {
			setState(145);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(143);
				match(SEMI);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(144);
				if (!(_input.LA(1) == EOF || _input.LA(1) == RBRACE || lineTerminatorAhead())) throw new FailedPredicateException(this, "_input.LA(1) == EOF || _input.LA(1) == RBRACE || lineTerminatorAhead()");
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
	 
		public ExprContext() { }
		public void copyFrom(ExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExprContext extends ExprContext {
		public Token op;
		public TargetContext target() {
			return getRuleContext(TargetContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(MyParser.ASSIGN, 0); }
		public TerminalNode ADD_ASSIGN() { return getToken(MyParser.ADD_ASSIGN, 0); }
		public TerminalNode SUB_ASSIGN() { return getToken(MyParser.SUB_ASSIGN, 0); }
		public TerminalNode MUL_ASSIGN() { return getToken(MyParser.MUL_ASSIGN, 0); }
		public TerminalNode DIV_ASSIGN() { return getToken(MyParser.DIV_ASSIGN, 0); }
		public TerminalNode MOD_ASSIGN() { return getToken(MyParser.MOD_ASSIGN, 0); }
		public TerminalNode LSHIFT_ASSIGN() { return getToken(MyParser.LSHIFT_ASSIGN, 0); }
		public TerminalNode RSHIFT_ASSIGN() { return getToken(MyParser.RSHIFT_ASSIGN, 0); }
		public TerminalNode URSHIFT_ASSIGN() { return getToken(MyParser.URSHIFT_ASSIGN, 0); }
		public TerminalNode BIT_AND_ASSIGN() { return getToken(MyParser.BIT_AND_ASSIGN, 0); }
		public TerminalNode BIT_OR_ASSIGN() { return getToken(MyParser.BIT_OR_ASSIGN, 0); }
		public TerminalNode BIT_XOR_ASSIGN() { return getToken(MyParser.BIT_XOR_ASSIGN, 0); }
		public TerminalNode EXP_ASSIGN() { return getToken(MyParser.EXP_ASSIGN, 0); }
		public TerminalNode AND_ASSIGN() { return getToken(MyParser.AND_ASSIGN, 0); }
		public TerminalNode OR_ASSIGN() { return getToken(MyParser.OR_ASSIGN, 0); }
		public TerminalNode NULLISH_ASSIGN() { return getToken(MyParser.NULLISH_ASSIGN, 0); }
		public AssignmentExprContext(ExprContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitAssignmentExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ValueExprContext extends ExprContext {
		public ConditionalContext conditional() {
			return getRuleContext(ConditionalContext.class,0);
		}
		public ValueExprContext(ExprContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitValueExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrowExprContext extends ExprContext {
		public ArrowParametersContext arrowParameters() {
			return getRuleContext(ArrowParametersContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(MyParser.ARROW, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ArrowExprContext(ExprContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitArrowExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_expr);
		int _la;
		try {
			setState(158);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new AssignmentExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(147);
				target();
				setState(148);
				((AssignmentExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(((((_la - 68)) & ~0x3f) == 0 && ((1L << (_la - 68)) & 1099520013333L) != 0)) ) {
					((AssignmentExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(149);
				expr();
				}
				break;
			case 2:
				_localctx = new ArrowExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(151);
				arrowParameters();
				setState(152);
				match(ARROW);
				setState(155);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
				case 1:
					{
					setState(153);
					block();
					}
					break;
				case 2:
					{
					setState(154);
					expr();
					}
					break;
				}
				}
				break;
			case 3:
				_localctx = new ValueExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(157);
				conditional();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode QUESTION() { return getToken(MyParser.QUESTION, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode COLON() { return getToken(MyParser.COLON, 0); }
		public ConditionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditional; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitConditional(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalContext conditional() throws RecognitionException {
		ConditionalContext _localctx = new ConditionalContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_conditional);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			value(0);
			setState(166);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				setState(161);
				match(QUESTION);
				setState(162);
				expr();
				setState(163);
				match(COLON);
				setState(164);
				expr();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TargetContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public List<TerminalNode> DOT() { return getTokens(MyParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(MyParser.DOT, i);
		}
		public List<IdentifierNameContext> identifierName() {
			return getRuleContexts(IdentifierNameContext.class);
		}
		public IdentifierNameContext identifierName(int i) {
			return getRuleContext(IdentifierNameContext.class,i);
		}
		public TargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_target; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TargetContext target() throws RecognitionException {
		TargetContext _localctx = new TargetContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_target);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(168);
			match(ID);
			setState(173);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(169);
					match(DOT);
					setState(170);
					identifierName();
					}
					} 
				}
				setState(175);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
	 
		public ValueContext() { }
		public void copyFrom(ValueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExprContext extends ValueContext {
		public Token op;
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode ADD() { return getToken(MyParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(MyParser.SUB, 0); }
		public TerminalNode NOT() { return getToken(MyParser.NOT, 0); }
		public TerminalNode BIT_NOT() { return getToken(MyParser.BIT_NOT, 0); }
		public TerminalNode TYPEOF() { return getToken(MyParser.TYPEOF, 0); }
		public TerminalNode VOID() { return getToken(MyParser.VOID, 0); }
		public TerminalNode DELETE() { return getToken(MyParser.DELETE, 0); }
		public UnaryExprContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitUnaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BinaryExprContext extends ValueContext {
		public Token op;
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode MUL() { return getToken(MyParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(MyParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(MyParser.MOD, 0); }
		public TerminalNode ADD() { return getToken(MyParser.ADD, 0); }
		public TerminalNode SUB() { return getToken(MyParser.SUB, 0); }
		public TerminalNode LSHIFT() { return getToken(MyParser.LSHIFT, 0); }
		public TerminalNode RSHIFT() { return getToken(MyParser.RSHIFT, 0); }
		public TerminalNode URSHIFT() { return getToken(MyParser.URSHIFT, 0); }
		public TerminalNode LT() { return getToken(MyParser.LT, 0); }
		public TerminalNode LTE() { return getToken(MyParser.LTE, 0); }
		public TerminalNode GT() { return getToken(MyParser.GT, 0); }
		public TerminalNode GTE() { return getToken(MyParser.GTE, 0); }
		public TerminalNode IN() { return getToken(MyParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(MyParser.INSTANCEOF, 0); }
		public TerminalNode EQ() { return getToken(MyParser.EQ, 0); }
		public TerminalNode NOT_EQ() { return getToken(MyParser.NOT_EQ, 0); }
		public TerminalNode STRICT_EQ() { return getToken(MyParser.STRICT_EQ, 0); }
		public TerminalNode STRICT_NOT_EQ() { return getToken(MyParser.STRICT_NOT_EQ, 0); }
		public TerminalNode AND() { return getToken(MyParser.AND, 0); }
		public TerminalNode OR() { return getToken(MyParser.OR, 0); }
		public BinaryExprContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitBinaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UpdateExprContext extends ValueContext {
		public Token op;
		public TargetContext target() {
			return getRuleContext(TargetContext.class,0);
		}
		public TerminalNode INC() { return getToken(MyParser.INC, 0); }
		public TerminalNode DEC() { return getToken(MyParser.DEC, 0); }
		public UpdateExprContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitUpdateExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PostfixExprContext extends ValueContext {
		public PostfixContext postfix() {
			return getRuleContext(PostfixContext.class,0);
		}
		public PostfixExprContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitPostfixExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		return value(0);
	}

	private ValueContext value(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ValueContext _localctx = new ValueContext(_ctx, _parentState);
		ValueContext _prevctx = _localctx;
		int _startState = 30;
		enterRecursionRule(_localctx, 30, RULE_value, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(184);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				{
				_localctx = new UnaryExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(177);
				((UnaryExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 28587302322176L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 771L) != 0)) ) {
					((UnaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(178);
				value(10);
				}
				break;
			case 2:
				{
				_localctx = new UpdateExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(179);
				target();
				setState(180);
				if (!(!lineTerminatorAhead())) throw new FailedPredicateException(this, "!lineTerminatorAhead()");
				setState(181);
				((UpdateExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==INC || _la==DEC) ) {
					((UpdateExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 3:
				{
				_localctx = new PostfixExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(183);
				postfix(0);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(209);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(207);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
					case 1:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(186);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(187);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 7L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(188);
						value(10);
						}
						break;
					case 2:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(189);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(190);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==ADD || _la==SUB) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(191);
						value(9);
						}
						break;
					case 3:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(192);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(193);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 21L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(194);
						value(8);
						}
						break;
					case 4:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(195);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(196);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 42)) & ~0x3f) == 0 && ((1L << (_la - 42)) & 64424509953L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(197);
						value(7);
						}
						break;
					case 5:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(198);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(199);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 15L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(200);
						value(6);
						}
						break;
					case 6:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(201);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(202);
						((BinaryExprContext)_localctx).op = match(AND);
						setState(203);
						value(5);
						}
						break;
					case 7:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(204);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(205);
						((BinaryExprContext)_localctx).op = match(OR);
						setState(206);
						value(4);
						}
						break;
					}
					} 
				}
				setState(211);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PostfixContext extends ParserRuleContext {
		public PostfixContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_postfix; }
	 
		public PostfixContext() { }
		public void copyFrom(PostfixContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprContext extends PostfixContext {
		public PrimaryContext primary() {
			return getRuleContext(PrimaryContext.class,0);
		}
		public PrimaryExprContext(PostfixContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitPrimaryExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MemberExprContext extends PostfixContext {
		public Token optional;
		public PostfixContext postfix() {
			return getRuleContext(PostfixContext.class,0);
		}
		public TerminalNode DOT() { return getToken(MyParser.DOT, 0); }
		public IdentifierNameContext identifierName() {
			return getRuleContext(IdentifierNameContext.class,0);
		}
		public TerminalNode QUESTION() { return getToken(MyParser.QUESTION, 0); }
		public MemberExprContext(PostfixContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitMemberExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallExprContext extends PostfixContext {
		public PostfixContext postfix() {
			return getRuleContext(PostfixContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(MyParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(MyParser.RPAREN, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public CallExprContext(PostfixContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitCallExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PostfixContext postfix() throws RecognitionException {
		return postfix(0);
	}

	private PostfixContext postfix(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		PostfixContext _localctx = new PostfixContext(_ctx, _parentState);
		PostfixContext _prevctx = _localctx;
		int _startState = 32;
		enterRecursionRule(_localctx, 32, RULE_postfix, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			_localctx = new PrimaryExprContext(_localctx);
			_ctx = _localctx;
			_prevctx = _localctx;

			setState(213);
			primary();
			}
			_ctx.stop = _input.LT(-1);
			setState(230);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(228);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
					case 1:
						{
						_localctx = new MemberExprContext(new PostfixContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_postfix);
						setState(215);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(218);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
						case 1:
							{
							setState(216);
							if (!(adjacentOptionalChain())) throw new FailedPredicateException(this, "adjacentOptionalChain()");
							setState(217);
							((MemberExprContext)_localctx).optional = match(QUESTION);
							}
							break;
						}
						setState(220);
						match(DOT);
						setState(221);
						identifierName();
						}
						break;
					case 2:
						{
						_localctx = new CallExprContext(new PostfixContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_postfix);
						setState(222);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(223);
						match(LPAREN);
						setState(225);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611656331613433894L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 7668483L) != 0)) {
							{
							setState(224);
							arguments();
							}
						}

						setState(227);
						match(RPAREN);
						}
						break;
					}
					} 
				}
				setState(232);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryContext extends ParserRuleContext {
		public PrimaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primary; }
	 
		public PrimaryContext() { }
		public void copyFrom(PrimaryContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GroupedExprContext extends PrimaryContext {
		public TerminalNode LPAREN() { return getToken(MyParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(MyParser.RPAREN, 0); }
		public GroupedExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitGroupedExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateExprContext extends PrimaryContext {
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public TemplateExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitTemplateExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayExprContext extends PrimaryContext {
		public TerminalNode LBRACK() { return getToken(MyParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(MyParser.RBRACK, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ArrayExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitArrayExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectExprContext extends PrimaryContext {
		public TerminalNode LBRACE() { return getToken(MyParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MyParser.RBRACE, 0); }
		public List<PropertyContext> property() {
			return getRuleContexts(PropertyContext.class);
		}
		public PropertyContext property(int i) {
			return getRuleContext(PropertyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MyParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MyParser.COMMA, i);
		}
		public ObjectExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitObjectExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LiteralExprContext extends PrimaryContext {
		public Token token;
		public TerminalNode INTEGER() { return getToken(MyParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(MyParser.FLOAT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(MyParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(MyParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(MyParser.BINARY_NUMBER, 0); }
		public TerminalNode BIGINT() { return getToken(MyParser.BIGINT, 0); }
		public TerminalNode STRING() { return getToken(MyParser.STRING, 0); }
		public TerminalNode BOOLEAN_LIT() { return getToken(MyParser.BOOLEAN_LIT, 0); }
		public TerminalNode NULL_LIT() { return getToken(MyParser.NULL_LIT, 0); }
		public TerminalNode REGEX_LITERAL() { return getToken(MyParser.REGEX_LITERAL, 0); }
		public TerminalNode THIS() { return getToken(MyParser.THIS, 0); }
		public LiteralExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitLiteralExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NameExprContext extends PrimaryContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public NameExprContext(PrimaryContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitNameExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryContext primary() throws RecognitionException {
		PrimaryContext _localctx = new PrimaryContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_primary);
		int _la;
		try {
			int _alt;
			setState(260);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
				_localctx = new GroupedExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(233);
				match(LPAREN);
				setState(234);
				expr();
				setState(235);
				match(RPAREN);
				}
				break;
			case ID:
				_localctx = new NameExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(237);
				match(ID);
				}
				break;
			case STRING:
			case REGEX_LITERAL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case THIS:
			case BOOLEAN_LIT:
			case NULL_LIT:
				_localctx = new LiteralExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(238);
				((LiteralExprContext)_localctx).token = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611684918915756086L) != 0)) ) {
					((LiteralExprContext)_localctx).token = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case TEMPLATE_SUBST:
			case TEMPLATE_END:
				_localctx = new TemplateExprContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(239);
				templateLiteral();
				}
				break;
			case LBRACK:
				_localctx = new ArrayExprContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(240);
				match(LBRACK);
				setState(242);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -4611656331613433894L) != 0) || ((((_la - 98)) & ~0x3f) == 0 && ((1L << (_la - 98)) & 7668483L) != 0)) {
					{
					setState(241);
					arguments();
					}
				}

				setState(244);
				match(RBRACK);
				}
				break;
			case LBRACE:
				_localctx = new ObjectExprContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(245);
				match(LBRACE);
				setState(257);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -131072L) != 0) || _la==ID) {
					{
					setState(246);
					property();
					setState(251);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(247);
							match(COMMA);
							setState(248);
							property();
							}
							} 
						}
						setState(253);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
					}
					setState(255);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(254);
						match(COMMA);
						}
					}

					}
				}

				setState(259);
				match(RBRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyContext extends ParserRuleContext {
		public IdentifierNameContext identifierName() {
			return getRuleContext(IdentifierNameContext.class,0);
		}
		public TerminalNode COLON() { return getToken(MyParser.COLON, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_property);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(262);
			identifierName();
			setState(263);
			match(COLON);
			setState(264);
			expr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(MyParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(MyParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_arguments);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(266);
			expr();
			setState(271);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(267);
					match(COMMA);
					setState(268);
					expr();
					}
					} 
				}
				setState(273);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			}
			setState(275);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(274);
				match(COMMA);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends ParserRuleContext {
		public TerminalNode TEMPLATE_END() { return getToken(MyParser.TEMPLATE_END, 0); }
		public List<TerminalNode> TEMPLATE_SUBST() { return getTokens(MyParser.TEMPLATE_SUBST); }
		public TerminalNode TEMPLATE_SUBST(int i) {
			return getToken(MyParser.TEMPLATE_SUBST, i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(MyParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(MyParser.RBRACE, i);
		}
		public TemplateLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteral; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitTemplateLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateLiteralContext templateLiteral() throws RecognitionException {
		TemplateLiteralContext _localctx = new TemplateLiteralContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_templateLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(283);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TEMPLATE_SUBST) {
				{
				{
				setState(277);
				match(TEMPLATE_SUBST);
				setState(278);
				expr();
				setState(279);
				match(RBRACE);
				}
				}
				setState(285);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(286);
			match(TEMPLATE_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierNameContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public TerminalNode BOOLEAN_LIT() { return getToken(MyParser.BOOLEAN_LIT, 0); }
		public TerminalNode NULL_LIT() { return getToken(MyParser.NULL_LIT, 0); }
		public TerminalNode VAR() { return getToken(MyParser.VAR, 0); }
		public TerminalNode LET() { return getToken(MyParser.LET, 0); }
		public TerminalNode CONST() { return getToken(MyParser.CONST, 0); }
		public TerminalNode FUNCTION() { return getToken(MyParser.FUNCTION, 0); }
		public TerminalNode RETURN() { return getToken(MyParser.RETURN, 0); }
		public TerminalNode IF() { return getToken(MyParser.IF, 0); }
		public TerminalNode ELSE() { return getToken(MyParser.ELSE, 0); }
		public TerminalNode SWITCH() { return getToken(MyParser.SWITCH, 0); }
		public TerminalNode CASE() { return getToken(MyParser.CASE, 0); }
		public TerminalNode DEFAULT() { return getToken(MyParser.DEFAULT, 0); }
		public TerminalNode BREAK() { return getToken(MyParser.BREAK, 0); }
		public TerminalNode CONTINUE() { return getToken(MyParser.CONTINUE, 0); }
		public TerminalNode FOR() { return getToken(MyParser.FOR, 0); }
		public TerminalNode WHILE() { return getToken(MyParser.WHILE, 0); }
		public TerminalNode DO() { return getToken(MyParser.DO, 0); }
		public TerminalNode TRY() { return getToken(MyParser.TRY, 0); }
		public TerminalNode CATCH() { return getToken(MyParser.CATCH, 0); }
		public TerminalNode FINALLY() { return getToken(MyParser.FINALLY, 0); }
		public TerminalNode THROW() { return getToken(MyParser.THROW, 0); }
		public TerminalNode CLASS() { return getToken(MyParser.CLASS, 0); }
		public TerminalNode EXTENDS() { return getToken(MyParser.EXTENDS, 0); }
		public TerminalNode SUPER() { return getToken(MyParser.SUPER, 0); }
		public TerminalNode NEW() { return getToken(MyParser.NEW, 0); }
		public TerminalNode THIS() { return getToken(MyParser.THIS, 0); }
		public TerminalNode TYPEOF() { return getToken(MyParser.TYPEOF, 0); }
		public TerminalNode INSTANCEOF() { return getToken(MyParser.INSTANCEOF, 0); }
		public TerminalNode VOID() { return getToken(MyParser.VOID, 0); }
		public TerminalNode DELETE() { return getToken(MyParser.DELETE, 0); }
		public TerminalNode ASYNC() { return getToken(MyParser.ASYNC, 0); }
		public TerminalNode AWAIT() { return getToken(MyParser.AWAIT, 0); }
		public TerminalNode YIELD() { return getToken(MyParser.YIELD, 0); }
		public TerminalNode DEBUGGER() { return getToken(MyParser.DEBUGGER, 0); }
		public TerminalNode EXPORT() { return getToken(MyParser.EXPORT, 0); }
		public TerminalNode IMPORT() { return getToken(MyParser.IMPORT, 0); }
		public TerminalNode IN() { return getToken(MyParser.IN, 0); }
		public TerminalNode OF() { return getToken(MyParser.OF, 0); }
		public TerminalNode WITH() { return getToken(MyParser.WITH, 0); }
		public TerminalNode STATIC() { return getToken(MyParser.STATIC, 0); }
		public TerminalNode ENUM() { return getToken(MyParser.ENUM, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(MyParser.IMPLEMENTS, 0); }
		public TerminalNode INTERFACE() { return getToken(MyParser.INTERFACE, 0); }
		public TerminalNode PACKAGE() { return getToken(MyParser.PACKAGE, 0); }
		public TerminalNode PRIVATE() { return getToken(MyParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(MyParser.PROTECTED, 0); }
		public TerminalNode PUBLIC() { return getToken(MyParser.PUBLIC, 0); }
		public IdentifierNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierName; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitIdentifierName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierNameContext identifierName() throws RecognitionException {
		IdentifierNameContext _localctx = new IdentifierNameContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_identifierName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(288);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & -131072L) != 0) || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 6:
			return yieldStatement_sempred((YieldStatementContext)_localctx, predIndex);
		case 11:
			return eos_sempred((EosContext)_localctx, predIndex);
		case 15:
			return value_sempred((ValueContext)_localctx, predIndex);
		case 16:
			return postfix_sempred((PostfixContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean yieldStatement_sempred(YieldStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return !lineTerminatorAhead();
		}
		return true;
	}
	private boolean eos_sempred(EosContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return _input.LA(1) == EOF || _input.LA(1) == RBRACE || lineTerminatorAhead();
		}
		return true;
	}
	private boolean value_sempred(ValueContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return !lineTerminatorAhead();
		case 3:
			return precpred(_ctx, 9);
		case 4:
			return precpred(_ctx, 8);
		case 5:
			return precpred(_ctx, 7);
		case 6:
			return precpred(_ctx, 6);
		case 7:
			return precpred(_ctx, 5);
		case 8:
			return precpred(_ctx, 4);
		case 9:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean postfix_sempred(PostfixContext _localctx, int predIndex) {
		switch (predIndex) {
		case 10:
			return precpred(_ctx, 3);
		case 11:
			return adjacentOptionalChain();
		case 12:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0080\u0123\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0001\u0000\u0005\u0000.\b\u0000\n\u0000\f\u00001\t\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u00017\b\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002=\b\u0002\n\u0002"+
		"\f\u0002@\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002Q\b"+
		"\u0002\u0001\u0003\u0001\u0003\u0005\u0003U\b\u0003\n\u0003\f\u0003X\t"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0005\u0004^\b"+
		"\u0004\n\u0004\f\u0004a\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005h\b\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006m\b\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007t\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0005\b{\b\b\n\b\f\b~\t\b\u0001\b\u0003\b\u0081\b\b"+
		"\u0001\t\u0001\t\u0001\t\u0003\t\u0086\b\t\u0001\t\u0003\t\u0089\b\t\u0001"+
		"\n\u0001\n\u0001\n\u0003\n\u008e\b\n\u0001\u000b\u0001\u000b\u0003\u000b"+
		"\u0092\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0003\f\u009c\b\f\u0001\f\u0003\f\u009f\b\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0003\r\u00a7\b\r\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0005\u000e\u00ac\b\u000e\n\u000e\f\u000e\u00af\t\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0003\u000f\u00b9\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0005\u000f\u00d0\b\u000f\n\u000f\f\u000f\u00d3\t\u000f\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u00db"+
		"\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003"+
		"\u0010\u00e2\b\u0010\u0001\u0010\u0005\u0010\u00e5\b\u0010\n\u0010\f\u0010"+
		"\u00e8\t\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00f3\b\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011"+
		"\u00fa\b\u0011\n\u0011\f\u0011\u00fd\t\u0011\u0001\u0011\u0003\u0011\u0100"+
		"\b\u0011\u0003\u0011\u0102\b\u0011\u0001\u0011\u0003\u0011\u0105\b\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0005\u0013\u010e\b\u0013\n\u0013\f\u0013\u0111\t\u0013\u0001"+
		"\u0013\u0003\u0013\u0114\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0005\u0014\u011a\b\u0014\n\u0014\f\u0014\u011d\t\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0000\u0002\u001e \u0016"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u001e \"$&(*\u0000\u000b\u0001\u0000\u0011\u0013\u0006\u0000DD"+
		"FFHHNNPZll\u0004\u0000))+,bcjk\u0001\u0000[\\\u0001\u0000df\u0001\u0000"+
		"bc\u0003\u0000EEGGII\u0003\u0000**33JM\u0001\u0000@C\u0005\u0000\u0001"+
		"\u0001\u0003\u0003\u0006\u000b((>?\u0002\u0000\u0011?vv\u013d\u0000/\u0001"+
		"\u0000\u0000\u0000\u00026\u0001\u0000\u0000\u0000\u0004P\u0001\u0000\u0000"+
		"\u0000\u0006R\u0001\u0000\u0000\u0000\b[\u0001\u0000\u0000\u0000\ng\u0001"+
		"\u0000\u0000\u0000\fi\u0001\u0000\u0000\u0000\u000ep\u0001\u0000\u0000"+
		"\u0000\u0010w\u0001\u0000\u0000\u0000\u0012\u0088\u0001\u0000\u0000\u0000"+
		"\u0014\u008a\u0001\u0000\u0000\u0000\u0016\u0091\u0001\u0000\u0000\u0000"+
		"\u0018\u009e\u0001\u0000\u0000\u0000\u001a\u00a0\u0001\u0000\u0000\u0000"+
		"\u001c\u00a8\u0001\u0000\u0000\u0000\u001e\u00b8\u0001\u0000\u0000\u0000"+
		" \u00d4\u0001\u0000\u0000\u0000\"\u0104\u0001\u0000\u0000\u0000$\u0106"+
		"\u0001\u0000\u0000\u0000&\u010a\u0001\u0000\u0000\u0000(\u011b\u0001\u0000"+
		"\u0000\u0000*\u0120\u0001\u0000\u0000\u0000,.\u0003\u0002\u0001\u0000"+
		"-,\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001\u0000\u0000"+
		"\u0000/0\u0001\u0000\u0000\u000002\u0001\u0000\u0000\u00001/\u0001\u0000"+
		"\u0000\u000023\u0005\u0000\u0000\u00013\u0001\u0001\u0000\u0000\u0000"+
		"47\u0003\u0004\u0002\u000057\u0003\u0006\u0003\u000064\u0001\u0000\u0000"+
		"\u000065\u0001\u0000\u0000\u00007\u0003\u0001\u0000\u0000\u000089\u0007"+
		"\u0000\u0000\u00009>\u0003\u0014\n\u0000:;\u0005n\u0000\u0000;=\u0003"+
		"\u0014\n\u0000<:\u0001\u0000\u0000\u0000=@\u0001\u0000\u0000\u0000><\u0001"+
		"\u0000\u0000\u0000>?\u0001\u0000\u0000\u0000?A\u0001\u0000\u0000\u0000"+
		"@>\u0001\u0000\u0000\u0000AB\u0003\u0016\u000b\u0000BQ\u0001\u0000\u0000"+
		"\u0000CD\u0005\u0014\u0000\u0000DE\u0003\u000e\u0007\u0000EF\u0003\u0006"+
		"\u0003\u0000FQ\u0001\u0000\u0000\u0000GH\u0005\u0014\u0000\u0000HI\u0005"+
		"d\u0000\u0000IJ\u0003\u000e\u0007\u0000JK\u0003\b\u0004\u0000KQ\u0001"+
		"\u0000\u0000\u0000LM\u0003\u0018\f\u0000MN\u0003\u0016\u000b\u0000NQ\u0001"+
		"\u0000\u0000\u0000OQ\u0005m\u0000\u0000P8\u0001\u0000\u0000\u0000PC\u0001"+
		"\u0000\u0000\u0000PG\u0001\u0000\u0000\u0000PL\u0001\u0000\u0000\u0000"+
		"PO\u0001\u0000\u0000\u0000Q\u0005\u0001\u0000\u0000\u0000RV\u0005\u0004"+
		"\u0000\u0000SU\u0003\u0002\u0001\u0000TS\u0001\u0000\u0000\u0000UX\u0001"+
		"\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000\u0000"+
		"WY\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000YZ\u0005\u0005\u0000"+
		"\u0000Z\u0007\u0001\u0000\u0000\u0000[_\u0005\u0004\u0000\u0000\\^\u0003"+
		"\n\u0005\u0000]\\\u0001\u0000\u0000\u0000^a\u0001\u0000\u0000\u0000_]"+
		"\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`b\u0001\u0000\u0000"+
		"\u0000a_\u0001\u0000\u0000\u0000bc\u0005\u0005\u0000\u0000c\t\u0001\u0000"+
		"\u0000\u0000dh\u0003\u0004\u0002\u0000eh\u0003\b\u0004\u0000fh\u0003\f"+
		"\u0006\u0000gd\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000gf\u0001"+
		"\u0000\u0000\u0000h\u000b\u0001\u0000\u0000\u0000il\u0005/\u0000\u0000"+
		"jk\u0004\u0006\u0000\u0000km\u0003\u0018\f\u0000lj\u0001\u0000\u0000\u0000"+
		"lm\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000no\u0003\u0016\u000b"+
		"\u0000o\r\u0001\u0000\u0000\u0000pq\u0005v\u0000\u0000qs\u0005r\u0000"+
		"\u0000rt\u0003\u0010\b\u0000sr\u0001\u0000\u0000\u0000st\u0001\u0000\u0000"+
		"\u0000tu\u0001\u0000\u0000\u0000uv\u0005s\u0000\u0000v\u000f\u0001\u0000"+
		"\u0000\u0000w|\u0005v\u0000\u0000xy\u0005n\u0000\u0000y{\u0005v\u0000"+
		"\u0000zx\u0001\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000|z\u0001\u0000"+
		"\u0000\u0000|}\u0001\u0000\u0000\u0000}\u0080\u0001\u0000\u0000\u0000"+
		"~|\u0001\u0000\u0000\u0000\u007f\u0081\u0005n\u0000\u0000\u0080\u007f"+
		"\u0001\u0000\u0000\u0000\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0011"+
		"\u0001\u0000\u0000\u0000\u0082\u0089\u0005v\u0000\u0000\u0083\u0085\u0005"+
		"r\u0000\u0000\u0084\u0086\u0003\u0010\b\u0000\u0085\u0084\u0001\u0000"+
		"\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0087\u0001\u0000"+
		"\u0000\u0000\u0087\u0089\u0005s\u0000\u0000\u0088\u0082\u0001\u0000\u0000"+
		"\u0000\u0088\u0083\u0001\u0000\u0000\u0000\u0089\u0013\u0001\u0000\u0000"+
		"\u0000\u008a\u008d\u0005v\u0000\u0000\u008b\u008c\u0005l\u0000\u0000\u008c"+
		"\u008e\u0003\u0018\f\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008e"+
		"\u0001\u0000\u0000\u0000\u008e\u0015\u0001\u0000\u0000\u0000\u008f\u0092"+
		"\u0005m\u0000\u0000\u0090\u0092\u0004\u000b\u0001\u0000\u0091\u008f\u0001"+
		"\u0000\u0000\u0000\u0091\u0090\u0001\u0000\u0000\u0000\u0092\u0017\u0001"+
		"\u0000\u0000\u0000\u0093\u0094\u0003\u001c\u000e\u0000\u0094\u0095\u0007"+
		"\u0001\u0000\u0000\u0095\u0096\u0003\u0018\f\u0000\u0096\u009f\u0001\u0000"+
		"\u0000\u0000\u0097\u0098\u0003\u0012\t\u0000\u0098\u009b\u0005`\u0000"+
		"\u0000\u0099\u009c\u0003\u0006\u0003\u0000\u009a\u009c\u0003\u0018\f\u0000"+
		"\u009b\u0099\u0001\u0000\u0000\u0000\u009b\u009a\u0001\u0000\u0000\u0000"+
		"\u009c\u009f\u0001\u0000\u0000\u0000\u009d\u009f\u0003\u001a\r\u0000\u009e"+
		"\u0093\u0001\u0000\u0000\u0000\u009e\u0097\u0001\u0000\u0000\u0000\u009e"+
		"\u009d\u0001\u0000\u0000\u0000\u009f\u0019\u0001\u0000\u0000\u0000\u00a0"+
		"\u00a6\u0003\u001e\u000f\u0000\u00a1\u00a2\u0005p\u0000\u0000\u00a2\u00a3"+
		"\u0003\u0018\f\u0000\u00a3\u00a4\u0005q\u0000\u0000\u00a4\u00a5\u0003"+
		"\u0018\f\u0000\u00a5\u00a7\u0001\u0000\u0000\u0000\u00a6\u00a1\u0001\u0000"+
		"\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000\u00a7\u001b\u0001\u0000"+
		"\u0000\u0000\u00a8\u00ad\u0005v\u0000\u0000\u00a9\u00aa\u0005o\u0000\u0000"+
		"\u00aa\u00ac\u0003*\u0015\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac"+
		"\u00af\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ad"+
		"\u00ae\u0001\u0000\u0000\u0000\u00ae\u001d\u0001\u0000\u0000\u0000\u00af"+
		"\u00ad\u0001\u0000\u0000\u0000\u00b0\u00b1\u0006\u000f\uffff\uffff\u0000"+
		"\u00b1\u00b2\u0007\u0002\u0000\u0000\u00b2\u00b9\u0003\u001e\u000f\n\u00b3"+
		"\u00b4\u0003\u001c\u000e\u0000\u00b4\u00b5\u0004\u000f\u0002\u0000\u00b5"+
		"\u00b6\u0007\u0003\u0000\u0000\u00b6\u00b9\u0001\u0000\u0000\u0000\u00b7"+
		"\u00b9\u0003 \u0010\u0000\u00b8\u00b0\u0001\u0000\u0000\u0000\u00b8\u00b3"+
		"\u0001\u0000\u0000\u0000\u00b8\u00b7\u0001\u0000\u0000\u0000\u00b9\u00d1"+
		"\u0001\u0000\u0000\u0000\u00ba\u00bb\n\t\u0000\u0000\u00bb\u00bc\u0007"+
		"\u0004\u0000\u0000\u00bc\u00d0\u0003\u001e\u000f\n\u00bd\u00be\n\b\u0000"+
		"\u0000\u00be\u00bf\u0007\u0005\u0000\u0000\u00bf\u00d0\u0003\u001e\u000f"+
		"\t\u00c0\u00c1\n\u0007\u0000\u0000\u00c1\u00c2\u0007\u0006\u0000\u0000"+
		"\u00c2\u00d0\u0003\u001e\u000f\b\u00c3\u00c4\n\u0006\u0000\u0000\u00c4"+
		"\u00c5\u0007\u0007\u0000\u0000\u00c5\u00d0\u0003\u001e\u000f\u0007\u00c6"+
		"\u00c7\n\u0005\u0000\u0000\u00c7\u00c8\u0007\b\u0000\u0000\u00c8\u00d0"+
		"\u0003\u001e\u000f\u0006\u00c9\u00ca\n\u0004\u0000\u0000\u00ca\u00cb\u0005"+
		"]\u0000\u0000\u00cb\u00d0\u0003\u001e\u000f\u0005\u00cc\u00cd\n\u0003"+
		"\u0000\u0000\u00cd\u00ce\u0005^\u0000\u0000\u00ce\u00d0\u0003\u001e\u000f"+
		"\u0004\u00cf\u00ba\u0001\u0000\u0000\u0000\u00cf\u00bd\u0001\u0000\u0000"+
		"\u0000\u00cf\u00c0\u0001\u0000\u0000\u0000\u00cf\u00c3\u0001\u0000\u0000"+
		"\u0000\u00cf\u00c6\u0001\u0000\u0000\u0000\u00cf\u00c9\u0001\u0000\u0000"+
		"\u0000\u00cf\u00cc\u0001\u0000\u0000\u0000\u00d0\u00d3\u0001\u0000\u0000"+
		"\u0000\u00d1\u00cf\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000\u0000"+
		"\u0000\u00d2\u001f\u0001\u0000\u0000\u0000\u00d3\u00d1\u0001\u0000\u0000"+
		"\u0000\u00d4\u00d5\u0006\u0010\uffff\uffff\u0000\u00d5\u00d6\u0003\"\u0011"+
		"\u0000\u00d6\u00e6\u0001\u0000\u0000\u0000\u00d7\u00da\n\u0003\u0000\u0000"+
		"\u00d8\u00d9\u0004\u0010\u000b\u0000\u00d9\u00db\u0005p\u0000\u0000\u00da"+
		"\u00d8\u0001\u0000\u0000\u0000\u00da\u00db\u0001\u0000\u0000\u0000\u00db"+
		"\u00dc\u0001\u0000\u0000\u0000\u00dc\u00dd\u0005o\u0000\u0000\u00dd\u00e5"+
		"\u0003*\u0015\u0000\u00de\u00df\n\u0002\u0000\u0000\u00df\u00e1\u0005"+
		"r\u0000\u0000\u00e0\u00e2\u0003&\u0013\u0000\u00e1\u00e0\u0001\u0000\u0000"+
		"\u0000\u00e1\u00e2\u0001\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000"+
		"\u0000\u00e3\u00e5\u0005s\u0000\u0000\u00e4\u00d7\u0001\u0000\u0000\u0000"+
		"\u00e4\u00de\u0001\u0000\u0000\u0000\u00e5\u00e8\u0001\u0000\u0000\u0000"+
		"\u00e6\u00e4\u0001\u0000\u0000\u0000\u00e6\u00e7\u0001\u0000\u0000\u0000"+
		"\u00e7!\u0001\u0000\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ea\u0005r\u0000\u0000\u00ea\u00eb\u0003\u0018\f\u0000\u00eb\u00ec"+
		"\u0005s\u0000\u0000\u00ec\u0105\u0001\u0000\u0000\u0000\u00ed\u0105\u0005"+
		"v\u0000\u0000\u00ee\u0105\u0007\t\u0000\u0000\u00ef\u0105\u0003(\u0014"+
		"\u0000\u00f0\u00f2\u0005t\u0000\u0000\u00f1\u00f3\u0003&\u0013\u0000\u00f2"+
		"\u00f1\u0001\u0000\u0000\u0000\u00f2\u00f3\u0001\u0000\u0000\u0000\u00f3"+
		"\u00f4\u0001\u0000\u0000\u0000\u00f4\u0105\u0005u\u0000\u0000\u00f5\u0101"+
		"\u0005\u0004\u0000\u0000\u00f6\u00fb\u0003$\u0012\u0000\u00f7\u00f8\u0005"+
		"n\u0000\u0000\u00f8\u00fa\u0003$\u0012\u0000\u00f9\u00f7\u0001\u0000\u0000"+
		"\u0000\u00fa\u00fd\u0001\u0000\u0000\u0000\u00fb\u00f9\u0001\u0000\u0000"+
		"\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc\u00ff\u0001\u0000\u0000"+
		"\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fe\u0100\u0005n\u0000\u0000"+
		"\u00ff\u00fe\u0001\u0000\u0000\u0000\u00ff\u0100\u0001\u0000\u0000\u0000"+
		"\u0100\u0102\u0001\u0000\u0000\u0000\u0101\u00f6\u0001\u0000\u0000\u0000"+
		"\u0101\u0102\u0001\u0000\u0000\u0000\u0102\u0103\u0001\u0000\u0000\u0000"+
		"\u0103\u0105\u0005\u0005\u0000\u0000\u0104\u00e9\u0001\u0000\u0000\u0000"+
		"\u0104\u00ed\u0001\u0000\u0000\u0000\u0104\u00ee\u0001\u0000\u0000\u0000"+
		"\u0104\u00ef\u0001\u0000\u0000\u0000\u0104\u00f0\u0001\u0000\u0000\u0000"+
		"\u0104\u00f5\u0001\u0000\u0000\u0000\u0105#\u0001\u0000\u0000\u0000\u0106"+
		"\u0107\u0003*\u0015\u0000\u0107\u0108\u0005q\u0000\u0000\u0108\u0109\u0003"+
		"\u0018\f\u0000\u0109%\u0001\u0000\u0000\u0000\u010a\u010f\u0003\u0018"+
		"\f\u0000\u010b\u010c\u0005n\u0000\u0000\u010c\u010e\u0003\u0018\f\u0000"+
		"\u010d\u010b\u0001\u0000\u0000\u0000\u010e\u0111\u0001\u0000\u0000\u0000"+
		"\u010f\u010d\u0001\u0000\u0000\u0000\u010f\u0110\u0001\u0000\u0000\u0000"+
		"\u0110\u0113\u0001\u0000\u0000\u0000\u0111\u010f\u0001\u0000\u0000\u0000"+
		"\u0112\u0114\u0005n\u0000\u0000\u0113\u0112\u0001\u0000\u0000\u0000\u0113"+
		"\u0114\u0001\u0000\u0000\u0000\u0114\'\u0001\u0000\u0000\u0000\u0115\u0116"+
		"\u0005w\u0000\u0000\u0116\u0117\u0003\u0018\f\u0000\u0117\u0118\u0005"+
		"\u0005\u0000\u0000\u0118\u011a\u0001\u0000\u0000\u0000\u0119\u0115\u0001"+
		"\u0000\u0000\u0000\u011a\u011d\u0001\u0000\u0000\u0000\u011b\u0119\u0001"+
		"\u0000\u0000\u0000\u011b\u011c\u0001\u0000\u0000\u0000\u011c\u011e\u0001"+
		"\u0000\u0000\u0000\u011d\u011b\u0001\u0000\u0000\u0000\u011e\u011f\u0005"+
		"x\u0000\u0000\u011f)\u0001\u0000\u0000\u0000\u0120\u0121\u0007\n\u0000"+
		"\u0000\u0121+\u0001\u0000\u0000\u0000\"/6>PV_gls|\u0080\u0085\u0088\u008d"+
		"\u0091\u009b\u009e\u00a6\u00ad\u00b8\u00cf\u00d1\u00da\u00e1\u00e4\u00e6"+
		"\u00f2\u00fb\u00ff\u0101\u0104\u010f\u0113\u011b";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}