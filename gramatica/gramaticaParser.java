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
		INTREG=1, REAL=2, RETURN=3, SAU=4, SI=5, NU=6, EGAL=7, DIFERIT=8, MARE=9, 
		MIC=10, MARE_EGAL=11, MIC_EGAL=12, PLUS=13, MINUS=14, INMULTIRE=15, IMPARTIRE=16, 
		PLUS_ATR=17, INCREMENTARE=18, MINUS_ATR=19, DECREMENTARE=20, INMULTIRE_ATR=21, 
		IMPARITRE_ATR=22, PROCENT=23, PUTERE=24, CITIRE=25, SCRIERE=26, AMPERSAND=27, 
		DIEZ=28, PARANTEZA_D=29, PARANTEZA_I=30, ACOLADA_D=31, ACOLADA_I=32, DOUA_PUNCTE=33, 
		PUNCT=34, ATRIBUIRE=35, VIRGULA=36, PUNCT_VIRGULA=37, DACA=38, ALTFEL=39, 
		PENTRU=40, CAT_TIMP=41, EXECUTA=42, PANA_CAND=43, SELECTARE=44, CAZ=45, 
		INTRERUPE=46, FUNCTIE=47, COMENTARIU=48, SPATIU=49, TIP_DATA=50, VARIABILA=51, 
		STRING=52, SPACE=53, OTHER=54;
	public static final int
		RULE_declarareVariabila = 0, RULE_declarareFunctie = 1, RULE_apelareFunctie = 2, 
		RULE_parsare = 3, RULE_bloc = 4, RULE_return_line = 5, RULE_linie = 6, 
		RULE_atribuire = 7, RULE_daca_parametrii = 8, RULE_bloc_conditie = 9, 
		RULE_bloc_declaratii = 10, RULE_cat_timp_parametrii = 11, RULE_scrie = 12, 
		RULE_expr = 13, RULE_atom = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"declarareVariabila", "declarareFunctie", "apelareFunctie", "parsare", 
			"bloc", "return_line", "linie", "atribuire", "daca_parametrii", "bloc_conditie", 
			"bloc_declaratii", "cat_timp_parametrii", "scrie", "expr", "atom"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'returneaza'", "'||'", "'&&'", "'NU'", "'=='", "'!='", 
			"'>'", "'<'", "'>='", "'<='", "'+'", "'-'", "'*'", "'/'", "'+='", "'++'", 
			"'-='", "'--'", "'*='", "'/='", "'%'", "'^'", "'CITESTE'", "'SCRIE'", 
			"'&'", "'#'", "'('", "')'", "'{'", "'}'", "':'", "'.'", "'='", "','", 
			"';'", "'DACA'", "'ALTFEL'", "'PENTRU'", "'CAT_TIMP'", "'EXECUTA'", "'PANA_CAND'", 
			"'SELECTARE'", "'CAZ'", "'INTRERUPE'", "'FUNCTIE'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "INTREG", "REAL", "RETURN", "SAU", "SI", "NU", "EGAL", "DIFERIT", 
			"MARE", "MIC", "MARE_EGAL", "MIC_EGAL", "PLUS", "MINUS", "INMULTIRE", 
			"IMPARTIRE", "PLUS_ATR", "INCREMENTARE", "MINUS_ATR", "DECREMENTARE", 
			"INMULTIRE_ATR", "IMPARITRE_ATR", "PROCENT", "PUTERE", "CITIRE", "SCRIERE", 
			"AMPERSAND", "DIEZ", "PARANTEZA_D", "PARANTEZA_I", "ACOLADA_D", "ACOLADA_I", 
			"DOUA_PUNCTE", "PUNCT", "ATRIBUIRE", "VIRGULA", "PUNCT_VIRGULA", "DACA", 
			"ALTFEL", "PENTRU", "CAT_TIMP", "EXECUTA", "PANA_CAND", "SELECTARE", 
			"CAZ", "INTRERUPE", "FUNCTIE", "COMENTARIU", "SPATIU", "TIP_DATA", "VARIABILA", 
			"STRING", "SPACE", "OTHER"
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

	public static class DeclarareVariabilaContext extends ParserRuleContext {
		public TerminalNode TIP_DATA() { return getToken(gramaticaParser.TIP_DATA, 0); }
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode ATRIBUIRE() { return getToken(gramaticaParser.ATRIBUIRE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public DeclarareVariabilaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarareVariabila; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterDeclarareVariabila(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitDeclarareVariabila(this);
		}
	}

	public final DeclarareVariabilaContext declarareVariabila() throws RecognitionException {
		DeclarareVariabilaContext _localctx = new DeclarareVariabilaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_declarareVariabila);
		try {
			setState(39);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(30);
				match(TIP_DATA);
				setState(31);
				match(VARIABILA);
				setState(32);
				match(ATRIBUIRE);
				setState(33);
				expr(0);
				setState(34);
				match(PUNCT_VIRGULA);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(36);
				match(TIP_DATA);
				setState(37);
				match(VARIABILA);
				setState(38);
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

	public static class DeclarareFunctieContext extends ParserRuleContext {
		public TerminalNode FUNCTIE() { return getToken(gramaticaParser.FUNCTIE, 0); }
		public List<TerminalNode> VARIABILA() { return getTokens(gramaticaParser.VARIABILA); }
		public TerminalNode VARIABILA(int i) {
			return getToken(gramaticaParser.VARIABILA, i);
		}
		public TerminalNode PARANTEZA_D() { return getToken(gramaticaParser.PARANTEZA_D, 0); }
		public TerminalNode PARANTEZA_I() { return getToken(gramaticaParser.PARANTEZA_I, 0); }
		public TerminalNode DOUA_PUNCTE() { return getToken(gramaticaParser.DOUA_PUNCTE, 0); }
		public List<TerminalNode> TIP_DATA() { return getTokens(gramaticaParser.TIP_DATA); }
		public TerminalNode TIP_DATA(int i) {
			return getToken(gramaticaParser.TIP_DATA, i);
		}
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode DIEZ() { return getToken(gramaticaParser.DIEZ, 0); }
		public TerminalNode AMPERSAND() { return getToken(gramaticaParser.AMPERSAND, 0); }
		public DeclarareFunctieContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarareFunctie; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterDeclarareFunctie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitDeclarareFunctie(this);
		}
	}

	public final DeclarareFunctieContext declarareFunctie() throws RecognitionException {
		DeclarareFunctieContext _localctx = new DeclarareFunctieContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_declarareFunctie);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			match(FUNCTIE);
			setState(42);
			match(VARIABILA);
			setState(43);
			match(PARANTEZA_D);
			setState(47);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TIP_DATA) {
				{
				setState(44);
				match(TIP_DATA);
				setState(45);
				_la = _input.LA(1);
				if ( !(_la==AMPERSAND || _la==DIEZ) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(46);
				match(VARIABILA);
				}
			}

			setState(49);
			match(PARANTEZA_I);
			setState(50);
			match(DOUA_PUNCTE);
			setState(51);
			match(TIP_DATA);
			setState(52);
			bloc();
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

	public static class ApelareFunctieContext extends ParserRuleContext {
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode PARANTEZA_D() { return getToken(gramaticaParser.PARANTEZA_D, 0); }
		public TerminalNode PARANTEZA_I() { return getToken(gramaticaParser.PARANTEZA_I, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ApelareFunctieContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_apelareFunctie; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterApelareFunctie(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitApelareFunctie(this);
		}
	}

	public final ApelareFunctieContext apelareFunctie() throws RecognitionException {
		ApelareFunctieContext _localctx = new ApelareFunctieContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_apelareFunctie);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(54);
			match(VARIABILA);
			setState(55);
			match(PARANTEZA_D);
			setState(57);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INTREG) | (1L << REAL) | (1L << NU) | (1L << MINUS) | (1L << PARANTEZA_D) | (1L << VARIABILA) | (1L << STRING))) != 0)) {
				{
				setState(56);
				expr(0);
				}
			}

			setState(59);
			match(PARANTEZA_I);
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

	public static class ParsareContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(gramaticaParser.EOF, 0); }
		public List<LinieContext> linie() {
			return getRuleContexts(LinieContext.class);
		}
		public LinieContext linie(int i) {
			return getRuleContext(LinieContext.class,i);
		}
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
		enterRule(_localctx, 6, RULE_parsare);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << SCRIERE) | (1L << ACOLADA_D) | (1L << DACA) | (1L << CAT_TIMP) | (1L << FUNCTIE) | (1L << TIP_DATA) | (1L << VARIABILA))) != 0)) {
				{
				{
				setState(61);
				linie();
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(67);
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
		public TerminalNode ACOLADA_D() { return getToken(gramaticaParser.ACOLADA_D, 0); }
		public TerminalNode ACOLADA_I() { return getToken(gramaticaParser.ACOLADA_I, 0); }
		public List<Return_lineContext> return_line() {
			return getRuleContexts(Return_lineContext.class);
		}
		public Return_lineContext return_line(int i) {
			return getRuleContext(Return_lineContext.class,i);
		}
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
		enterRule(_localctx, 8, RULE_bloc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(ACOLADA_D);
			setState(74);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << RETURN) | (1L << SCRIERE) | (1L << ACOLADA_D) | (1L << DACA) | (1L << CAT_TIMP) | (1L << FUNCTIE) | (1L << TIP_DATA) | (1L << VARIABILA))) != 0)) {
				{
				setState(72);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case RETURN:
					{
					setState(70);
					return_line();
					}
					break;
				case SCRIERE:
				case ACOLADA_D:
				case DACA:
				case CAT_TIMP:
				case FUNCTIE:
				case TIP_DATA:
				case VARIABILA:
					{
					setState(71);
					linie();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(76);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(77);
			match(ACOLADA_I);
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

	public static class Return_lineContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(gramaticaParser.RETURN, 0); }
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Return_lineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return_line; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterReturn_line(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitReturn_line(this);
		}
	}

	public final Return_lineContext return_line() throws RecognitionException {
		Return_lineContext _localctx = new Return_lineContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_return_line);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			match(RETURN);
			setState(81);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INTREG) | (1L << REAL) | (1L << NU) | (1L << MINUS) | (1L << PARANTEZA_D) | (1L << VARIABILA) | (1L << STRING))) != 0)) {
				{
				setState(80);
				expr(0);
				}
			}

			setState(83);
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

	public static class LinieContext extends ParserRuleContext {
		public DeclarareVariabilaContext declarareVariabila() {
			return getRuleContext(DeclarareVariabilaContext.class,0);
		}
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public DeclarareFunctieContext declarareFunctie() {
			return getRuleContext(DeclarareFunctieContext.class,0);
		}
		public ApelareFunctieContext apelareFunctie() {
			return getRuleContext(ApelareFunctieContext.class,0);
		}
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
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
		enterRule(_localctx, 12, RULE_linie);
		try {
			setState(95);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(85);
				declarareVariabila();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(86);
				bloc();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(87);
				declarareFunctie();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(88);
				apelareFunctie();
				setState(89);
				match(PUNCT_VIRGULA);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(91);
				atribuire();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(92);
				daca_parametrii();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(93);
				cat_timp_parametrii();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(94);
				scrie();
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
		enterRule(_localctx, 14, RULE_atribuire);
		try {
			setState(108);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(97);
				match(VARIABILA);
				setState(98);
				match(ATRIBUIRE);
				setState(99);
				expr(0);
				setState(100);
				match(PUNCT_VIRGULA);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(102);
				match(VARIABILA);
				setState(103);
				match(INCREMENTARE);
				setState(104);
				match(PUNCT_VIRGULA);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(105);
				match(VARIABILA);
				setState(106);
				match(DECREMENTARE);
				setState(107);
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
		enterRule(_localctx, 16, RULE_daca_parametrii);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(110);
			match(DACA);
			setState(111);
			bloc_conditie();
			setState(117);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(112);
					match(ALTFEL);
					setState(113);
					match(DACA);
					setState(114);
					bloc_conditie();
					}
					} 
				}
				setState(119);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			}
			setState(122);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(120);
				match(ALTFEL);
				setState(121);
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
		enterRule(_localctx, 18, RULE_bloc_conditie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			expr(0);
			setState(125);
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
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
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
		enterRule(_localctx, 20, RULE_bloc_declaratii);
		try {
			setState(129);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(127);
				bloc();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(128);
				linie();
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
		enterRule(_localctx, 22, RULE_cat_timp_parametrii);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
			match(CAT_TIMP);
			setState(132);
			expr(0);
			setState(133);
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
		enterRule(_localctx, 24, RULE_scrie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(SCRIERE);
			setState(136);
			expr(0);
			setState(137);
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
		int _startState = 26;
		enterRecursionRule(_localctx, 26, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MINUS:
				{
				setState(140);
				match(MINUS);
				setState(141);
				expr(9);
				}
				break;
			case NU:
				{
				setState(142);
				match(NU);
				setState(143);
				expr(8);
				}
				break;
			case INTREG:
			case REAL:
			case PARANTEZA_D:
			case VARIABILA:
			case STRING:
				{
				setState(144);
				atom();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(167);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(165);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(147);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(148);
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
						setState(149);
						expr(8);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(150);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(151);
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
						setState(152);
						expr(7);
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(153);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(154);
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
						setState(155);
						expr(6);
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(156);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(157);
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
						setState(158);
						expr(5);
						}
						break;
					case 5:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(159);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(160);
						match(SI);
						setState(161);
						expr(4);
						}
						break;
					case 6:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(162);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(163);
						match(SAU);
						setState(164);
						expr(3);
						}
						break;
					}
					} 
				}
				setState(169);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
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
		public ApelareFunctieContext apelareFunctie() {
			return getRuleContext(ApelareFunctieContext.class,0);
		}
		public TerminalNode STRING() { return getToken(gramaticaParser.STRING, 0); }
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
		enterRule(_localctx, 28, RULE_atom);
		int _la;
		try {
			setState(178);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(170);
				match(PARANTEZA_D);
				setState(171);
				expr(0);
				setState(172);
				match(PARANTEZA_I);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(174);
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
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(175);
				match(VARIABILA);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(176);
				apelareFunctie();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(177);
				match(STRING);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 13:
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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\38\u00b7\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\3\2\3\2\3\2\3\2\3\2"+
		"\3\2\3\2\3\2\3\2\5\2*\n\2\3\3\3\3\3\3\3\3\3\3\3\3\5\3\62\n\3\3\3\3\3\3"+
		"\3\3\3\3\3\3\4\3\4\3\4\5\4<\n\4\3\4\3\4\3\5\7\5A\n\5\f\5\16\5D\13\5\3"+
		"\5\3\5\3\6\3\6\3\6\7\6K\n\6\f\6\16\6N\13\6\3\6\3\6\3\7\3\7\5\7T\n\7\3"+
		"\7\3\7\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\b\5\bb\n\b\3\t\3\t\3\t\3"+
		"\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\5\to\n\t\3\n\3\n\3\n\3\n\3\n\7\nv\n\n\f"+
		"\n\16\ny\13\n\3\n\3\n\5\n}\n\n\3\13\3\13\3\13\3\f\3\f\5\f\u0084\n\f\3"+
		"\r\3\r\3\r\3\r\3\16\3\16\3\16\3\16\3\17\3\17\3\17\3\17\3\17\3\17\5\17"+
		"\u0094\n\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17"+
		"\3\17\3\17\3\17\3\17\3\17\3\17\7\17\u00a8\n\17\f\17\16\17\u00ab\13\17"+
		"\3\20\3\20\3\20\3\20\3\20\3\20\3\20\3\20\5\20\u00b5\n\20\3\20\2\3\34\21"+
		"\2\4\6\b\n\f\16\20\22\24\26\30\32\34\36\2\b\3\2\35\36\4\2\21\22\31\31"+
		"\3\2\17\20\3\2\13\16\3\2\t\n\3\2\3\4\2\u00c6\2)\3\2\2\2\4+\3\2\2\2\68"+
		"\3\2\2\2\bB\3\2\2\2\nG\3\2\2\2\fQ\3\2\2\2\16a\3\2\2\2\20n\3\2\2\2\22p"+
		"\3\2\2\2\24~\3\2\2\2\26\u0083\3\2\2\2\30\u0085\3\2\2\2\32\u0089\3\2\2"+
		"\2\34\u0093\3\2\2\2\36\u00b4\3\2\2\2 !\7\64\2\2!\"\7\65\2\2\"#\7%\2\2"+
		"#$\5\34\17\2$%\7\'\2\2%*\3\2\2\2&\'\7\64\2\2\'(\7\65\2\2(*\7\'\2\2) \3"+
		"\2\2\2)&\3\2\2\2*\3\3\2\2\2+,\7\61\2\2,-\7\65\2\2-\61\7\37\2\2./\7\64"+
		"\2\2/\60\t\2\2\2\60\62\7\65\2\2\61.\3\2\2\2\61\62\3\2\2\2\62\63\3\2\2"+
		"\2\63\64\7 \2\2\64\65\7#\2\2\65\66\7\64\2\2\66\67\5\n\6\2\67\5\3\2\2\2"+
		"89\7\65\2\29;\7\37\2\2:<\5\34\17\2;:\3\2\2\2;<\3\2\2\2<=\3\2\2\2=>\7 "+
		"\2\2>\7\3\2\2\2?A\5\16\b\2@?\3\2\2\2AD\3\2\2\2B@\3\2\2\2BC\3\2\2\2CE\3"+
		"\2\2\2DB\3\2\2\2EF\7\2\2\3F\t\3\2\2\2GL\7!\2\2HK\5\f\7\2IK\5\16\b\2JH"+
		"\3\2\2\2JI\3\2\2\2KN\3\2\2\2LJ\3\2\2\2LM\3\2\2\2MO\3\2\2\2NL\3\2\2\2O"+
		"P\7\"\2\2P\13\3\2\2\2QS\7\5\2\2RT\5\34\17\2SR\3\2\2\2ST\3\2\2\2TU\3\2"+
		"\2\2UV\7\'\2\2V\r\3\2\2\2Wb\5\2\2\2Xb\5\n\6\2Yb\5\4\3\2Z[\5\6\4\2[\\\7"+
		"\'\2\2\\b\3\2\2\2]b\5\20\t\2^b\5\22\n\2_b\5\30\r\2`b\5\32\16\2aW\3\2\2"+
		"\2aX\3\2\2\2aY\3\2\2\2aZ\3\2\2\2a]\3\2\2\2a^\3\2\2\2a_\3\2\2\2a`\3\2\2"+
		"\2b\17\3\2\2\2cd\7\65\2\2de\7%\2\2ef\5\34\17\2fg\7\'\2\2go\3\2\2\2hi\7"+
		"\65\2\2ij\7\24\2\2jo\7\'\2\2kl\7\65\2\2lm\7\26\2\2mo\7\'\2\2nc\3\2\2\2"+
		"nh\3\2\2\2nk\3\2\2\2o\21\3\2\2\2pq\7(\2\2qw\5\24\13\2rs\7)\2\2st\7(\2"+
		"\2tv\5\24\13\2ur\3\2\2\2vy\3\2\2\2wu\3\2\2\2wx\3\2\2\2x|\3\2\2\2yw\3\2"+
		"\2\2z{\7)\2\2{}\5\26\f\2|z\3\2\2\2|}\3\2\2\2}\23\3\2\2\2~\177\5\34\17"+
		"\2\177\u0080\5\26\f\2\u0080\25\3\2\2\2\u0081\u0084\5\n\6\2\u0082\u0084"+
		"\5\16\b\2\u0083\u0081\3\2\2\2\u0083\u0082\3\2\2\2\u0084\27\3\2\2\2\u0085"+
		"\u0086\7+\2\2\u0086\u0087\5\34\17\2\u0087\u0088\5\26\f\2\u0088\31\3\2"+
		"\2\2\u0089\u008a\7\34\2\2\u008a\u008b\5\34\17\2\u008b\u008c\7\'\2\2\u008c"+
		"\33\3\2\2\2\u008d\u008e\b\17\1\2\u008e\u008f\7\20\2\2\u008f\u0094\5\34"+
		"\17\13\u0090\u0091\7\b\2\2\u0091\u0094\5\34\17\n\u0092\u0094\5\36\20\2"+
		"\u0093\u008d\3\2\2\2\u0093\u0090\3\2\2\2\u0093\u0092\3\2\2\2\u0094\u00a9"+
		"\3\2\2\2\u0095\u0096\f\t\2\2\u0096\u0097\t\3\2\2\u0097\u00a8\5\34\17\n"+
		"\u0098\u0099\f\b\2\2\u0099\u009a\t\4\2\2\u009a\u00a8\5\34\17\t\u009b\u009c"+
		"\f\7\2\2\u009c\u009d\t\5\2\2\u009d\u00a8\5\34\17\b\u009e\u009f\f\6\2\2"+
		"\u009f\u00a0\t\6\2\2\u00a0\u00a8\5\34\17\7\u00a1\u00a2\f\5\2\2\u00a2\u00a3"+
		"\7\7\2\2\u00a3\u00a8\5\34\17\6\u00a4\u00a5\f\4\2\2\u00a5\u00a6\7\6\2\2"+
		"\u00a6\u00a8\5\34\17\5\u00a7\u0095\3\2\2\2\u00a7\u0098\3\2\2\2\u00a7\u009b"+
		"\3\2\2\2\u00a7\u009e\3\2\2\2\u00a7\u00a1\3\2\2\2\u00a7\u00a4\3\2\2\2\u00a8"+
		"\u00ab\3\2\2\2\u00a9\u00a7\3\2\2\2\u00a9\u00aa\3\2\2\2\u00aa\35\3\2\2"+
		"\2\u00ab\u00a9\3\2\2\2\u00ac\u00ad\7\37\2\2\u00ad\u00ae\5\34\17\2\u00ae"+
		"\u00af\7 \2\2\u00af\u00b5\3\2\2\2\u00b0\u00b5\t\7\2\2\u00b1\u00b5\7\65"+
		"\2\2\u00b2\u00b5\5\6\4\2\u00b3\u00b5\7\66\2\2\u00b4\u00ac\3\2\2\2\u00b4"+
		"\u00b0\3\2\2\2\u00b4\u00b1\3\2\2\2\u00b4\u00b2\3\2\2\2\u00b4\u00b3\3\2"+
		"\2\2\u00b5\37\3\2\2\2\22)\61;BJLSanw|\u0083\u0093\u00a7\u00a9\u00b4";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}