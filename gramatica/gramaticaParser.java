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
		ADEVARAT=1, FALS=2, INTREG=3, REAL=4, RETURN=5, SAU=6, SI=7, NU=8, EGAL=9, 
		DIFERIT=10, MARE=11, MIC=12, MARE_EGAL=13, MIC_EGAL=14, PLUS=15, MINUS=16, 
		INMULTIRE=17, IMPARTIRE=18, PLUS_ATR=19, INCREMENTARE=20, MINUS_ATR=21, 
		DECREMENTARE=22, INMULTIRE_ATR=23, IMPARTIRE_ATR=24, PROCENT=25, PUTERE=26, 
		CITIRE=27, SCRIERE=28, AMPERSAND=29, DIEZ=30, PARANTEZA_D=31, PARANTEZA_I=32, 
		ACOLADA_D=33, ACOLADA_I=34, DOUA_PUNCTE=35, PUNCT=36, ATRIBUIRE=37, VIRGULA=38, 
		PUNCT_VIRGULA=39, DACA=40, ALTFEL=41, PENTRU=42, CAT_TIMP=43, EXECUTA=44, 
		PANA_CAND=45, SELECTARE=46, CAZ=47, IMPLICIT=48, INTRERUPE=49, FUNCTIE=50, 
		COMENTARIU=51, SPATIU=52, TIP_DATA=53, VARIABILA=54, STRING=55, SPACE=56, 
		OTHER=57;
	public static final int
		RULE_folosireVariabila = 0, RULE_declarareVariabila = 1, RULE_declarareFunctie = 2, 
		RULE_apelareFunctie = 3, RULE_parsare = 4, RULE_bloc = 5, RULE_return_line = 6, 
		RULE_linie = 7, RULE_atribuire = 8, RULE_daca_parametrii = 9, RULE_bloc_conditie = 10, 
		RULE_bloc_declaratii = 11, RULE_cat_timp_parametrii = 12, RULE_pentru_parametri = 13, 
		RULE_pentru_initializari = 14, RULE_pentru_operatii = 15, RULE_incrementari_decrementari = 16, 
		RULE_selectare_parametri = 17, RULE_bloc_caz_selectare = 18, RULE_caz_implicit_selectare = 19, 
		RULE_executa_pana_cand_parametri = 20, RULE_scrie = 21, RULE_expr = 22, 
		RULE_atom = 23;
	private static String[] makeRuleNames() {
		return new String[] {
			"folosireVariabila", "declarareVariabila", "declarareFunctie", "apelareFunctie", 
			"parsare", "bloc", "return_line", "linie", "atribuire", "daca_parametrii", 
			"bloc_conditie", "bloc_declaratii", "cat_timp_parametrii", "pentru_parametri", 
			"pentru_initializari", "pentru_operatii", "incrementari_decrementari", 
			"selectare_parametri", "bloc_caz_selectare", "caz_implicit_selectare", 
			"executa_pana_cand_parametri", "scrie", "expr", "atom"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'adevarat'", "'fals'", null, null, "'returneaza'", "'||'", "'&&'", 
			"'NU'", "'=='", "'!='", "'>'", "'<'", "'>='", "'<='", "'+'", "'-'", "'*'", 
			"'/'", "'+='", "'++'", "'-='", "'--'", "'*='", "'/='", "'%'", "'^'", 
			"'CITESTE'", "'SCRIE'", "'&'", "'#'", "'('", "')'", "'{'", "'}'", "':'", 
			"'.'", "'='", "','", "';'", "'DACA'", "'ALTFEL'", "'PENTRU'", "'CAT_TIMP'", 
			"'EXECUTA'", "'PANA_CAND'", "'SELECTARE'", "'CAZ'", "'IMPLICIT'", "'INTRERUPE'", 
			"'FUNCTIE'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "ADEVARAT", "FALS", "INTREG", "REAL", "RETURN", "SAU", "SI", "NU", 
			"EGAL", "DIFERIT", "MARE", "MIC", "MARE_EGAL", "MIC_EGAL", "PLUS", "MINUS", 
			"INMULTIRE", "IMPARTIRE", "PLUS_ATR", "INCREMENTARE", "MINUS_ATR", "DECREMENTARE", 
			"INMULTIRE_ATR", "IMPARTIRE_ATR", "PROCENT", "PUTERE", "CITIRE", "SCRIERE", 
			"AMPERSAND", "DIEZ", "PARANTEZA_D", "PARANTEZA_I", "ACOLADA_D", "ACOLADA_I", 
			"DOUA_PUNCTE", "PUNCT", "ATRIBUIRE", "VIRGULA", "PUNCT_VIRGULA", "DACA", 
			"ALTFEL", "PENTRU", "CAT_TIMP", "EXECUTA", "PANA_CAND", "SELECTARE", 
			"CAZ", "IMPLICIT", "INTRERUPE", "FUNCTIE", "COMENTARIU", "SPATIU", "TIP_DATA", 
			"VARIABILA", "STRING", "SPACE", "OTHER"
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

	public static class FolosireVariabilaContext extends ParserRuleContext {
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public FolosireVariabilaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_folosireVariabila; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterFolosireVariabila(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitFolosireVariabila(this);
		}
	}

	public final FolosireVariabilaContext folosireVariabila() throws RecognitionException {
		FolosireVariabilaContext _localctx = new FolosireVariabilaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_folosireVariabila);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			match(VARIABILA);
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

	public static class DeclarareVariabilaContext extends ParserRuleContext {
		public TerminalNode TIP_DATA() { return getToken(gramaticaParser.TIP_DATA, 0); }
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode ATRIBUIRE() { return getToken(gramaticaParser.ATRIBUIRE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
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
		enterRule(_localctx, 2, RULE_declarareVariabila);
		try {
			setState(56);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(50);
				match(TIP_DATA);
				setState(51);
				match(VARIABILA);
				setState(52);
				match(ATRIBUIRE);
				setState(53);
				expr(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(54);
				match(TIP_DATA);
				setState(55);
				match(VARIABILA);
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
		enterRule(_localctx, 4, RULE_declarareFunctie);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(FUNCTIE);
			setState(59);
			match(VARIABILA);
			setState(60);
			match(PARANTEZA_D);
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TIP_DATA) {
				{
				setState(61);
				match(TIP_DATA);
				setState(62);
				_la = _input.LA(1);
				if ( !(_la==AMPERSAND || _la==DIEZ) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(63);
				match(VARIABILA);
				}
			}

			setState(66);
			match(PARANTEZA_I);
			setState(67);
			match(DOUA_PUNCTE);
			setState(68);
			match(TIP_DATA);
			setState(69);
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
		enterRule(_localctx, 6, RULE_apelareFunctie);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			match(VARIABILA);
			setState(72);
			match(PARANTEZA_D);
			setState(74);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << ADEVARAT) | (1L << FALS) | (1L << INTREG) | (1L << REAL) | (1L << NU) | (1L << MINUS) | (1L << PARANTEZA_D) | (1L << VARIABILA) | (1L << STRING))) != 0)) {
				{
				setState(73);
				expr(0);
				}
			}

			setState(76);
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
		enterRule(_localctx, 8, RULE_parsare);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INCREMENTARE) | (1L << DECREMENTARE) | (1L << SCRIERE) | (1L << ACOLADA_D) | (1L << DACA) | (1L << PENTRU) | (1L << CAT_TIMP) | (1L << EXECUTA) | (1L << SELECTARE) | (1L << INTRERUPE) | (1L << FUNCTIE) | (1L << TIP_DATA) | (1L << VARIABILA))) != 0)) {
				{
				{
				setState(78);
				linie();
				}
				}
				setState(83);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(84);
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
		enterRule(_localctx, 10, RULE_bloc);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(ACOLADA_D);
			setState(91);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << RETURN) | (1L << INCREMENTARE) | (1L << DECREMENTARE) | (1L << SCRIERE) | (1L << ACOLADA_D) | (1L << DACA) | (1L << PENTRU) | (1L << CAT_TIMP) | (1L << EXECUTA) | (1L << SELECTARE) | (1L << INTRERUPE) | (1L << FUNCTIE) | (1L << TIP_DATA) | (1L << VARIABILA))) != 0)) {
				{
				setState(89);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case RETURN:
					{
					setState(87);
					return_line();
					}
					break;
				case INCREMENTARE:
				case DECREMENTARE:
				case SCRIERE:
				case ACOLADA_D:
				case DACA:
				case PENTRU:
				case CAT_TIMP:
				case EXECUTA:
				case SELECTARE:
				case INTRERUPE:
				case FUNCTIE:
				case TIP_DATA:
				case VARIABILA:
					{
					setState(88);
					linie();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(93);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(94);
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
		enterRule(_localctx, 12, RULE_return_line);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96);
			match(RETURN);
			setState(98);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << ADEVARAT) | (1L << FALS) | (1L << INTREG) | (1L << REAL) | (1L << NU) | (1L << MINUS) | (1L << PARANTEZA_D) | (1L << VARIABILA) | (1L << STRING))) != 0)) {
				{
				setState(97);
				expr(0);
				}
			}

			setState(100);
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
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public DeclarareFunctieContext declarareFunctie() {
			return getRuleContext(DeclarareFunctieContext.class,0);
		}
		public AtribuireContext atribuire() {
			return getRuleContext(AtribuireContext.class,0);
		}
		public Incrementari_decrementariContext incrementari_decrementari() {
			return getRuleContext(Incrementari_decrementariContext.class,0);
		}
		public Daca_parametriiContext daca_parametrii() {
			return getRuleContext(Daca_parametriiContext.class,0);
		}
		public Executa_pana_cand_parametriContext executa_pana_cand_parametri() {
			return getRuleContext(Executa_pana_cand_parametriContext.class,0);
		}
		public Cat_timp_parametriiContext cat_timp_parametrii() {
			return getRuleContext(Cat_timp_parametriiContext.class,0);
		}
		public Pentru_parametriContext pentru_parametri() {
			return getRuleContext(Pentru_parametriContext.class,0);
		}
		public ApelareFunctieContext apelareFunctie() {
			return getRuleContext(ApelareFunctieContext.class,0);
		}
		public Selectare_parametriContext selectare_parametri() {
			return getRuleContext(Selectare_parametriContext.class,0);
		}
		public ScrieContext scrie() {
			return getRuleContext(ScrieContext.class,0);
		}
		public TerminalNode INTRERUPE() { return getToken(gramaticaParser.INTRERUPE, 0); }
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
		enterRule(_localctx, 14, RULE_linie);
		try {
			setState(124);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(102);
				declarareVariabila();
				setState(103);
				match(PUNCT_VIRGULA);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(105);
				bloc();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(106);
				declarareFunctie();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(107);
				atribuire();
				setState(108);
				match(PUNCT_VIRGULA);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(110);
				incrementari_decrementari();
				setState(111);
				match(PUNCT_VIRGULA);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(113);
				daca_parametrii();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(114);
				executa_pana_cand_parametri();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(115);
				cat_timp_parametrii();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(116);
				pentru_parametri();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(117);
				apelareFunctie();
				setState(118);
				match(PUNCT_VIRGULA);
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(120);
				selectare_parametri();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(121);
				scrie();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(122);
				match(INTRERUPE);
				setState(123);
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

	public static class AtribuireContext extends ParserRuleContext {
		public FolosireVariabilaContext folosireVariabila() {
			return getRuleContext(FolosireVariabilaContext.class,0);
		}
		public TerminalNode ATRIBUIRE() { return getToken(gramaticaParser.ATRIBUIRE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PLUS_ATR() { return getToken(gramaticaParser.PLUS_ATR, 0); }
		public TerminalNode MINUS_ATR() { return getToken(gramaticaParser.MINUS_ATR, 0); }
		public TerminalNode IMPARTIRE_ATR() { return getToken(gramaticaParser.IMPARTIRE_ATR, 0); }
		public TerminalNode INMULTIRE_ATR() { return getToken(gramaticaParser.INMULTIRE_ATR, 0); }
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
		enterRule(_localctx, 16, RULE_atribuire);
		try {
			setState(146);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(126);
				folosireVariabila();
				setState(127);
				match(ATRIBUIRE);
				setState(128);
				expr(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(130);
				folosireVariabila();
				setState(131);
				match(PLUS_ATR);
				setState(132);
				expr(0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(134);
				folosireVariabila();
				setState(135);
				match(MINUS_ATR);
				setState(136);
				expr(0);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(138);
				folosireVariabila();
				setState(139);
				match(IMPARTIRE_ATR);
				setState(140);
				expr(0);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(142);
				folosireVariabila();
				setState(143);
				match(INMULTIRE_ATR);
				setState(144);
				expr(0);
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
		enterRule(_localctx, 18, RULE_daca_parametrii);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(148);
			match(DACA);
			setState(149);
			bloc_conditie();
			setState(155);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(150);
					match(ALTFEL);
					setState(151);
					match(DACA);
					setState(152);
					bloc_conditie();
					}
					} 
				}
				setState(157);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			}
			setState(160);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(158);
				match(ALTFEL);
				setState(159);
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
		enterRule(_localctx, 20, RULE_bloc_conditie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			expr(0);
			setState(163);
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
		enterRule(_localctx, 22, RULE_bloc_declaratii);
		try {
			setState(167);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(165);
				bloc();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(166);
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
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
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
		enterRule(_localctx, 24, RULE_cat_timp_parametrii);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			match(CAT_TIMP);
			setState(170);
			expr(0);
			setState(171);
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

	public static class Pentru_parametriContext extends ParserRuleContext {
		public TerminalNode PENTRU() { return getToken(gramaticaParser.PENTRU, 0); }
		public TerminalNode PARANTEZA_D() { return getToken(gramaticaParser.PARANTEZA_D, 0); }
		public List<TerminalNode> PUNCT_VIRGULA() { return getTokens(gramaticaParser.PUNCT_VIRGULA); }
		public TerminalNode PUNCT_VIRGULA(int i) {
			return getToken(gramaticaParser.PUNCT_VIRGULA, i);
		}
		public TerminalNode PARANTEZA_I() { return getToken(gramaticaParser.PARANTEZA_I, 0); }
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public List<Pentru_initializariContext> pentru_initializari() {
			return getRuleContexts(Pentru_initializariContext.class);
		}
		public Pentru_initializariContext pentru_initializari(int i) {
			return getRuleContext(Pentru_initializariContext.class,i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<Pentru_operatiiContext> pentru_operatii() {
			return getRuleContexts(Pentru_operatiiContext.class);
		}
		public Pentru_operatiiContext pentru_operatii(int i) {
			return getRuleContext(Pentru_operatiiContext.class,i);
		}
		public Pentru_parametriContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pentru_parametri; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterPentru_parametri(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitPentru_parametri(this);
		}
	}

	public final Pentru_parametriContext pentru_parametri() throws RecognitionException {
		Pentru_parametriContext _localctx = new Pentru_parametriContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_pentru_parametri);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(173);
			match(PENTRU);
			setState(174);
			match(PARANTEZA_D);
			setState(178);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TIP_DATA || _la==VARIABILA) {
				{
				{
				setState(175);
				pentru_initializari();
				}
				}
				setState(180);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(181);
			match(PUNCT_VIRGULA);
			setState(185);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << ADEVARAT) | (1L << FALS) | (1L << INTREG) | (1L << REAL) | (1L << NU) | (1L << MINUS) | (1L << PARANTEZA_D) | (1L << VARIABILA) | (1L << STRING))) != 0)) {
				{
				{
				setState(182);
				expr(0);
				}
				}
				setState(187);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(188);
			match(PUNCT_VIRGULA);
			setState(192);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INCREMENTARE) | (1L << DECREMENTARE) | (1L << VARIABILA))) != 0)) {
				{
				{
				setState(189);
				pentru_operatii();
				}
				}
				setState(194);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(195);
			match(PARANTEZA_I);
			setState(196);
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

	public static class Pentru_initializariContext extends ParserRuleContext {
		public AtribuireContext atribuire() {
			return getRuleContext(AtribuireContext.class,0);
		}
		public DeclarareVariabilaContext declarareVariabila() {
			return getRuleContext(DeclarareVariabilaContext.class,0);
		}
		public TerminalNode VIRGULA() { return getToken(gramaticaParser.VIRGULA, 0); }
		public Pentru_initializariContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pentru_initializari; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterPentru_initializari(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitPentru_initializari(this);
		}
	}

	public final Pentru_initializariContext pentru_initializari() throws RecognitionException {
		Pentru_initializariContext _localctx = new Pentru_initializariContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_pentru_initializari);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(200);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VARIABILA:
				{
				setState(198);
				atribuire();
				}
				break;
			case TIP_DATA:
				{
				setState(199);
				declarareVariabila();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(203);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VIRGULA) {
				{
				setState(202);
				match(VIRGULA);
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

	public static class Pentru_operatiiContext extends ParserRuleContext {
		public Incrementari_decrementariContext incrementari_decrementari() {
			return getRuleContext(Incrementari_decrementariContext.class,0);
		}
		public AtribuireContext atribuire() {
			return getRuleContext(AtribuireContext.class,0);
		}
		public TerminalNode VIRGULA() { return getToken(gramaticaParser.VIRGULA, 0); }
		public Pentru_operatiiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pentru_operatii; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterPentru_operatii(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitPentru_operatii(this);
		}
	}

	public final Pentru_operatiiContext pentru_operatii() throws RecognitionException {
		Pentru_operatiiContext _localctx = new Pentru_operatiiContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_pentru_operatii);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(207);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				setState(205);
				incrementari_decrementari();
				}
				break;
			case 2:
				{
				setState(206);
				atribuire();
				}
				break;
			}
			setState(210);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==VIRGULA) {
				{
				setState(209);
				match(VIRGULA);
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

	public static class Incrementari_decrementariContext extends ParserRuleContext {
		public FolosireVariabilaContext folosireVariabila() {
			return getRuleContext(FolosireVariabilaContext.class,0);
		}
		public TerminalNode INCREMENTARE() { return getToken(gramaticaParser.INCREMENTARE, 0); }
		public TerminalNode DECREMENTARE() { return getToken(gramaticaParser.DECREMENTARE, 0); }
		public Incrementari_decrementariContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_incrementari_decrementari; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterIncrementari_decrementari(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitIncrementari_decrementari(this);
		}
	}

	public final Incrementari_decrementariContext incrementari_decrementari() throws RecognitionException {
		Incrementari_decrementariContext _localctx = new Incrementari_decrementariContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_incrementari_decrementari);
		try {
			setState(222);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(212);
				folosireVariabila();
				setState(213);
				match(INCREMENTARE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(215);
				folosireVariabila();
				setState(216);
				match(DECREMENTARE);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(218);
				match(INCREMENTARE);
				setState(219);
				folosireVariabila();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(220);
				match(DECREMENTARE);
				setState(221);
				folosireVariabila();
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

	public static class Selectare_parametriContext extends ParserRuleContext {
		public TerminalNode SELECTARE() { return getToken(gramaticaParser.SELECTARE, 0); }
		public TerminalNode PARANTEZA_D() { return getToken(gramaticaParser.PARANTEZA_D, 0); }
		public FolosireVariabilaContext folosireVariabila() {
			return getRuleContext(FolosireVariabilaContext.class,0);
		}
		public TerminalNode PARANTEZA_I() { return getToken(gramaticaParser.PARANTEZA_I, 0); }
		public TerminalNode ACOLADA_D() { return getToken(gramaticaParser.ACOLADA_D, 0); }
		public TerminalNode ACOLADA_I() { return getToken(gramaticaParser.ACOLADA_I, 0); }
		public List<Bloc_caz_selectareContext> bloc_caz_selectare() {
			return getRuleContexts(Bloc_caz_selectareContext.class);
		}
		public Bloc_caz_selectareContext bloc_caz_selectare(int i) {
			return getRuleContext(Bloc_caz_selectareContext.class,i);
		}
		public Caz_implicit_selectareContext caz_implicit_selectare() {
			return getRuleContext(Caz_implicit_selectareContext.class,0);
		}
		public Selectare_parametriContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectare_parametri; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterSelectare_parametri(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitSelectare_parametri(this);
		}
	}

	public final Selectare_parametriContext selectare_parametri() throws RecognitionException {
		Selectare_parametriContext _localctx = new Selectare_parametriContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_selectare_parametri);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(224);
			match(SELECTARE);
			setState(225);
			match(PARANTEZA_D);
			setState(226);
			folosireVariabila();
			setState(227);
			match(PARANTEZA_I);
			setState(228);
			match(ACOLADA_D);
			setState(232);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CAZ) {
				{
				{
				setState(229);
				bloc_caz_selectare();
				}
				}
				setState(234);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(236);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IMPLICIT) {
				{
				setState(235);
				caz_implicit_selectare();
				}
			}

			setState(238);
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

	public static class Bloc_caz_selectareContext extends ParserRuleContext {
		public TerminalNode CAZ() { return getToken(gramaticaParser.CAZ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode DOUA_PUNCTE() { return getToken(gramaticaParser.DOUA_PUNCTE, 0); }
		public TerminalNode INTRERUPE() { return getToken(gramaticaParser.INTRERUPE, 0); }
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public List<LinieContext> linie() {
			return getRuleContexts(LinieContext.class);
		}
		public LinieContext linie(int i) {
			return getRuleContext(LinieContext.class,i);
		}
		public Bloc_caz_selectareContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc_caz_selectare; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterBloc_caz_selectare(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitBloc_caz_selectare(this);
		}
	}

	public final Bloc_caz_selectareContext bloc_caz_selectare() throws RecognitionException {
		Bloc_caz_selectareContext _localctx = new Bloc_caz_selectareContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_bloc_caz_selectare);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			match(CAZ);
			setState(241);
			expr(0);
			setState(242);
			match(DOUA_PUNCTE);
			setState(246);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(243);
					linie();
					}
					} 
				}
				setState(248);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			}
			setState(249);
			match(INTRERUPE);
			setState(250);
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

	public static class Caz_implicit_selectareContext extends ParserRuleContext {
		public TerminalNode IMPLICIT() { return getToken(gramaticaParser.IMPLICIT, 0); }
		public TerminalNode DOUA_PUNCTE() { return getToken(gramaticaParser.DOUA_PUNCTE, 0); }
		public TerminalNode INTRERUPE() { return getToken(gramaticaParser.INTRERUPE, 0); }
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public List<LinieContext> linie() {
			return getRuleContexts(LinieContext.class);
		}
		public LinieContext linie(int i) {
			return getRuleContext(LinieContext.class,i);
		}
		public Caz_implicit_selectareContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caz_implicit_selectare; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterCaz_implicit_selectare(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitCaz_implicit_selectare(this);
		}
	}

	public final Caz_implicit_selectareContext caz_implicit_selectare() throws RecognitionException {
		Caz_implicit_selectareContext _localctx = new Caz_implicit_selectareContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_caz_implicit_selectare);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(252);
			match(IMPLICIT);
			setState(253);
			match(DOUA_PUNCTE);
			setState(257);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(254);
					linie();
					}
					} 
				}
				setState(259);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
			}
			setState(260);
			match(INTRERUPE);
			setState(261);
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

	public static class Executa_pana_cand_parametriContext extends ParserRuleContext {
		public TerminalNode EXECUTA() { return getToken(gramaticaParser.EXECUTA, 0); }
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode PANA_CAND() { return getToken(gramaticaParser.PANA_CAND, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public Executa_pana_cand_parametriContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_executa_pana_cand_parametri; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterExecuta_pana_cand_parametri(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitExecuta_pana_cand_parametri(this);
		}
	}

	public final Executa_pana_cand_parametriContext executa_pana_cand_parametri() throws RecognitionException {
		Executa_pana_cand_parametriContext _localctx = new Executa_pana_cand_parametriContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_executa_pana_cand_parametri);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(263);
			match(EXECUTA);
			setState(264);
			bloc();
			setState(265);
			match(PANA_CAND);
			setState(266);
			expr(0);
			setState(267);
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
		enterRule(_localctx, 42, RULE_scrie);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(269);
			match(SCRIERE);
			setState(270);
			expr(0);
			setState(271);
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
		public List<AtomContext> atom() {
			return getRuleContexts(AtomContext.class);
		}
		public AtomContext atom(int i) {
			return getRuleContext(AtomContext.class,i);
		}
		public TerminalNode MIC_EGAL() { return getToken(gramaticaParser.MIC_EGAL, 0); }
		public TerminalNode MARE_EGAL() { return getToken(gramaticaParser.MARE_EGAL, 0); }
		public TerminalNode MIC() { return getToken(gramaticaParser.MIC, 0); }
		public TerminalNode MARE() { return getToken(gramaticaParser.MARE, 0); }
		public TerminalNode EGAL() { return getToken(gramaticaParser.EGAL, 0); }
		public TerminalNode DIFERIT() { return getToken(gramaticaParser.DIFERIT, 0); }
		public TerminalNode INMULTIRE() { return getToken(gramaticaParser.INMULTIRE, 0); }
		public TerminalNode IMPARTIRE() { return getToken(gramaticaParser.IMPARTIRE, 0); }
		public TerminalNode PROCENT() { return getToken(gramaticaParser.PROCENT, 0); }
		public TerminalNode PLUS() { return getToken(gramaticaParser.PLUS, 0); }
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
		int _startState = 44;
		enterRecursionRule(_localctx, 44, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(287);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
			case 1:
				{
				setState(274);
				match(MINUS);
				setState(275);
				expr(9);
				}
				break;
			case 2:
				{
				setState(276);
				match(NU);
				setState(277);
				expr(8);
				}
				break;
			case 3:
				{
				setState(278);
				atom();
				setState(279);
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
				setState(280);
				atom();
				}
				break;
			case 4:
				{
				setState(282);
				atom();
				setState(283);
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
				setState(284);
				atom();
				}
				break;
			case 5:
				{
				setState(286);
				atom();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(303);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(301);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(289);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(290);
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
						setState(291);
						expr(8);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(292);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(293);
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
						setState(294);
						expr(7);
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(295);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(296);
						match(SI);
						setState(297);
						expr(4);
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(298);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(299);
						match(SAU);
						setState(300);
						expr(3);
						}
						break;
					}
					} 
				}
				setState(305);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,26,_ctx);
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
		public FolosireVariabilaContext folosireVariabila() {
			return getRuleContext(FolosireVariabilaContext.class,0);
		}
		public TerminalNode ADEVARAT() { return getToken(gramaticaParser.ADEVARAT, 0); }
		public TerminalNode FALS() { return getToken(gramaticaParser.FALS, 0); }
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
		enterRule(_localctx, 46, RULE_atom);
		int _la;
		try {
			setState(316);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(306);
				match(PARANTEZA_D);
				setState(307);
				expr(0);
				setState(308);
				match(PARANTEZA_I);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(310);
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
				setState(311);
				folosireVariabila();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(312);
				match(ADEVARAT);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(313);
				match(FALS);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(314);
				apelareFunctie();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(315);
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
		case 22:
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
			return precpred(_ctx, 3);
		case 3:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3;\u0141\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\3\2\3\2\3\3\3\3\3\3\3\3\3\3\3\3\5\3;\n\3\3\4\3\4\3\4\3\4\3\4\3\4\5\4"+
		"C\n\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\5\5M\n\5\3\5\3\5\3\6\7\6R\n\6\f"+
		"\6\16\6U\13\6\3\6\3\6\3\7\3\7\3\7\7\7\\\n\7\f\7\16\7_\13\7\3\7\3\7\3\b"+
		"\3\b\5\be\n\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t"+
		"\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\3\t\5\t\177\n\t\3\n\3\n\3\n\3\n\3"+
		"\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\3\n\5\n\u0095"+
		"\n\n\3\13\3\13\3\13\3\13\3\13\7\13\u009c\n\13\f\13\16\13\u009f\13\13\3"+
		"\13\3\13\5\13\u00a3\n\13\3\f\3\f\3\f\3\r\3\r\5\r\u00aa\n\r\3\16\3\16\3"+
		"\16\3\16\3\17\3\17\3\17\7\17\u00b3\n\17\f\17\16\17\u00b6\13\17\3\17\3"+
		"\17\7\17\u00ba\n\17\f\17\16\17\u00bd\13\17\3\17\3\17\7\17\u00c1\n\17\f"+
		"\17\16\17\u00c4\13\17\3\17\3\17\3\17\3\20\3\20\5\20\u00cb\n\20\3\20\5"+
		"\20\u00ce\n\20\3\21\3\21\5\21\u00d2\n\21\3\21\5\21\u00d5\n\21\3\22\3\22"+
		"\3\22\3\22\3\22\3\22\3\22\3\22\3\22\3\22\5\22\u00e1\n\22\3\23\3\23\3\23"+
		"\3\23\3\23\3\23\7\23\u00e9\n\23\f\23\16\23\u00ec\13\23\3\23\5\23\u00ef"+
		"\n\23\3\23\3\23\3\24\3\24\3\24\3\24\7\24\u00f7\n\24\f\24\16\24\u00fa\13"+
		"\24\3\24\3\24\3\24\3\25\3\25\3\25\7\25\u0102\n\25\f\25\16\25\u0105\13"+
		"\25\3\25\3\25\3\25\3\26\3\26\3\26\3\26\3\26\3\26\3\27\3\27\3\27\3\27\3"+
		"\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\5"+
		"\30\u0122\n\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30\3\30"+
		"\3\30\7\30\u0130\n\30\f\30\16\30\u0133\13\30\3\31\3\31\3\31\3\31\3\31"+
		"\3\31\3\31\3\31\3\31\3\31\5\31\u013f\n\31\3\31\2\3.\32\2\4\6\b\n\f\16"+
		"\20\22\24\26\30\32\34\36 \"$&(*,.\60\2\b\3\2\37 \3\2\r\20\3\2\13\f\4\2"+
		"\23\24\33\33\3\2\21\22\3\2\5\6\2\u015e\2\62\3\2\2\2\4:\3\2\2\2\6<\3\2"+
		"\2\2\bI\3\2\2\2\nS\3\2\2\2\fX\3\2\2\2\16b\3\2\2\2\20~\3\2\2\2\22\u0094"+
		"\3\2\2\2\24\u0096\3\2\2\2\26\u00a4\3\2\2\2\30\u00a9\3\2\2\2\32\u00ab\3"+
		"\2\2\2\34\u00af\3\2\2\2\36\u00ca\3\2\2\2 \u00d1\3\2\2\2\"\u00e0\3\2\2"+
		"\2$\u00e2\3\2\2\2&\u00f2\3\2\2\2(\u00fe\3\2\2\2*\u0109\3\2\2\2,\u010f"+
		"\3\2\2\2.\u0121\3\2\2\2\60\u013e\3\2\2\2\62\63\78\2\2\63\3\3\2\2\2\64"+
		"\65\7\67\2\2\65\66\78\2\2\66\67\7\'\2\2\67;\5.\30\289\7\67\2\29;\78\2"+
		"\2:\64\3\2\2\2:8\3\2\2\2;\5\3\2\2\2<=\7\64\2\2=>\78\2\2>B\7!\2\2?@\7\67"+
		"\2\2@A\t\2\2\2AC\78\2\2B?\3\2\2\2BC\3\2\2\2CD\3\2\2\2DE\7\"\2\2EF\7%\2"+
		"\2FG\7\67\2\2GH\5\f\7\2H\7\3\2\2\2IJ\78\2\2JL\7!\2\2KM\5.\30\2LK\3\2\2"+
		"\2LM\3\2\2\2MN\3\2\2\2NO\7\"\2\2O\t\3\2\2\2PR\5\20\t\2QP\3\2\2\2RU\3\2"+
		"\2\2SQ\3\2\2\2ST\3\2\2\2TV\3\2\2\2US\3\2\2\2VW\7\2\2\3W\13\3\2\2\2X]\7"+
		"#\2\2Y\\\5\16\b\2Z\\\5\20\t\2[Y\3\2\2\2[Z\3\2\2\2\\_\3\2\2\2][\3\2\2\2"+
		"]^\3\2\2\2^`\3\2\2\2_]\3\2\2\2`a\7$\2\2a\r\3\2\2\2bd\7\7\2\2ce\5.\30\2"+
		"dc\3\2\2\2de\3\2\2\2ef\3\2\2\2fg\7)\2\2g\17\3\2\2\2hi\5\4\3\2ij\7)\2\2"+
		"j\177\3\2\2\2k\177\5\f\7\2l\177\5\6\4\2mn\5\22\n\2no\7)\2\2o\177\3\2\2"+
		"\2pq\5\"\22\2qr\7)\2\2r\177\3\2\2\2s\177\5\24\13\2t\177\5*\26\2u\177\5"+
		"\32\16\2v\177\5\34\17\2wx\5\b\5\2xy\7)\2\2y\177\3\2\2\2z\177\5$\23\2{"+
		"\177\5,\27\2|}\7\63\2\2}\177\7)\2\2~h\3\2\2\2~k\3\2\2\2~l\3\2\2\2~m\3"+
		"\2\2\2~p\3\2\2\2~s\3\2\2\2~t\3\2\2\2~u\3\2\2\2~v\3\2\2\2~w\3\2\2\2~z\3"+
		"\2\2\2~{\3\2\2\2~|\3\2\2\2\177\21\3\2\2\2\u0080\u0081\5\2\2\2\u0081\u0082"+
		"\7\'\2\2\u0082\u0083\5.\30\2\u0083\u0095\3\2\2\2\u0084\u0085\5\2\2\2\u0085"+
		"\u0086\7\25\2\2\u0086\u0087\5.\30\2\u0087\u0095\3\2\2\2\u0088\u0089\5"+
		"\2\2\2\u0089\u008a\7\27\2\2\u008a\u008b\5.\30\2\u008b\u0095\3\2\2\2\u008c"+
		"\u008d\5\2\2\2\u008d\u008e\7\32\2\2\u008e\u008f\5.\30\2\u008f\u0095\3"+
		"\2\2\2\u0090\u0091\5\2\2\2\u0091\u0092\7\31\2\2\u0092\u0093\5.\30\2\u0093"+
		"\u0095\3\2\2\2\u0094\u0080\3\2\2\2\u0094\u0084\3\2\2\2\u0094\u0088\3\2"+
		"\2\2\u0094\u008c\3\2\2\2\u0094\u0090\3\2\2\2\u0095\23\3\2\2\2\u0096\u0097"+
		"\7*\2\2\u0097\u009d\5\26\f\2\u0098\u0099\7+\2\2\u0099\u009a\7*\2\2\u009a"+
		"\u009c\5\26\f\2\u009b\u0098\3\2\2\2\u009c\u009f\3\2\2\2\u009d\u009b\3"+
		"\2\2\2\u009d\u009e\3\2\2\2\u009e\u00a2\3\2\2\2\u009f\u009d\3\2\2\2\u00a0"+
		"\u00a1\7+\2\2\u00a1\u00a3\5\30\r\2\u00a2\u00a0\3\2\2\2\u00a2\u00a3\3\2"+
		"\2\2\u00a3\25\3\2\2\2\u00a4\u00a5\5.\30\2\u00a5\u00a6\5\30\r\2\u00a6\27"+
		"\3\2\2\2\u00a7\u00aa\5\f\7\2\u00a8\u00aa\5\20\t\2\u00a9\u00a7\3\2\2\2"+
		"\u00a9\u00a8\3\2\2\2\u00aa\31\3\2\2\2\u00ab\u00ac\7-\2\2\u00ac\u00ad\5"+
		".\30\2\u00ad\u00ae\5\f\7\2\u00ae\33\3\2\2\2\u00af\u00b0\7,\2\2\u00b0\u00b4"+
		"\7!\2\2\u00b1\u00b3\5\36\20\2\u00b2\u00b1\3\2\2\2\u00b3\u00b6\3\2\2\2"+
		"\u00b4\u00b2\3\2\2\2\u00b4\u00b5\3\2\2\2\u00b5\u00b7\3\2\2\2\u00b6\u00b4"+
		"\3\2\2\2\u00b7\u00bb\7)\2\2\u00b8\u00ba\5.\30\2\u00b9\u00b8\3\2\2\2\u00ba"+
		"\u00bd\3\2\2\2\u00bb\u00b9\3\2\2\2\u00bb\u00bc\3\2\2\2\u00bc\u00be\3\2"+
		"\2\2\u00bd\u00bb\3\2\2\2\u00be\u00c2\7)\2\2\u00bf\u00c1\5 \21\2\u00c0"+
		"\u00bf\3\2\2\2\u00c1\u00c4\3\2\2\2\u00c2\u00c0\3\2\2\2\u00c2\u00c3\3\2"+
		"\2\2\u00c3\u00c5\3\2\2\2\u00c4\u00c2\3\2\2\2\u00c5\u00c6\7\"\2\2\u00c6"+
		"\u00c7\5\f\7\2\u00c7\35\3\2\2\2\u00c8\u00cb\5\22\n\2\u00c9\u00cb\5\4\3"+
		"\2\u00ca\u00c8\3\2\2\2\u00ca\u00c9\3\2\2\2\u00cb\u00cd\3\2\2\2\u00cc\u00ce"+
		"\7(\2\2\u00cd\u00cc\3\2\2\2\u00cd\u00ce\3\2\2\2\u00ce\37\3\2\2\2\u00cf"+
		"\u00d2\5\"\22\2\u00d0\u00d2\5\22\n\2\u00d1\u00cf\3\2\2\2\u00d1\u00d0\3"+
		"\2\2\2\u00d2\u00d4\3\2\2\2\u00d3\u00d5\7(\2\2\u00d4\u00d3\3\2\2\2\u00d4"+
		"\u00d5\3\2\2\2\u00d5!\3\2\2\2\u00d6\u00d7\5\2\2\2\u00d7\u00d8\7\26\2\2"+
		"\u00d8\u00e1\3\2\2\2\u00d9\u00da\5\2\2\2\u00da\u00db\7\30\2\2\u00db\u00e1"+
		"\3\2\2\2\u00dc\u00dd\7\26\2\2\u00dd\u00e1\5\2\2\2\u00de\u00df\7\30\2\2"+
		"\u00df\u00e1\5\2\2\2\u00e0\u00d6\3\2\2\2\u00e0\u00d9\3\2\2\2\u00e0\u00dc"+
		"\3\2\2\2\u00e0\u00de\3\2\2\2\u00e1#\3\2\2\2\u00e2\u00e3\7\60\2\2\u00e3"+
		"\u00e4\7!\2\2\u00e4\u00e5\5\2\2\2\u00e5\u00e6\7\"\2\2\u00e6\u00ea\7#\2"+
		"\2\u00e7\u00e9\5&\24\2\u00e8\u00e7\3\2\2\2\u00e9\u00ec\3\2\2\2\u00ea\u00e8"+
		"\3\2\2\2\u00ea\u00eb\3\2\2\2\u00eb\u00ee\3\2\2\2\u00ec\u00ea\3\2\2\2\u00ed"+
		"\u00ef\5(\25\2\u00ee\u00ed\3\2\2\2\u00ee\u00ef\3\2\2\2\u00ef\u00f0\3\2"+
		"\2\2\u00f0\u00f1\7$\2\2\u00f1%\3\2\2\2\u00f2\u00f3\7\61\2\2\u00f3\u00f4"+
		"\5.\30\2\u00f4\u00f8\7%\2\2\u00f5\u00f7\5\20\t\2\u00f6\u00f5\3\2\2\2\u00f7"+
		"\u00fa\3\2\2\2\u00f8\u00f6\3\2\2\2\u00f8\u00f9\3\2\2\2\u00f9\u00fb\3\2"+
		"\2\2\u00fa\u00f8\3\2\2\2\u00fb\u00fc\7\63\2\2\u00fc\u00fd\7)\2\2\u00fd"+
		"\'\3\2\2\2\u00fe\u00ff\7\62\2\2\u00ff\u0103\7%\2\2\u0100\u0102\5\20\t"+
		"\2\u0101\u0100\3\2\2\2\u0102\u0105\3\2\2\2\u0103\u0101\3\2\2\2\u0103\u0104"+
		"\3\2\2\2\u0104\u0106\3\2\2\2\u0105\u0103\3\2\2\2\u0106\u0107\7\63\2\2"+
		"\u0107\u0108\7)\2\2\u0108)\3\2\2\2\u0109\u010a\7.\2\2\u010a\u010b\5\f"+
		"\7\2\u010b\u010c\7/\2\2\u010c\u010d\5.\30\2\u010d\u010e\7)\2\2\u010e+"+
		"\3\2\2\2\u010f\u0110\7\36\2\2\u0110\u0111\5.\30\2\u0111\u0112\7)\2\2\u0112"+
		"-\3\2\2\2\u0113\u0114\b\30\1\2\u0114\u0115\7\22\2\2\u0115\u0122\5.\30"+
		"\13\u0116\u0117\7\n\2\2\u0117\u0122\5.\30\n\u0118\u0119\5\60\31\2\u0119"+
		"\u011a\t\3\2\2\u011a\u011b\5\60\31\2\u011b\u0122\3\2\2\2\u011c\u011d\5"+
		"\60\31\2\u011d\u011e\t\4\2\2\u011e\u011f\5\60\31\2\u011f\u0122\3\2\2\2"+
		"\u0120\u0122\5\60\31\2\u0121\u0113\3\2\2\2\u0121\u0116\3\2\2\2\u0121\u0118"+
		"\3\2\2\2\u0121\u011c\3\2\2\2\u0121\u0120\3\2\2\2\u0122\u0131\3\2\2\2\u0123"+
		"\u0124\f\t\2\2\u0124\u0125\t\5\2\2\u0125\u0130\5.\30\n\u0126\u0127\f\b"+
		"\2\2\u0127\u0128\t\6\2\2\u0128\u0130\5.\30\t\u0129\u012a\f\5\2\2\u012a"+
		"\u012b\7\t\2\2\u012b\u0130\5.\30\6\u012c\u012d\f\4\2\2\u012d\u012e\7\b"+
		"\2\2\u012e\u0130\5.\30\5\u012f\u0123\3\2\2\2\u012f\u0126\3\2\2\2\u012f"+
		"\u0129\3\2\2\2\u012f\u012c\3\2\2\2\u0130\u0133\3\2\2\2\u0131\u012f\3\2"+
		"\2\2\u0131\u0132\3\2\2\2\u0132/\3\2\2\2\u0133\u0131\3\2\2\2\u0134\u0135"+
		"\7!\2\2\u0135\u0136\5.\30\2\u0136\u0137\7\"\2\2\u0137\u013f\3\2\2\2\u0138"+
		"\u013f\t\7\2\2\u0139\u013f\5\2\2\2\u013a\u013f\7\3\2\2\u013b\u013f\7\4"+
		"\2\2\u013c\u013f\5\b\5\2\u013d\u013f\79\2\2\u013e\u0134\3\2\2\2\u013e"+
		"\u0138\3\2\2\2\u013e\u0139\3\2\2\2\u013e\u013a\3\2\2\2\u013e\u013b\3\2"+
		"\2\2\u013e\u013c\3\2\2\2\u013e\u013d\3\2\2\2\u013f\61\3\2\2\2\36:BLS["+
		"]d~\u0094\u009d\u00a2\u00a9\u00b4\u00bb\u00c2\u00ca\u00cd\u00d1\u00d4"+
		"\u00e0\u00ea\u00ee\u00f8\u0103\u0121\u012f\u0131\u013e";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}