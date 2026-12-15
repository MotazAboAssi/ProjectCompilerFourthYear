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
		Template=1, STRING=2, REGEX_LITERAL=3, LBRACE=4, RBRACE=5, BIGINT=6, HEX_NUMBER=7, 
		OCTAL_NUMBER=8, BINARY_NUMBER=9, FLOAT=10, INTEGER=11, HASHBANG_COMMENT=12, 
		SINGLE_LINE_COMMENT=13, MULTI_LINE_COMMENT=14, BLOCK_COMMENT_EOF=15, WS=16, 
		LINE_TERMINATOR=17, VAR=18, LET=19, CONST=20, FUNCTION=21, RETURN=22, 
		IF=23, ELSE=24, SWITCH=25, CASE=26, DEFAULT=27, BREAK=28, CONTINUE=29, 
		FOR=30, WHILE=31, DO=32, TRY=33, CATCH=34, FINALLY=35, THROW=36, CLASS=37, 
		EXTENDS=38, SUPER=39, NEW=40, THIS=41, TYPEOF=42, INSTANCEOF=43, VOID=44, 
		DELETE=45, ASYNC=46, AWAIT=47, YIELD=48, DEBUGGER=49, EXPORT=50, IMPORT=51, 
		IN=52, OF=53, WITH=54, STATIC=55, ENUM=56, IMPLEMENTS=57, INTERFACE=58, 
		PACKAGE=59, PRIVATE=60, PROTECTED=61, PUBLIC=62, BOOLEAN_LIT=63, NULL_LIT=64, 
		STRICT_EQ=65, STRICT_NOT_EQ=66, EQ=67, NOT_EQ=68, URSHIFT_ASSIGN=69, URSHIFT=70, 
		RSHIFT_ASSIGN=71, RSHIFT=72, LSHIFT_ASSIGN=73, LSHIFT=74, LTE=75, GTE=76, 
		LT=77, GT=78, EXP_ASSIGN=79, EXP=80, MUL_ASSIGN=81, DIV_ASSIGN=82, MOD_ASSIGN=83, 
		ADD_ASSIGN=84, SUB_ASSIGN=85, BIT_AND_ASSIGN=86, BIT_OR_ASSIGN=87, BIT_XOR_ASSIGN=88, 
		NULLISH_ASSIGN=89, AND_ASSIGN=90, OR_ASSIGN=91, INC=92, DEC=93, AND=94, 
		OR=95, NULLISH=96, ARROW=97, SPREAD=98, ADD=99, SUB=100, MUL=101, DIV=102, 
		MOD=103, BIT_AND=104, BIT_OR=105, BIT_XOR=106, BIT_NOT=107, NOT=108, ASSIGN=109, 
		SEMI=110, COMMA=111, DOT=112, QUESTION=113, COLON=114, LPAREN=115, RPAREN=116, 
		LBRACK=117, RBRACK=118, ID=119, STR_BAD_DOUBLE_EOF=120, STR_BAD_SINGLE_EOF=121, 
		BACKTICK=122, STRING_DOUBLE_START=123, STRING_SINGLE_START=124, TEMPLATE_DOLLAR=125;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_block = 2, RULE_parameterList = 3, 
		RULE_arrowParameters = 4, RULE_variableDeclarator = 5, RULE_eos = 6, RULE_expr = 7, 
		RULE_conditional = 8, RULE_target = 9, RULE_value = 10, RULE_postfix = 11, 
		RULE_primary = 12, RULE_property = 13, RULE_arguments = 14, RULE_templateLiteral = 15, 
		RULE_identifierName = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "block", "parameterList", "arrowParameters", 
			"variableDeclarator", "eos", "expr", "conditional", "target", "value", 
			"postfix", "primary", "property", "arguments", "templateLiteral", "identifierName"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, "'{'", "'}'", null, null, null, null, null, null, 
			null, null, null, null, null, null, "'var'", "'let'", "'const'", "'function'", 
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
			"'=>'", "'...'", "'+'", "'-'", "'*'", "'/'", "'%'", "'&'", "'|'", "'^'", 
			"'~'", "'!'", "'='", "';'", "','", "'.'", "'?'", "':'", "'('", "')'", 
			"'['", "']'", null, null, null, null, null, null, "'$'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "Template", "STRING", "REGEX_LITERAL", "LBRACE", "RBRACE", "BIGINT", 
			"HEX_NUMBER", "OCTAL_NUMBER", "BINARY_NUMBER", "FLOAT", "INTEGER", "HASHBANG_COMMENT", 
			"SINGLE_LINE_COMMENT", "MULTI_LINE_COMMENT", "BLOCK_COMMENT_EOF", "WS", 
			"LINE_TERMINATOR", "VAR", "LET", "CONST", "FUNCTION", "RETURN", "IF", 
			"ELSE", "SWITCH", "CASE", "DEFAULT", "BREAK", "CONTINUE", "FOR", "WHILE", 
			"DO", "TRY", "CATCH", "FINALLY", "THROW", "CLASS", "EXTENDS", "SUPER", 
			"NEW", "THIS", "TYPEOF", "INSTANCEOF", "VOID", "DELETE", "ASYNC", "AWAIT", 
			"YIELD", "DEBUGGER", "EXPORT", "IMPORT", "IN", "OF", "WITH", "STATIC", 
			"ENUM", "IMPLEMENTS", "INTERFACE", "PACKAGE", "PRIVATE", "PROTECTED", 
			"PUBLIC", "BOOLEAN_LIT", "NULL_LIT", "STRICT_EQ", "STRICT_NOT_EQ", "EQ", 
			"NOT_EQ", "URSHIFT_ASSIGN", "URSHIFT", "RSHIFT_ASSIGN", "RSHIFT", "LSHIFT_ASSIGN", 
			"LSHIFT", "LTE", "GTE", "LT", "GT", "EXP_ASSIGN", "EXP", "MUL_ASSIGN", 
			"DIV_ASSIGN", "MOD_ASSIGN", "ADD_ASSIGN", "SUB_ASSIGN", "BIT_AND_ASSIGN", 
			"BIT_OR_ASSIGN", "BIT_XOR_ASSIGN", "NULLISH_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", 
			"INC", "DEC", "AND", "OR", "NULLISH", "ARROW", "SPREAD", "ADD", "SUB", 
			"MUL", "DIV", "MOD", "BIT_AND", "BIT_OR", "BIT_XOR", "BIT_NOT", "NOT", 
			"ASSIGN", "SEMI", "COMMA", "DOT", "QUESTION", "COLON", "LPAREN", "RPAREN", 
			"LBRACK", "RBRACK", "ID", "STR_BAD_DOUBLE_EOF", "STR_BAD_SINGLE_EOF", 
			"BACKTICK", "STRING_DOUBLE_START", "STRING_SINGLE_START", "TEMPLATE_DOLLAR"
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

	    private boolean templateSubstitutionAhead() {
	        return _input.LA(1) == Template && _input.LT(1).getText().endsWith("${");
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
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(34);
					statement(false);
					}
					} 
				}
				setState(39);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(40);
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
		public boolean inGenerator;
		public StatementContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public StatementContext(ParserRuleContext parent, int invokingState, boolean inGenerator) {
			super(parent, invokingState);
			this.inGenerator = inGenerator;
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
			this.inGenerator = ctx.inGenerator;
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationStmtContext extends StatementContext {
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
		public DeclarationStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitDeclarationStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockStmtContext extends StatementContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public BlockStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitBlockStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class YieldStmtContext extends StatementContext {
		public TerminalNode YIELD() { return getToken(MyParser.YIELD, 0); }
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public YieldStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitYieldStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStmtContext extends StatementContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public EosContext eos() {
			return getRuleContext(EosContext.class,0);
		}
		public ExpressionStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitExpressionStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionStmtContext extends StatementContext {
		public Token generator;
		public TerminalNode FUNCTION() { return getToken(MyParser.FUNCTION, 0); }
		public TerminalNode ID() { return getToken(MyParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(MyParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(MyParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public TerminalNode MUL() { return getToken(MyParser.MUL, 0); }
		public FunctionStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitFunctionStmt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStmtContext extends StatementContext {
		public TerminalNode SEMI() { return getToken(MyParser.SEMI, 0); }
		public EmptyStmtContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitEmptyStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement(boolean inGenerator) throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState(), inGenerator);
		enterRule(_localctx, 2, RULE_statement);
		int _la;
		try {
			int _alt;
			setState(76);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				_localctx = new DeclarationStmtContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(42);
				((DeclarationStmtContext)_localctx).kind = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1835008L) != 0)) ) {
					((DeclarationStmtContext)_localctx).kind = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(43);
				variableDeclarator();
				setState(48);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(44);
						match(COMMA);
						setState(45);
						variableDeclarator();
						}
						} 
					}
					setState(50);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
				}
				setState(51);
				eos();
				}
				break;
			case 2:
				_localctx = new FunctionStmtContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				match(FUNCTION);
				setState(55);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MUL) {
					{
					setState(54);
					((FunctionStmtContext)_localctx).generator = match(MUL);
					}
				}

				setState(57);
				match(ID);
				setState(58);
				match(LPAREN);
				setState(60);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(59);
					parameterList();
					}
				}

				setState(62);
				match(RPAREN);
				setState(63);
				block(((FunctionStmtContext)_localctx).generator != null);
				}
				break;
			case 3:
				_localctx = new YieldStmtContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(64);
				if (!(_localctx.inGenerator)) throw new FailedPredicateException(this, "$inGenerator");
				setState(65);
				match(YIELD);
				setState(68);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
				case 1:
					{
					setState(66);
					if (!(!lineTerminatorAhead())) throw new FailedPredicateException(this, "!lineTerminatorAhead()");
					setState(67);
					expr();
					}
					break;
				}
				setState(70);
				eos();
				}
				break;
			case 4:
				_localctx = new BlockStmtContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(71);
				block(_localctx.inGenerator);
				}
				break;
			case 5:
				_localctx = new ExpressionStmtContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(72);
				expr();
				setState(73);
				eos();
				}
				break;
			case 6:
				_localctx = new EmptyStmtContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(75);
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
		public boolean inGenerator;
		public TerminalNode LBRACE() { return getToken(MyParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(MyParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) { super(parent, invokingState); }
		public BlockContext(ParserRuleContext parent, int invokingState, boolean inGenerator) {
			super(parent, invokingState);
			this.inGenerator = inGenerator;
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MyParserVisitor ) return ((MyParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block(boolean inGenerator) throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState(), inGenerator);
		enterRule(_localctx, 4, RULE_block);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(LBRACE);
			setState(82);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(79);
					statement(_localctx.inGenerator);
					}
					} 
				}
				setState(84);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			setState(85);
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
		enterRule(_localctx, 6, RULE_parameterList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			match(ID);
			setState(92);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(88);
					match(COMMA);
					setState(89);
					match(ID);
					}
					} 
				}
				setState(94);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			setState(96);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(95);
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
		enterRule(_localctx, 8, RULE_arrowParameters);
		int _la;
		try {
			setState(104);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(98);
				match(ID);
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(99);
				match(LPAREN);
				setState(101);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(100);
					parameterList();
					}
				}

				setState(103);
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
		enterRule(_localctx, 10, RULE_variableDeclarator);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			match(ID);
			setState(109);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				{
				setState(107);
				match(ASSIGN);
				setState(108);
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
		enterRule(_localctx, 12, RULE_eos);
		try {
			setState(113);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(111);
				match(SEMI);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(112);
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
		enterRule(_localctx, 14, RULE_expr);
		int _la;
		try {
			setState(126);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				_localctx = new AssignmentExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(115);
				target();
				setState(116);
				((AssignmentExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 1099520013333L) != 0)) ) {
					((AssignmentExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(117);
				expr();
				}
				break;
			case 2:
				_localctx = new ArrowExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(119);
				arrowParameters();
				setState(120);
				match(ARROW);
				setState(123);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
				case 1:
					{
					setState(121);
					block(false);
					}
					break;
				case 2:
					{
					setState(122);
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
				setState(125);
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
		enterRule(_localctx, 16, RULE_conditional);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(128);
			value(0);
			setState(134);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				{
				setState(129);
				match(QUESTION);
				setState(130);
				expr();
				setState(131);
				match(COLON);
				setState(132);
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
		enterRule(_localctx, 18, RULE_target);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(136);
			match(ID);
			setState(141);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(137);
					match(DOT);
					setState(138);
					identifierName();
					}
					} 
				}
				setState(143);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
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
		int _startState = 20;
		enterRecursionRule(_localctx, 20, RULE_value, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				_localctx = new UnaryExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(145);
				((UnaryExprContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 57174604644352L) != 0) || ((((_la - 99)) & ~0x3f) == 0 && ((1L << (_la - 99)) & 771L) != 0)) ) {
					((UnaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(146);
				value(10);
				}
				break;
			case 2:
				{
				_localctx = new UpdateExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(147);
				target();
				setState(148);
				if (!(!lineTerminatorAhead())) throw new FailedPredicateException(this, "!lineTerminatorAhead()");
				setState(149);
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
				setState(151);
				postfix(0);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(177);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(175);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
					case 1:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(154);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(155);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 101)) & ~0x3f) == 0 && ((1L << (_la - 101)) & 7L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(156);
						value(10);
						}
						break;
					case 2:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(157);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(158);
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
						setState(159);
						value(9);
						}
						break;
					case 3:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(160);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(161);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 21L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(162);
						value(8);
						}
						break;
					case 4:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(163);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(164);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 43)) & ~0x3f) == 0 && ((1L << (_la - 43)) & 64424509953L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(165);
						value(7);
						}
						break;
					case 5:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(166);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(167);
						((BinaryExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 65)) & ~0x3f) == 0 && ((1L << (_la - 65)) & 15L) != 0)) ) {
							((BinaryExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(168);
						value(6);
						}
						break;
					case 6:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(169);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(170);
						((BinaryExprContext)_localctx).op = match(AND);
						setState(171);
						value(5);
						}
						break;
					case 7:
						{
						_localctx = new BinaryExprContext(new ValueContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_value);
						setState(172);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(173);
						((BinaryExprContext)_localctx).op = match(OR);
						setState(174);
						value(4);
						}
						break;
					}
					} 
				}
				setState(179);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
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
		int _startState = 22;
		enterRecursionRule(_localctx, 22, RULE_postfix, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			_localctx = new PrimaryExprContext(_localctx);
			_ctx = _localctx;
			_prevctx = _localctx;

			setState(181);
			primary();
			}
			_ctx.stop = _input.LT(-1);
			setState(198);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(196);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
					case 1:
						{
						_localctx = new MemberExprContext(new PostfixContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_postfix);
						setState(183);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(186);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
						case 1:
							{
							setState(184);
							if (!(adjacentOptionalChain())) throw new FailedPredicateException(this, "adjacentOptionalChain()");
							setState(185);
							((MemberExprContext)_localctx).optional = match(QUESTION);
							}
							break;
						}
						setState(188);
						match(DOT);
						setState(189);
						identifierName();
						}
						break;
					case 2:
						{
						_localctx = new CallExprContext(new PostfixContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_postfix);
						setState(190);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(191);
						match(LPAREN);
						setState(193);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
						case 1:
							{
							setState(192);
							arguments();
							}
							break;
						}
						setState(195);
						match(RPAREN);
						}
						break;
					}
					} 
				}
				setState(200);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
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
		enterRule(_localctx, 24, RULE_primary);
		int _la;
		try {
			int _alt;
			setState(228);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				_localctx = new GroupedExprContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				match(LPAREN);
				setState(202);
				expr();
				setState(203);
				match(RPAREN);
				}
				break;
			case 2:
				_localctx = new NameExprContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(205);
				match(ID);
				}
				break;
			case 3:
				_localctx = new LiteralExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(206);
				((LiteralExprContext)_localctx).token = _input.LT(1);
				_la = _input.LA(1);
				if ( !(((((_la - 2)) & ~0x3f) == 0 && ((1L << (_la - 2)) & 6917529577396896755L) != 0)) ) {
					((LiteralExprContext)_localctx).token = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 4:
				_localctx = new TemplateExprContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(207);
				templateLiteral();
				}
				break;
			case 5:
				_localctx = new ArrayExprContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(208);
				match(LBRACK);
				setState(210);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
				case 1:
					{
					setState(209);
					arguments();
					}
					break;
				}
				setState(212);
				match(RBRACK);
				}
				break;
			case 6:
				_localctx = new ObjectExprContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(213);
				match(LBRACE);
				setState(225);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -262144L) != 0) || _la==NULL_LIT || _la==ID) {
					{
					setState(214);
					property();
					setState(219);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(215);
							match(COMMA);
							setState(216);
							property();
							}
							} 
						}
						setState(221);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
					}
					setState(223);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(222);
						match(COMMA);
						}
					}

					}
				}

				setState(227);
				match(RBRACE);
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
		enterRule(_localctx, 26, RULE_property);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			identifierName();
			setState(231);
			match(COLON);
			setState(232);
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
		enterRule(_localctx, 28, RULE_arguments);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(234);
			expr();
			setState(239);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(235);
					match(COMMA);
					setState(236);
					expr();
					}
					} 
				}
				setState(241);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			}
			setState(243);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(242);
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
		public List<TerminalNode> Template() { return getTokens(MyParser.Template); }
		public TerminalNode Template(int i) {
			return getToken(MyParser.Template, i);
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
		enterRule(_localctx, 30, RULE_templateLiteral);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(252);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(245);
					if (!(templateSubstitutionAhead())) throw new FailedPredicateException(this, "templateSubstitutionAhead()");
					setState(246);
					match(Template);
					setState(247);
					expr();
					setState(248);
					match(RBRACE);
					}
					} 
				}
				setState(254);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,31,_ctx);
			}
			setState(255);
			if (!(!templateSubstitutionAhead())) throw new FailedPredicateException(this, "!templateSubstitutionAhead()");
			setState(256);
			match(Template);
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
		enterRule(_localctx, 32, RULE_identifierName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(258);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & -262144L) != 0) || _la==NULL_LIT || _la==ID) ) {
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
		case 1:
			return statement_sempred((StatementContext)_localctx, predIndex);
		case 6:
			return eos_sempred((EosContext)_localctx, predIndex);
		case 10:
			return value_sempred((ValueContext)_localctx, predIndex);
		case 11:
			return postfix_sempred((PostfixContext)_localctx, predIndex);
		case 15:
			return templateLiteral_sempred((TemplateLiteralContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean statement_sempred(StatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return _localctx.inGenerator;
		case 1:
			return !lineTerminatorAhead();
		}
		return true;
	}
	private boolean eos_sempred(EosContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return _input.LA(1) == EOF || _input.LA(1) == RBRACE || lineTerminatorAhead();
		}
		return true;
	}
	private boolean value_sempred(ValueContext _localctx, int predIndex) {
		switch (predIndex) {
		case 3:
			return !lineTerminatorAhead();
		case 4:
			return precpred(_ctx, 9);
		case 5:
			return precpred(_ctx, 8);
		case 6:
			return precpred(_ctx, 7);
		case 7:
			return precpred(_ctx, 6);
		case 8:
			return precpred(_ctx, 5);
		case 9:
			return precpred(_ctx, 4);
		case 10:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean postfix_sempred(PostfixContext _localctx, int predIndex) {
		switch (predIndex) {
		case 11:
			return precpred(_ctx, 3);
		case 12:
			return adjacentOptionalChain();
		case 13:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean templateLiteral_sempred(TemplateLiteralContext _localctx, int predIndex) {
		switch (predIndex) {
		case 14:
			return templateSubstitutionAhead();
		case 15:
			return !templateSubstitutionAhead();
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001}\u0105\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0001\u0000\u0005\u0000$\b\u0000\n\u0000\f\u0000"+
		"\'\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0005\u0001/\b\u0001\n\u0001\f\u00012\t\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u00018\b\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001=\b\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001E\b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0003\u0001M\b\u0001\u0001\u0002\u0001\u0002\u0005\u0002Q\b\u0002\n\u0002"+
		"\f\u0002T\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003[\b\u0003\n\u0003\f\u0003^\t\u0003\u0001\u0003\u0003"+
		"\u0003a\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004f\b\u0004"+
		"\u0001\u0004\u0003\u0004i\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005n\b\u0005\u0001\u0006\u0001\u0006\u0003\u0006r\b\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007|\b\u0007\u0001\u0007\u0003\u0007\u007f"+
		"\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u0087"+
		"\b\b\u0001\t\u0001\t\u0001\t\u0005\t\u008c\b\t\n\t\f\t\u008f\t\t\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u0099"+
		"\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0005\n\u00b0\b\n\n\n\f\n\u00b3\t\n\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b"+
		"\u00bb\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0003\u000b\u00c2\b\u000b\u0001\u000b\u0005\u000b\u00c5\b\u000b\n\u000b"+
		"\f\u000b\u00c8\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0003\f\u00d3\b\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0005\f\u00da\b\f\n\f\f\f\u00dd\t\f\u0001\f\u0003\f\u00e0\b"+
		"\f\u0003\f\u00e2\b\f\u0001\f\u0003\f\u00e5\b\f\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u00ee\b\u000e"+
		"\n\u000e\f\u000e\u00f1\t\u000e\u0001\u000e\u0003\u000e\u00f4\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00fb"+
		"\b\u000f\n\u000f\f\u000f\u00fe\t\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0000\u0002\u0014\u0016\u0011\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \u0000\u000b\u0001\u0000\u0012\u0014\u0006\u0000EEGGIIOOQ[mm\u0004"+
		"\u0000**,-cdkl\u0001\u0000\\]\u0001\u0000eg\u0001\u0000cd\u0003\u0000"+
		"FFHHJJ\u0003\u0000++44KN\u0001\u0000AD\u0004\u0000\u0002\u0003\u0006\u000b"+
		"))?@\u0002\u0000\u0012@ww\u0122\u0000%\u0001\u0000\u0000\u0000\u0002L"+
		"\u0001\u0000\u0000\u0000\u0004N\u0001\u0000\u0000\u0000\u0006W\u0001\u0000"+
		"\u0000\u0000\bh\u0001\u0000\u0000\u0000\nj\u0001\u0000\u0000\u0000\fq"+
		"\u0001\u0000\u0000\u0000\u000e~\u0001\u0000\u0000\u0000\u0010\u0080\u0001"+
		"\u0000\u0000\u0000\u0012\u0088\u0001\u0000\u0000\u0000\u0014\u0098\u0001"+
		"\u0000\u0000\u0000\u0016\u00b4\u0001\u0000\u0000\u0000\u0018\u00e4\u0001"+
		"\u0000\u0000\u0000\u001a\u00e6\u0001\u0000\u0000\u0000\u001c\u00ea\u0001"+
		"\u0000\u0000\u0000\u001e\u00fc\u0001\u0000\u0000\u0000 \u0102\u0001\u0000"+
		"\u0000\u0000\"$\u0003\u0002\u0001\u0000#\"\u0001\u0000\u0000\u0000$\'"+
		"\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000%&\u0001\u0000\u0000"+
		"\u0000&(\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000()\u0005\u0000"+
		"\u0000\u0001)\u0001\u0001\u0000\u0000\u0000*+\u0007\u0000\u0000\u0000"+
		"+0\u0003\n\u0005\u0000,-\u0005o\u0000\u0000-/\u0003\n\u0005\u0000.,\u0001"+
		"\u0000\u0000\u0000/2\u0001\u0000\u0000\u00000.\u0001\u0000\u0000\u0000"+
		"01\u0001\u0000\u0000\u000013\u0001\u0000\u0000\u000020\u0001\u0000\u0000"+
		"\u000034\u0003\f\u0006\u00004M\u0001\u0000\u0000\u000057\u0005\u0015\u0000"+
		"\u000068\u0005e\u0000\u000076\u0001\u0000\u0000\u000078\u0001\u0000\u0000"+
		"\u000089\u0001\u0000\u0000\u00009:\u0005w\u0000\u0000:<\u0005s\u0000\u0000"+
		";=\u0003\u0006\u0003\u0000<;\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000"+
		"\u0000=>\u0001\u0000\u0000\u0000>?\u0005t\u0000\u0000?M\u0003\u0004\u0002"+
		"\u0000@A\u0004\u0001\u0000\u0001AD\u00050\u0000\u0000BC\u0004\u0001\u0001"+
		"\u0000CE\u0003\u000e\u0007\u0000DB\u0001\u0000\u0000\u0000DE\u0001\u0000"+
		"\u0000\u0000EF\u0001\u0000\u0000\u0000FM\u0003\f\u0006\u0000GM\u0003\u0004"+
		"\u0002\u0000HI\u0003\u000e\u0007\u0000IJ\u0003\f\u0006\u0000JM\u0001\u0000"+
		"\u0000\u0000KM\u0005n\u0000\u0000L*\u0001\u0000\u0000\u0000L5\u0001\u0000"+
		"\u0000\u0000L@\u0001\u0000\u0000\u0000LG\u0001\u0000\u0000\u0000LH\u0001"+
		"\u0000\u0000\u0000LK\u0001\u0000\u0000\u0000M\u0003\u0001\u0000\u0000"+
		"\u0000NR\u0005\u0004\u0000\u0000OQ\u0003\u0002\u0001\u0000PO\u0001\u0000"+
		"\u0000\u0000QT\u0001\u0000\u0000\u0000RP\u0001\u0000\u0000\u0000RS\u0001"+
		"\u0000\u0000\u0000SU\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000"+
		"UV\u0005\u0005\u0000\u0000V\u0005\u0001\u0000\u0000\u0000W\\\u0005w\u0000"+
		"\u0000XY\u0005o\u0000\u0000Y[\u0005w\u0000\u0000ZX\u0001\u0000\u0000\u0000"+
		"[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000"+
		"\u0000]`\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000_a\u0005o\u0000"+
		"\u0000`_\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000a\u0007\u0001"+
		"\u0000\u0000\u0000bi\u0005w\u0000\u0000ce\u0005s\u0000\u0000df\u0003\u0006"+
		"\u0003\u0000ed\u0001\u0000\u0000\u0000ef\u0001\u0000\u0000\u0000fg\u0001"+
		"\u0000\u0000\u0000gi\u0005t\u0000\u0000hb\u0001\u0000\u0000\u0000hc\u0001"+
		"\u0000\u0000\u0000i\t\u0001\u0000\u0000\u0000jm\u0005w\u0000\u0000kl\u0005"+
		"m\u0000\u0000ln\u0003\u000e\u0007\u0000mk\u0001\u0000\u0000\u0000mn\u0001"+
		"\u0000\u0000\u0000n\u000b\u0001\u0000\u0000\u0000or\u0005n\u0000\u0000"+
		"pr\u0004\u0006\u0002\u0000qo\u0001\u0000\u0000\u0000qp\u0001\u0000\u0000"+
		"\u0000r\r\u0001\u0000\u0000\u0000st\u0003\u0012\t\u0000tu\u0007\u0001"+
		"\u0000\u0000uv\u0003\u000e\u0007\u0000v\u007f\u0001\u0000\u0000\u0000"+
		"wx\u0003\b\u0004\u0000x{\u0005a\u0000\u0000y|\u0003\u0004\u0002\u0000"+
		"z|\u0003\u000e\u0007\u0000{y\u0001\u0000\u0000\u0000{z\u0001\u0000\u0000"+
		"\u0000|\u007f\u0001\u0000\u0000\u0000}\u007f\u0003\u0010\b\u0000~s\u0001"+
		"\u0000\u0000\u0000~w\u0001\u0000\u0000\u0000~}\u0001\u0000\u0000\u0000"+
		"\u007f\u000f\u0001\u0000\u0000\u0000\u0080\u0086\u0003\u0014\n\u0000\u0081"+
		"\u0082\u0005q\u0000\u0000\u0082\u0083\u0003\u000e\u0007\u0000\u0083\u0084"+
		"\u0005r\u0000\u0000\u0084\u0085\u0003\u000e\u0007\u0000\u0085\u0087\u0001"+
		"\u0000\u0000\u0000\u0086\u0081\u0001\u0000\u0000\u0000\u0086\u0087\u0001"+
		"\u0000\u0000\u0000\u0087\u0011\u0001\u0000\u0000\u0000\u0088\u008d\u0005"+
		"w\u0000\u0000\u0089\u008a\u0005p\u0000\u0000\u008a\u008c\u0003 \u0010"+
		"\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008c\u008f\u0001\u0000\u0000"+
		"\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008e\u0001\u0000\u0000"+
		"\u0000\u008e\u0013\u0001\u0000\u0000\u0000\u008f\u008d\u0001\u0000\u0000"+
		"\u0000\u0090\u0091\u0006\n\uffff\uffff\u0000\u0091\u0092\u0007\u0002\u0000"+
		"\u0000\u0092\u0099\u0003\u0014\n\n\u0093\u0094\u0003\u0012\t\u0000\u0094"+
		"\u0095\u0004\n\u0003\u0000\u0095\u0096\u0007\u0003\u0000\u0000\u0096\u0099"+
		"\u0001\u0000\u0000\u0000\u0097\u0099\u0003\u0016\u000b\u0000\u0098\u0090"+
		"\u0001\u0000\u0000\u0000\u0098\u0093\u0001\u0000\u0000\u0000\u0098\u0097"+
		"\u0001\u0000\u0000\u0000\u0099\u00b1\u0001\u0000\u0000\u0000\u009a\u009b"+
		"\n\t\u0000\u0000\u009b\u009c\u0007\u0004\u0000\u0000\u009c\u00b0\u0003"+
		"\u0014\n\n\u009d\u009e\n\b\u0000\u0000\u009e\u009f\u0007\u0005\u0000\u0000"+
		"\u009f\u00b0\u0003\u0014\n\t\u00a0\u00a1\n\u0007\u0000\u0000\u00a1\u00a2"+
		"\u0007\u0006\u0000\u0000\u00a2\u00b0\u0003\u0014\n\b\u00a3\u00a4\n\u0006"+
		"\u0000\u0000\u00a4\u00a5\u0007\u0007\u0000\u0000\u00a5\u00b0\u0003\u0014"+
		"\n\u0007\u00a6\u00a7\n\u0005\u0000\u0000\u00a7\u00a8\u0007\b\u0000\u0000"+
		"\u00a8\u00b0\u0003\u0014\n\u0006\u00a9\u00aa\n\u0004\u0000\u0000\u00aa"+
		"\u00ab\u0005^\u0000\u0000\u00ab\u00b0\u0003\u0014\n\u0005\u00ac\u00ad"+
		"\n\u0003\u0000\u0000\u00ad\u00ae\u0005_\u0000\u0000\u00ae\u00b0\u0003"+
		"\u0014\n\u0004\u00af\u009a\u0001\u0000\u0000\u0000\u00af\u009d\u0001\u0000"+
		"\u0000\u0000\u00af\u00a0\u0001\u0000\u0000\u0000\u00af\u00a3\u0001\u0000"+
		"\u0000\u0000\u00af\u00a6\u0001\u0000\u0000\u0000\u00af\u00a9\u0001\u0000"+
		"\u0000\u0000\u00af\u00ac\u0001\u0000\u0000\u0000\u00b0\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000"+
		"\u0000\u0000\u00b2\u0015\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b5\u0006\u000b\uffff\uffff\u0000\u00b5\u00b6\u0003"+
		"\u0018\f\u0000\u00b6\u00c6\u0001\u0000\u0000\u0000\u00b7\u00ba\n\u0003"+
		"\u0000\u0000\u00b8\u00b9\u0004\u000b\f\u0000\u00b9\u00bb\u0005q\u0000"+
		"\u0000\u00ba\u00b8\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000\u0000"+
		"\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005p\u0000\u0000"+
		"\u00bd\u00c5\u0003 \u0010\u0000\u00be\u00bf\n\u0002\u0000\u0000\u00bf"+
		"\u00c1\u0005s\u0000\u0000\u00c0\u00c2\u0003\u001c\u000e\u0000\u00c1\u00c0"+
		"\u0001\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c3"+
		"\u0001\u0000\u0000\u0000\u00c3\u00c5\u0005t\u0000\u0000\u00c4\u00b7\u0001"+
		"\u0000\u0000\u0000\u00c4\u00be\u0001\u0000\u0000\u0000\u00c5\u00c8\u0001"+
		"\u0000\u0000\u0000\u00c6\u00c4\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001"+
		"\u0000\u0000\u0000\u00c7\u0017\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001"+
		"\u0000\u0000\u0000\u00c9\u00ca\u0005s\u0000\u0000\u00ca\u00cb\u0003\u000e"+
		"\u0007\u0000\u00cb\u00cc\u0005t\u0000\u0000\u00cc\u00e5\u0001\u0000\u0000"+
		"\u0000\u00cd\u00e5\u0005w\u0000\u0000\u00ce\u00e5\u0007\t\u0000\u0000"+
		"\u00cf\u00e5\u0003\u001e\u000f\u0000\u00d0\u00d2\u0005u\u0000\u0000\u00d1"+
		"\u00d3\u0003\u001c\u000e\u0000\u00d2\u00d1\u0001\u0000\u0000\u0000\u00d2"+
		"\u00d3\u0001\u0000\u0000\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4"+
		"\u00e5\u0005v\u0000\u0000\u00d5\u00e1\u0005\u0004\u0000\u0000\u00d6\u00db"+
		"\u0003\u001a\r\u0000\u00d7\u00d8\u0005o\u0000\u0000\u00d8\u00da\u0003"+
		"\u001a\r\u0000\u00d9\u00d7\u0001\u0000\u0000\u0000\u00da\u00dd\u0001\u0000"+
		"\u0000\u0000\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000"+
		"\u0000\u0000\u00dc\u00df\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000"+
		"\u0000\u0000\u00de\u00e0\u0005o\u0000\u0000\u00df\u00de\u0001\u0000\u0000"+
		"\u0000\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e2\u0001\u0000\u0000"+
		"\u0000\u00e1\u00d6\u0001\u0000\u0000\u0000\u00e1\u00e2\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e5\u0005\u0005\u0000"+
		"\u0000\u00e4\u00c9\u0001\u0000\u0000\u0000\u00e4\u00cd\u0001\u0000\u0000"+
		"\u0000\u00e4\u00ce\u0001\u0000\u0000\u0000\u00e4\u00cf\u0001\u0000\u0000"+
		"\u0000\u00e4\u00d0\u0001\u0000\u0000\u0000\u00e4\u00d5\u0001\u0000\u0000"+
		"\u0000\u00e5\u0019\u0001\u0000\u0000\u0000\u00e6\u00e7\u0003 \u0010\u0000"+
		"\u00e7\u00e8\u0005r\u0000\u0000\u00e8\u00e9\u0003\u000e\u0007\u0000\u00e9"+
		"\u001b\u0001\u0000\u0000\u0000\u00ea\u00ef\u0003\u000e\u0007\u0000\u00eb"+
		"\u00ec\u0005o\u0000\u0000\u00ec\u00ee\u0003\u000e\u0007\u0000\u00ed\u00eb"+
		"\u0001\u0000\u0000\u0000\u00ee\u00f1\u0001\u0000\u0000\u0000\u00ef\u00ed"+
		"\u0001\u0000\u0000\u0000\u00ef\u00f0\u0001\u0000\u0000\u0000\u00f0\u00f3"+
		"\u0001\u0000\u0000\u0000\u00f1\u00ef\u0001\u0000\u0000\u0000\u00f2\u00f4"+
		"\u0005o\u0000\u0000\u00f3\u00f2\u0001\u0000\u0000\u0000\u00f3\u00f4\u0001"+
		"\u0000\u0000\u0000\u00f4\u001d\u0001\u0000\u0000\u0000\u00f5\u00f6\u0004"+
		"\u000f\u000e\u0000\u00f6\u00f7\u0005\u0001\u0000\u0000\u00f7\u00f8\u0003"+
		"\u000e\u0007\u0000\u00f8\u00f9\u0005\u0005\u0000\u0000\u00f9\u00fb\u0001"+
		"\u0000\u0000\u0000\u00fa\u00f5\u0001\u0000\u0000\u0000\u00fb\u00fe\u0001"+
		"\u0000\u0000\u0000\u00fc\u00fa\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001"+
		"\u0000\u0000\u0000\u00fd\u00ff\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001"+
		"\u0000\u0000\u0000\u00ff\u0100\u0004\u000f\u000f\u0000\u0100\u0101\u0005"+
		"\u0001\u0000\u0000\u0101\u001f\u0001\u0000\u0000\u0000\u0102\u0103\u0007"+
		"\n\u0000\u0000\u0103!\u0001\u0000\u0000\u0000 %07<DLR\\`ehmq{~\u0086\u008d"+
		"\u0098\u00af\u00b1\u00ba\u00c1\u00c4\u00c6\u00d2\u00db\u00df\u00e1\u00e4"+
		"\u00ef\u00f3\u00fc";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}