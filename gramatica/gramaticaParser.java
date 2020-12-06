// Generated from gramatica.g4 by ANTLR 4.7.1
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
	static { RuntimeMetaData.checkVersion("4.7.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		INTREG=1, REAL=2, CARACTER=3, STRING=4, VID=5, VARIABILA=6, PLUS=7, MINUS=8, 
		INMULTIRE=9, IMPARTIRE=10, PLUS_ATR=11, INCREMENTARE=12, MINUS_ATR=13, 
		DECREMENTARE=14, INMULTIRE_ATR=15, IMPARITRE_ATR=16, PROCENT=17, PUTERE=18, 
		MIC=19, MARE=20, MIC_EGAL=21, MARE_EGAL=22, AMPERSAND=23, DIEZ=24, PARANTEZA_D=25, 
		PARANTEZA_I=26, ACOLADA_D=27, ACOLADA_I=28, DOUA_PUNCTE=29, PUNCT=30, 
		ATRIBUIRE=31, VIRGULA=32, PUNCT_VIRGULA=33, SI=34, SAU=35, NU=36, DIFERIT=37, 
		EGAL=38, CITIRE=39, SCRIERE=40, DACA=41, ALTFEL=42, PENTRU=43, CAT_TIMP=44, 
		EXECUTA=45, PANA_CAND=46, SELECTARE=47, CAZ=48, INTRERUPE=49, FUNCTIE=50, 
		COMENTARIU=51, SPATIU=52;
	public static final int
		RULE_program = 0, RULE_linie = 1;
	public static final String[] ruleNames = {
		"program", "linie"
	};

	private static final String[] _LITERAL_NAMES = {
		null, null, null, null, null, "'vid'", null, "'+'", "'-'", "'*'", "'/'", 
		"'+='", "'++'", "'-='", "'--'", "'*='", "'=/'", "'%'", "'^'", "'<'", "'>'", 
		"'<='", "'>='", "'&'", "'#'", "'('", "')'", "'{'", "'}'", "':'", "'.'", 
		"'='", "','", "';'", "'SI'", "'SAU'", "'NU'", "'DIFERIT'", "'EGAL'", "'CITESTE'", 
		"'SCRIE'", "'DACA'", "'ALTFEL'", "'PENTRU'", "'CAT_TIMP'", "'EXECUTA'", 
		"'PANA_CAND'", "'SELECTARE'", "'CAZ'", "'INTRERUPE'", "'FUNCTIE'"
	};
	private static final String[] _SYMBOLIC_NAMES = {
		null, "INTREG", "REAL", "CARACTER", "STRING", "VID", "VARIABILA", "PLUS", 
		"MINUS", "INMULTIRE", "IMPARTIRE", "PLUS_ATR", "INCREMENTARE", "MINUS_ATR", 
		"DECREMENTARE", "INMULTIRE_ATR", "IMPARITRE_ATR", "PROCENT", "PUTERE", 
		"MIC", "MARE", "MIC_EGAL", "MARE_EGAL", "AMPERSAND", "DIEZ", "PARANTEZA_D", 
		"PARANTEZA_I", "ACOLADA_D", "ACOLADA_I", "DOUA_PUNCTE", "PUNCT", "ATRIBUIRE", 
		"VIRGULA", "PUNCT_VIRGULA", "SI", "SAU", "NU", "DIFERIT", "EGAL", "CITIRE", 
		"SCRIERE", "DACA", "ALTFEL", "PENTRU", "CAT_TIMP", "EXECUTA", "PANA_CAND", 
		"SELECTARE", "CAZ", "INTRERUPE", "FUNCTIE", "COMENTARIU", "SPATIU"
	};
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
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(gramaticaParser.EOF, 0); }
		public List<LinieContext> linie() {
			return getRuleContexts(LinieContext.class);
		}
		public LinieContext linie(int i) {
			return getRuleContext(LinieContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof gramaticaListener ) ((gramaticaListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(5); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(4);
				linie();
				}
				}
				setState(7); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==VARIABILA );
			setState(9);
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

	public static class LinieContext extends ParserRuleContext {
		public TerminalNode VARIABILA() { return getToken(gramaticaParser.VARIABILA, 0); }
		public TerminalNode ATRIBUIRE() { return getToken(gramaticaParser.ATRIBUIRE, 0); }
		public TerminalNode PUNCT_VIRGULA() { return getToken(gramaticaParser.PUNCT_VIRGULA, 0); }
		public TerminalNode INTREG() { return getToken(gramaticaParser.INTREG, 0); }
		public TerminalNode REAL() { return getToken(gramaticaParser.REAL, 0); }
		public TerminalNode CARACTER() { return getToken(gramaticaParser.CARACTER, 0); }
		public TerminalNode STRING() { return getToken(gramaticaParser.STRING, 0); }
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
		enterRule(_localctx, 2, RULE_linie);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(11);
			match(VARIABILA);
			setState(12);
			match(ATRIBUIRE);
			setState(13);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << INTREG) | (1L << REAL) | (1L << CARACTER) | (1L << STRING))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(14);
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

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3\66\23\4\2\t\2\4\3"+
		"\t\3\3\2\6\2\b\n\2\r\2\16\2\t\3\2\3\2\3\3\3\3\3\3\3\3\3\3\3\3\2\2\4\2"+
		"\4\2\3\3\2\3\6\2\21\2\7\3\2\2\2\4\r\3\2\2\2\6\b\5\4\3\2\7\6\3\2\2\2\b"+
		"\t\3\2\2\2\t\7\3\2\2\2\t\n\3\2\2\2\n\13\3\2\2\2\13\f\7\2\2\3\f\3\3\2\2"+
		"\2\r\16\7\b\2\2\16\17\7!\2\2\17\20\t\2\2\2\20\21\7#\2\2\21\5\3\2\2\2\3"+
		"\t";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}