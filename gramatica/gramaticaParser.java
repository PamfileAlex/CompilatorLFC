// Generated from gramatica.g4 by ANTLR 4.9
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class gramaticaParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.9", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		INTREG=1, REAL=2, SAU=3, SI=4, NU=5, EGAL=6, DIFERIT=7, MARE=8, MIC=9, 
		MARE_EGAL=10, MIC_EGAL=11, PLUS=12, MINUS=13, INMULTIRE=14, IMPARTIRE=15, 
		PLUS_ATR=16, INCREMENTARE=17, MINUS_ATR=18, DECREMENTARE=19, INMULTIRE_ATR=20, 
		IMPARITRE_ATR=21, PROCENT=22, PUTERE=23, CITIRE=24, SCRIERE=25, AMPERSAND=26, 
		DIEZ=27, PARANTEZA_D=28, PARANTEZA_I=29, ACOLADA_D=30, ACOLADA_I=31, DOUA_PUNCTE=32, 
		PUNCT=33, ATRIBUIRE=34, VIRGULA=35, PUNCT_VIRGULA=36, DACA=37, ALTFEL=38, 
		PENTRU=39, CAT_TIMP=40, EXECUTA=41, PANA_CAND=42, SELECTARE=43, CAZ=44, 
		INTRERUPE=45, FUNCTIE=46, COMENTARIU=47, SPATIU=48, VID=49, VARIABILA=50, 
		STRING=51, SPACE=52, OTHER=53;
	public static final int
		RULE_parsare = 0, RULE_bloc = 1, RULE_linie = 2, RULE_atribuire = 3, RULE_daca_parametrii = 4, 
		RULE_bloc_conditie = 5, RULE_bloc_declaratii = 6, RULE_cat_timp_parametrii = 7, 
		RULE_scrie = 8, RULE_expr = 9, RULE_atom = 10;
	private static String[] makeRuleNames() {
		return new String[] {
			"parsare", "bloc", "linie", "atribuire", "daca_parametrii", "bloc_conditie", 
			"bloc_declaratii", "cat_timp_parametrii", "scrie", "expr", "atom"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'||'", "'&&'", "'NU'", "'=='", "'!='", "'>'", "'<'", 
			"'>='", "'<='", "'+'", "'-'", "'*'", "'/'", "'+='", "'++'", "'-='", "'--'", 
			"'*='", "'/='", "'%'", "'^'", "'CITESTE'", "'SCRIE'", "'&'", "'#'", "'('", 
			"')'", "'{'", "'}'", "':'", "'.'", "'='", "','", "';'", "'DACA'", "'ALTFEL'", 
			"'PENTRU'", "'CAT_TIMP'", "'EXECUTA'", "'PANA_CAND'", "'SELECTARE'", 
			"'CAZ'", "'INTRERUPE'", "'FUNCTIE'", null, null, "'vid'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "INTREG", "REAL", "SAU", "SI", "NU", "EGAL", "DIFERIT", "MARE", 
			"MIC", "MARE_EGAL", "MIC_EGAL", "PLUS", "MINUS", "INMULTIRE", "IMPARTIRE", 
			"PLUS_ATR", "INCREMENTARE", "MINUS_ATR", "DECREMENTARE", "INMULTIRE_ATR", 
			"IMPARITRE_ATR", "PROCENT", "PUTERE", "CITIRE", "SCRIERE", "AMPERSAND", 
			"DIEZ", "PARANTEZA_D", "PARANTEZA_I", "ACOLADA_D", "ACOLADA_I", "DOUA_PUNCTE", 
			"PUNCT", "ATRIBUIRE", "VIRGULA", "PUNCT_VIRGULA", "DACA", "ALTFEL", "PENTRU", 
			"CAT_TIMP", "EXECUTA", "PANA_CAND", "SELECTARE", "CAZ", "INTRERUPE", 
			"FUNCTIE", "COMENTARIU", "SPATIU", "VID", "VARIABILA", "STRING", "SPACE", 
			"OTHER"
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
	public String getGrammarFileName() { return "gramatica.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public gramaticaParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ParsareContext extends ParserRuleContext {
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode EOF() { return getToken(gramaticaParser.EOF, 0); }
		public ParsareContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parsare; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterParsare(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitParsare(this);
		}
	}

	public final ParsareContext parsare() throws RecognitionException {
		ParsareContext _localctx = new ParsareContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_parsare);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(22);
			bloc();
			setState(23);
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

	public static class BlocContext extends ParserRuleContext {
		public List<LinieContext> linie() {
			return getRuleContexts(LinieContext.class);
		}
		public LinieContext linie(int i) {
			return getRuleContext(LinieContext.class,i);
		}
		public BlocContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterBloc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitBloc(this);
		}
	}

	public final BlocContext bloc() throws RecognitionException {
		BlocContext _localctx = new BlocContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_bloc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SCRIERE) | (1L << DACA) | (1L << CAT_TIMP) | (1L << VARIABILA))) != 0)) {
				{
				{
				setState(25);
				linie();
				}
				}
				setState(30);
				_errHandler.sync(this);
				_la = _input.LA(1);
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

	public static class LinieContext extends ParserRuleContext {
		public AtribuireContext atribuire() {
			return getRuleContext(AtribuireContext.class,0);
		}
		public Daca_parametriiContext daca_parametrii() {
			return getRuleContext(Daca_parametriiContext.class,0);
		}
		public Cat_timp_parametriiContext cat_timp_parametrii() {
			return getRuleContext(Cat_timp_parametriiContext.class,0);
		}
		public ScrieContext scrie() {
			return getRuleContext(ScrieContext.class,0);
		}
		public LinieContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_linie; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterLinie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitLinie(this);
		}
	}

	public final LinieContext linie() throws RecognitionException {
		LinieContext _localctx = new LinieContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_linie);
		try {
			setState(35);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VARIABILA:
				enterOuterAlt(_localctx, 1);
				{
				setState(31);
				atribuire();
				}
				break;
			case DACA:
				enterOuterAlt(_localctx, 2);
				{
				setState(32);
				daca_parametrii();
				}
				break;
			case CAT_TIMP:
				enterOuterAlt(_localctx, 3);
				{
				setState(33);
				cat_timp_parametrii();
				}
				break;
			case SCRIERE:
				enterOuterAlt(_localctx, 4);
				{
				setState(34);
				scrie();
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

	public static class AtribuireContext extends ParserRuleContext {
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode ATRIBUIRE() { return getToken(gramaticaParser.ATRIBUIRE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public TerminalNode INCREMENTARE() { return getToken(gramaticaParser.INCREMENTARE, 0); }
		public TerminalNode DECREMENTARE() { return getToken(gramaticaParser.DECREMENTARE, 0); }
		public AtribuireContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atribuire; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterAtribuire(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitAtribuire(this);
		}
	}

	public final AtribuireContext atribuire() throws RecognitionException {
		AtribuireContext _localctx = new AtribuireContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_atribuire);
		try {
			setState(48);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(37);
				match(VARIABILA);
				setState(38);
				match(ATRIBUIRE);
				setState(39);
				expr(0);
				setState(40);
				match(PUNCT_VIRGULA);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(42);
				match(VARIABILA);
				setState(43);
				match(INCREMENTARE);
				setState(44);
				match(PUNCT_VIRGULA);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(45);
				match(VARIABILA);
				setState(46);
				match(DECREMENTARE);
				setState(47);
				match(PUNCT_VIRGULA);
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

	public static class Daca_parametriiContext extends ParserRuleContext {
		public List<TerminalNode> DACA() { return getTokens(gramaticaParser.DACA); }
		public TerminalNode DACA(int i) {
			return getToken(gramaticaParser.DACA, i);
		}
		public List<Bloc_conditieContext> bloc_conditie() {
			return getRuleContexts(Bloc_conditieContext.class);
		}
		public Bloc_conditieContext bloc_conditie(int i) {
			return getRuleContext(Bloc_conditieContext.class,i);
		}
		public List<TerminalNode> ALTFEL() { return getTokens(gramaticaParser.ALTFEL); }
		public TerminalNode ALTFEL(int i) {
			return getToken(gramaticaParser.ALTFEL, i);
		}
		public Bloc_declaratiiContext bloc_declaratii() {
			return getRuleContext(Bloc_declaratiiContext.class,0);
		}
		public Daca_parametriiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_daca_parametrii; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterDaca_parametrii(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitDaca_parametrii(this);
		}
	}

	public final Daca_parametriiContext daca_parametrii() throws RecognitionException {
		Daca_parametriiContext _localctx = new Daca_parametriiContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_daca_parametrii);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(DACA);
			setState(51);
			bloc_conditie();
			setState(57);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(52);
					match(ALTFEL);
					setState(53);
					match(DACA);
					setState(54);
					bloc_conditie();
					}
					} 
				}
				setState(59);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			}
			setState(62);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(60);
				match(ALTFEL);
				setState(61);
				bloc_declaratii();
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

	public static class Bloc_conditieContext extends ParserRuleContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Bloc_declaratiiContext bloc_declaratii() {
			return getRuleContext(Bloc_declaratiiContext.class,0);
		}
		public Bloc_conditieContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc_conditie; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterBloc_conditie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitBloc_conditie(this);
		}
	}

	public final Bloc_conditieContext bloc_conditie() throws RecognitionException {
		Bloc_conditieContext _localctx = new Bloc_conditieContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_bloc_conditie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(64);
			expr(0);
			setState(65);
			bloc_declaratii();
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

	public static class Bloc_declaratiiContext extends ParserRuleContext {
		public TerminalNode ACOLADA_D() { return getToken(gramaticaParser.ACOLADA_D, 0); }
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode ACOLADA_I() { return getToken(gramaticaParser.ACOLADA_I, 0); }
		public LinieContext linie() {
			return getRuleContext(LinieContext.class,0);
		}
		public Bloc_declaratiiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc_declaratii; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterBloc_declaratii(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitBloc_declaratii(this);
		}
	}

	public final Bloc_declaratiiContext bloc_declaratii() throws RecognitionException {
		Bloc_declaratiiContext _localctx = new Bloc_declaratiiContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_bloc_declaratii);
		try {
			setState(72);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ACOLADA_D:
				enterOuterAlt(_localctx, 1);
				{
				setState(67);
				match(ACOLADA_D);
				setState(68);
				bloc();
				setState(69);
				match(ACOLADA_I);
				}
				break;
			case SCRIERE:
			case DACA:
			case CAT_TIMP:
			case VARIABILA:
				enterOuterAlt(_localctx, 2);
				{
				setState(71);
				linie();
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

	public static class Cat_timp_parametriiContext extends ParserRuleContext {
		public TerminalNode CAT_TIMP() { return getToken(gramaticaParser.CAT_TIMP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Bloc_declaratiiContext bloc_declaratii() {
			return getRuleContext(Bloc_declaratiiContext.class,0);
		}
		public Cat_timp_parametriiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cat_timp_parametrii; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterCat_timp_parametrii(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitCat_timp_parametrii(this);
		}
	}

	public final Cat_timp_parametriiContext cat_timp_parametrii() throws RecognitionException {
		Cat_timp_parametriiContext _localctx = new Cat_timp_parametriiContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_cat_timp_parametrii);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			match(CAT_TIMP);
			setState(75);
			expr(0);
			setState(76);
			bloc_declaratii();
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

	public static class ScrieContext extends ParserRuleContext {
		public TerminalNode SCRIERE() { return getToken(gramaticaParser.SCRIERE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public ScrieContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scrie; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterScrie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitScrie(this);
		}
	}

	public final ScrieContext scrie() throws RecognitionException {
		ScrieContext _localctx = new ScrieContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_scrie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(SCRIERE);
			setState(79);
			expr(0);
			setState(80);
			match(PUNCT_VIRGULA);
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

	public static class ExprContext extends ParserRuleContext {
		public Token op;
		public TerminalNode MINUS() { return getToken(gramaticaParser.MINUS, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode NU() { return getToken(gramaticaParser.NU, 0); }
		public AtomContext atom() {
			return getRuleContext(AtomContext.class,0);
		}
		public TerminalNode INMULTIRE() { return getToken(gramaticaParser.INMULTIRE, 0); }
		public TerminalNode IMPARTIRE() { return getToken(gramaticaParser.IMPARTIRE, 0); }
		public TerminalNode PROCENT() { return getToken(gramaticaParser.PROCENT, 0); }
		public TerminalNode PLUS() { return getToken(gramaticaParser.PLUS, 0); }
		public TerminalNode MIC_EGAL() { return getToken(gramaticaParser.MIC_EGAL, 0); }
		public TerminalNode MARE_EGAL() { return getToken(gramaticaParser.MARE_EGAL, 0); }
		public TerminalNode MIC() { return getToken(gramaticaParser.MIC, 0); }
		public TerminalNode MARE() { return getToken(gramaticaParser.MARE, 0); }
		public TerminalNode EGAL() { return getToken(gramaticaParser.EGAL, 0); }
		public TerminalNode DIFERIT() { return getToken(gramaticaParser.DIFERIT, 0); }
		public TerminalNode SI() { return getToken(gramaticaParser.SI, 0); }
		public TerminalNode SAU() { return getToken(gramaticaParser.SAU, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitExpr(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 18;
		enterRecursionRule(_localctx, 18, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(88);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
				{
				setState(83);
				match(MINUS);
				setState(84);
				expr(9);
				}
				break;
			case NU:
				{
				setState(85);
				match(NU);
				setState(86);
				expr(8);
				}
				break;
			case INTREG:
			case REAL:
			case PARANTEZA_D:
			case VID:
			case VARIABILA:
			case STRING:
				{
				setState(87);
				atom();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(110);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(108);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(90);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(91);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INMULTIRE) | (1L << IMPARTIRE) | (1L << PROCENT))) != 0)) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(92);
						expr(8);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(93);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(94);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(95);
						expr(7);
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(96);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(97);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << MARE) | (1L << MIC) | (1L << MARE_EGAL) | (1L << MIC_EGAL))) != 0)) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(98);
						expr(6);
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(99);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(100);
						((ExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==EGAL || _la==DIFERIT) ) {
							((ExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(101);
						expr(5);
						}
						break;
					case 5:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(102);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(103);
						match(SI);
						setState(104);
						expr(4);
						}
						break;
					case 6:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(105);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(106);
						match(SAU);
						setState(107);
						expr(3);
						}
						break;
					}
					} 
				}
				setState(112);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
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

	public static class AtomContext extends ParserRuleContext {
		public TerminalNode PARANTEZA_D() { return getToken(gramaticaParser.PARANTEZA_D, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PARANTEZA_I() { return getToken(gramaticaParser.PARANTEZA_I, 0); }
		public TerminalNode INTREG() { return getToken(gramaticaParser.INTREG, 0); }
		public TerminalNode REAL() { return getToken(gramaticaParser.REAL, 0); }
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode STRING() { return getToken(gramaticaParser.STRING, 0); }
		public TerminalNode VID() { return getToken(gramaticaParser.VID, 0); }
		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitAtom(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_atom);
		int _la;
		try {
			setState(121);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PARANTEZA_D:
				enterOuterAlt(_localctx, 1);
				{
				setState(113);
				match(PARANTEZA_D);
				setState(114);
				expr(0);
				setState(115);
				match(PARANTEZA_I);
				}
				break;
			case INTREG:
			case REAL:
				enterOuterAlt(_localctx, 2);
				{
				setState(117);
				_la = _input.LA(1);
				if ( !(_la==INTREG || _la==REAL) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case VARIABILA:
				enterOuterAlt(_localctx, 3);
				{
				setState(118);
				match(VARIABILA);
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(119);
				match(STRING);
				}
				break;
			case VID:
				enterOuterAlt(_localctx, 5);
				{
				setState(120);
				match(VID);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 9:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 7);
		case 1:
			return precpred(_ctx, 6);
		case 2:
			return precpred(_ctx, 5);
		case 3:
			return precpred(_ctx, 4);
		case 4:
			return precpred(_ctx, 3);
		case 5:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3\67~\4\2\t\2\4\3\t"+
		"\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t\13\4"+
		"\f\t\f\3\2\3\2\3\2\3\3\7\3\35\n\3\f\3\16\3 \13\3\3\4\3\4\3\4\3\4\5\4&"+
		"\n\4\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\5\5\63\n\5\3\6\3\6\3"+
		"\6\3\6\3\6\7\6:\n\6\f\6\16\6=\13\6\3\6\3\6\5\6A\n\6\3\7\3\7\3\7\3\b\3"+
		"\b\3\b\3\b\3\b\5\bK\n\b\3\t\3\t\3\t\3\t\3\n\3\n\3\n\3\n\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\5\13[\n\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\7\13o\n\13\f\13\16\13r\13"+
		"\13\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\5\f|\n\f\3\f\2\3\24\r\2\4\6\b\n\f"+
		"\16\20\22\24\26\2\7\4\2\20\21\30\30\3\2\16\17\3\2\n\r\3\2\b\t\3\2\3\4"+
		"\2\u0087\2\30\3\2\2\2\4\36\3\2\2\2\6%\3\2\2\2\b\62\3\2\2\2\n\64\3\2\2"+
		"\2\fB\3\2\2\2\16J\3\2\2\2\20L\3\2\2\2\22P\3\2\2\2\24Z\3\2\2\2\26{\3\2"+
		"\2\2\30\31\5\4\3\2\31\32\7\2\2\3\32\3\3\2\2\2\33\35\5\6\4\2\34\33\3\2"+
		"\2\2\35 \3\2\2\2\36\34\3\2\2\2\36\37\3\2\2\2\37\5\3\2\2\2 \36\3\2\2\2"+
		"!&\5\b\5\2\"&\5\n\6\2#&\5\20\t\2$&\5\22\n\2%!\3\2\2\2%\"\3\2\2\2%#\3\2"+
		"\2\2%$\3\2\2\2&\7\3\2\2\2\'(\7\64\2\2()\7$\2\2)*\5\24\13\2*+\7&\2\2+\63"+
		"\3\2\2\2,-\7\64\2\2-.\7\23\2\2.\63\7&\2\2/\60\7\64\2\2\60\61\7\25\2\2"+
		"\61\63\7&\2\2\62\'\3\2\2\2\62,\3\2\2\2\62/\3\2\2\2\63\t\3\2\2\2\64\65"+
		"\7\'\2\2\65;\5\f\7\2\66\67\7(\2\2\678\7\'\2\28:\5\f\7\29\66\3\2\2\2:="+
		"\3\2\2\2;9\3\2\2\2;<\3\2\2\2<@\3\2\2\2=;\3\2\2\2>?\7(\2\2?A\5\16\b\2@"+
		">\3\2\2\2@A\3\2\2\2A\13\3\2\2\2BC\5\24\13\2CD\5\16\b\2D\r\3\2\2\2EF\7"+
		" \2\2FG\5\4\3\2GH\7!\2\2HK\3\2\2\2IK\5\6\4\2JE\3\2\2\2JI\3\2\2\2K\17\3"+
		"\2\2\2LM\7*\2\2MN\5\24\13\2NO\5\16\b\2O\21\3\2\2\2PQ\7\33\2\2QR\5\24\13"+
		"\2RS\7&\2\2S\23\3\2\2\2TU\b\13\1\2UV\7\17\2\2V[\5\24\13\13WX\7\7\2\2X"+
		"[\5\24\13\nY[\5\26\f\2ZT\3\2\2\2ZW\3\2\2\2ZY\3\2\2\2[p\3\2\2\2\\]\f\t"+
		"\2\2]^\t\2\2\2^o\5\24\13\n_`\f\b\2\2`a\t\3\2\2ao\5\24\13\tbc\f\7\2\2c"+
		"d\t\4\2\2do\5\24\13\bef\f\6\2\2fg\t\5\2\2go\5\24\13\7hi\f\5\2\2ij\7\6"+
		"\2\2jo\5\24\13\6kl\f\4\2\2lm\7\5\2\2mo\5\24\13\5n\\\3\2\2\2n_\3\2\2\2"+
		"nb\3\2\2\2ne\3\2\2\2nh\3\2\2\2nk\3\2\2\2or\3\2\2\2pn\3\2\2\2pq\3\2\2\2"+
		"q\25\3\2\2\2rp\3\2\2\2st\7\36\2\2tu\5\24\13\2uv\7\37\2\2v|\3\2\2\2w|\t"+
		"\6\2\2x|\7\64\2\2y|\7\65\2\2z|\7\63\2\2{s\3\2\2\2{w\3\2\2\2{x\3\2\2\2"+
		"{y\3\2\2\2{z\3\2\2\2|\27\3\2\2\2\f\36%\62;@JZnp{";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}