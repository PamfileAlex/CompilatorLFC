// Generated from gramatica.g4 by ANTLR 4.9
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class gramaticaLexer extends Lexer {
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
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"TIP_INT", "TIP_REAL", "TIP_CARACTER", "TIP_SIR", "TIP_VID", "TIP_BOOLEAN", 
			"ADEVARAT", "FALS", "LITERA_MICA", "LITERA_MARE", "LITERA", "CIFRA", 
			"CIFRA_NENULA", "SEMN", "INTREG", "REAL", "RETURN", "SAU", "SI", "NU", 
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


	public gramaticaLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "gramatica.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2;\u01d1\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4"+
		",\t,\4-\t-\4.\t.\4/\t/\4\60\t\60\4\61\t\61\4\62\t\62\4\63\t\63\4\64\t"+
		"\64\4\65\t\65\4\66\t\66\4\67\t\67\48\t8\49\t9\4:\t:\4;\t;\4<\t<\4=\t="+
		"\4>\t>\4?\t?\4@\t@\4A\tA\4B\tB\4C\tC\4D\tD\4E\tE\4F\tF\3\2\3\2\3\2\3\2"+
		"\3\2\3\2\3\2\3\3\3\3\3\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3"+
		"\4\3\5\3\5\3\5\3\5\3\6\3\6\3\6\3\6\3\7\3\7\3\7\3\7\3\7\3\b\3\b\3\b\3\b"+
		"\3\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\n\3\n\3\13\3\13\3\f\3\f\5\f"+
		"\u00c5\n\f\3\r\3\r\3\16\3\16\3\17\3\17\3\20\5\20\u00ce\n\20\3\20\3\20"+
		"\7\20\u00d2\n\20\f\20\16\20\u00d5\13\20\3\20\5\20\u00d8\n\20\3\21\3\21"+
		"\3\21\3\21\3\21\3\21\3\21\3\21\5\21\u00e2\n\21\3\22\3\22\3\22\3\22\3\22"+
		"\3\22\3\22\3\22\3\22\3\22\3\22\3\23\3\23\3\23\3\24\3\24\3\24\3\25\3\25"+
		"\3\25\3\26\3\26\3\26\3\27\3\27\3\27\3\30\3\30\3\31\3\31\3\32\3\32\3\32"+
		"\3\33\3\33\3\33\3\34\3\34\3\35\3\35\3\36\3\36\3\37\3\37\3 \3 \3 \3!\3"+
		"!\3!\3\"\3\"\3\"\3#\3#\3#\3$\3$\3$\3%\3%\3%\3&\3&\3\'\3\'\3(\3(\3(\3("+
		"\3(\3(\3(\3(\3)\3)\3)\3)\3)\3)\3*\3*\3+\3+\3,\3,\3-\3-\3.\3.\3/\3/\3\60"+
		"\3\60\3\61\3\61\3\62\3\62\3\63\3\63\3\64\3\64\3\65\3\65\3\65\3\65\3\65"+
		"\3\66\3\66\3\66\3\66\3\66\3\66\3\66\3\67\3\67\3\67\3\67\3\67\3\67\3\67"+
		"\38\38\38\38\38\38\38\38\38\39\39\39\39\39\39\39\39\3:\3:\3:\3:\3:\3:"+
		"\3:\3:\3:\3:\3;\3;\3;\3;\3;\3;\3;\3;\3;\3;\3<\3<\3<\3<\3=\3=\3=\3=\3="+
		"\3=\3=\3=\3=\3>\3>\3>\3>\3>\3>\3>\3>\3>\3>\3?\3?\3?\3?\3?\3?\3?\3?\3@"+
		"\3@\3@\3@\3@\7@\u01a6\n@\f@\16@\u01a9\13@\3@\3@\3A\3A\3A\3A\3B\3B\3B\3"+
		"B\3B\3B\5B\u01b7\nB\3C\3C\3C\7C\u01bc\nC\fC\16C\u01bf\13C\3D\3D\3D\3D"+
		"\7D\u01c5\nD\fD\16D\u01c8\13D\3D\3D\3E\3E\3E\3E\3F\3F\2\2G\3\2\5\2\7\2"+
		"\t\2\13\2\r\2\17\3\21\4\23\2\25\2\27\2\31\2\33\2\35\2\37\5!\6#\7%\b\'"+
		"\t)\n+\13-\f/\r\61\16\63\17\65\20\67\219\22;\23=\24?\25A\26C\27E\30G\31"+
		"I\32K\33M\34O\35Q\36S\37U W!Y\"[#]$_%a&c\'e(g)i*k+m,o-q.s/u\60w\61y\62"+
		"{\63}\64\177\65\u0081\66\u0083\67\u00858\u00879\u0089:\u008b;\3\2\n\3"+
		"\2c|\3\2C\\\3\2\62;\3\2\63;\4\2\f\f\17\17\4\2\13\f\"\"\5\2\f\f\17\17$"+
		"$\5\2\13\f\17\17\"\"\2\u01d3\2\17\3\2\2\2\2\21\3\2\2\2\2\37\3\2\2\2\2"+
		"!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\2+\3\2\2\2\2-\3"+
		"\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\2\65\3\2\2\2\2\67\3\2\2\2"+
		"\29\3\2\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2\2A\3\2\2\2\2C\3\2\2\2\2E"+
		"\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M\3\2\2\2\2O\3\2\2\2\2Q\3\2"+
		"\2\2\2S\3\2\2\2\2U\3\2\2\2\2W\3\2\2\2\2Y\3\2\2\2\2[\3\2\2\2\2]\3\2\2\2"+
		"\2_\3\2\2\2\2a\3\2\2\2\2c\3\2\2\2\2e\3\2\2\2\2g\3\2\2\2\2i\3\2\2\2\2k"+
		"\3\2\2\2\2m\3\2\2\2\2o\3\2\2\2\2q\3\2\2\2\2s\3\2\2\2\2u\3\2\2\2\2w\3\2"+
		"\2\2\2y\3\2\2\2\2{\3\2\2\2\2}\3\2\2\2\2\177\3\2\2\2\2\u0081\3\2\2\2\2"+
		"\u0083\3\2\2\2\2\u0085\3\2\2\2\2\u0087\3\2\2\2\2\u0089\3\2\2\2\2\u008b"+
		"\3\2\2\2\3\u008d\3\2\2\2\5\u0094\3\2\2\2\7\u0099\3\2\2\2\t\u00a3\3\2\2"+
		"\2\13\u00a7\3\2\2\2\r\u00ab\3\2\2\2\17\u00b0\3\2\2\2\21\u00b9\3\2\2\2"+
		"\23\u00be\3\2\2\2\25\u00c0\3\2\2\2\27\u00c4\3\2\2\2\31\u00c6\3\2\2\2\33"+
		"\u00c8\3\2\2\2\35\u00ca\3\2\2\2\37\u00d7\3\2\2\2!\u00d9\3\2\2\2#\u00e3"+
		"\3\2\2\2%\u00ee\3\2\2\2\'\u00f1\3\2\2\2)\u00f4\3\2\2\2+\u00f7\3\2\2\2"+
		"-\u00fa\3\2\2\2/\u00fd\3\2\2\2\61\u00ff\3\2\2\2\63\u0101\3\2\2\2\65\u0104"+
		"\3\2\2\2\67\u0107\3\2\2\29\u0109\3\2\2\2;\u010b\3\2\2\2=\u010d\3\2\2\2"+
		"?\u010f\3\2\2\2A\u0112\3\2\2\2C\u0115\3\2\2\2E\u0118\3\2\2\2G\u011b\3"+
		"\2\2\2I\u011e\3\2\2\2K\u0121\3\2\2\2M\u0123\3\2\2\2O\u0125\3\2\2\2Q\u012d"+
		"\3\2\2\2S\u0133\3\2\2\2U\u0135\3\2\2\2W\u0137\3\2\2\2Y\u0139\3\2\2\2["+
		"\u013b\3\2\2\2]\u013d\3\2\2\2_\u013f\3\2\2\2a\u0141\3\2\2\2c\u0143\3\2"+
		"\2\2e\u0145\3\2\2\2g\u0147\3\2\2\2i\u0149\3\2\2\2k\u014e\3\2\2\2m\u0155"+
		"\3\2\2\2o\u015c\3\2\2\2q\u0165\3\2\2\2s\u016d\3\2\2\2u\u0177\3\2\2\2w"+
		"\u0181\3\2\2\2y\u0185\3\2\2\2{\u018e\3\2\2\2}\u0198\3\2\2\2\177\u01a0"+
		"\3\2\2\2\u0081\u01ac\3\2\2\2\u0083\u01b6\3\2\2\2\u0085\u01b8\3\2\2\2\u0087"+
		"\u01c0\3\2\2\2\u0089\u01cb\3\2\2\2\u008b\u01cf\3\2\2\2\u008d\u008e\7k"+
		"\2\2\u008e\u008f\7p\2\2\u008f\u0090\7v\2\2\u0090\u0091\7t\2\2\u0091\u0092"+
		"\7g\2\2\u0092\u0093\7i\2\2\u0093\4\3\2\2\2\u0094\u0095\7t\2\2\u0095\u0096"+
		"\7g\2\2\u0096\u0097\7c\2\2\u0097\u0098\7n\2\2\u0098\6\3\2\2\2\u0099\u009a"+
		"\7e\2\2\u009a\u009b\7j\2\2\u009b\u009c\7c\2\2\u009c\u009d\7t\2\2\u009d"+
		"\u009e\7c\2\2\u009e\u009f\7e\2\2\u009f\u00a0\7v\2\2\u00a0\u00a1\7g\2\2"+
		"\u00a1\u00a2\7t\2\2\u00a2\b\3\2\2\2\u00a3\u00a4\7u\2\2\u00a4\u00a5\7k"+
		"\2\2\u00a5\u00a6\7t\2\2\u00a6\n\3\2\2\2\u00a7\u00a8\7x\2\2\u00a8\u00a9"+
		"\7k\2\2\u00a9\u00aa\7f\2\2\u00aa\f\3\2\2\2\u00ab\u00ac\7d\2\2\u00ac\u00ad"+
		"\7q\2\2\u00ad\u00ae\7q\2\2\u00ae\u00af\7n\2\2\u00af\16\3\2\2\2\u00b0\u00b1"+
		"\7c\2\2\u00b1\u00b2\7f\2\2\u00b2\u00b3\7g\2\2\u00b3\u00b4\7x\2\2\u00b4"+
		"\u00b5\7c\2\2\u00b5\u00b6\7t\2\2\u00b6\u00b7\7c\2\2\u00b7\u00b8\7v\2\2"+
		"\u00b8\20\3\2\2\2\u00b9\u00ba\7h\2\2\u00ba\u00bb\7c\2\2\u00bb\u00bc\7"+
		"n\2\2\u00bc\u00bd\7u\2\2\u00bd\22\3\2\2\2\u00be\u00bf\t\2\2\2\u00bf\24"+
		"\3\2\2\2\u00c0\u00c1\t\3\2\2\u00c1\26\3\2\2\2\u00c2\u00c5\5\23\n\2\u00c3"+
		"\u00c5\5\25\13\2\u00c4\u00c2\3\2\2\2\u00c4\u00c3\3\2\2\2\u00c5\30\3\2"+
		"\2\2\u00c6\u00c7\t\4\2\2\u00c7\32\3\2\2\2\u00c8\u00c9\t\5\2\2\u00c9\34"+
		"\3\2\2\2\u00ca\u00cb\7/\2\2\u00cb\36\3\2\2\2\u00cc\u00ce\5\35\17\2\u00cd"+
		"\u00cc\3\2\2\2\u00cd\u00ce\3\2\2\2\u00ce\u00cf\3\2\2\2\u00cf\u00d3\5\33"+
		"\16\2\u00d0\u00d2\5\31\r\2\u00d1\u00d0\3\2\2\2\u00d2\u00d5\3\2\2\2\u00d3"+
		"\u00d1\3\2\2\2\u00d3\u00d4\3\2\2\2\u00d4\u00d8\3\2\2\2\u00d5\u00d3\3\2"+
		"\2\2\u00d6\u00d8\7\62\2\2\u00d7\u00cd\3\2\2\2\u00d7\u00d6\3\2\2\2\u00d8"+
		" \3\2\2\2\u00d9\u00da\5\37\20\2\u00da\u00db\5a\61\2\u00db\u00e1\5\31\r"+
		"\2\u00dc\u00dd\7g\2\2\u00dd\u00de\5\35\17\2\u00de\u00df\5\33\16\2\u00df"+
		"\u00e0\5\31\r\2\u00e0\u00e2\3\2\2\2\u00e1\u00dc\3\2\2\2\u00e1\u00e2\3"+
		"\2\2\2\u00e2\"\3\2\2\2\u00e3\u00e4\7t\2\2\u00e4\u00e5\7g\2\2\u00e5\u00e6"+
		"\7v\2\2\u00e6\u00e7\7w\2\2\u00e7\u00e8\7t\2\2\u00e8\u00e9\7p\2\2\u00e9"+
		"\u00ea\7g\2\2\u00ea\u00eb\7c\2\2\u00eb\u00ec\7|\2\2\u00ec\u00ed\7c\2\2"+
		"\u00ed$\3\2\2\2\u00ee\u00ef\7~\2\2\u00ef\u00f0\7~\2\2\u00f0&\3\2\2\2\u00f1"+
		"\u00f2\7(\2\2\u00f2\u00f3\7(\2\2\u00f3(\3\2\2\2\u00f4\u00f5\7P\2\2\u00f5"+
		"\u00f6\7W\2\2\u00f6*\3\2\2\2\u00f7\u00f8\7?\2\2\u00f8\u00f9\7?\2\2\u00f9"+
		",\3\2\2\2\u00fa\u00fb\7#\2\2\u00fb\u00fc\7?\2\2\u00fc.\3\2\2\2\u00fd\u00fe"+
		"\7@\2\2\u00fe\60\3\2\2\2\u00ff\u0100\7>\2\2\u0100\62\3\2\2\2\u0101\u0102"+
		"\7@\2\2\u0102\u0103\7?\2\2\u0103\64\3\2\2\2\u0104\u0105\7>\2\2\u0105\u0106"+
		"\7?\2\2\u0106\66\3\2\2\2\u0107\u0108\7-\2\2\u01088\3\2\2\2\u0109\u010a"+
		"\7/\2\2\u010a:\3\2\2\2\u010b\u010c\7,\2\2\u010c<\3\2\2\2\u010d\u010e\7"+
		"\61\2\2\u010e>\3\2\2\2\u010f\u0110\7-\2\2\u0110\u0111\7?\2\2\u0111@\3"+
		"\2\2\2\u0112\u0113\7-\2\2\u0113\u0114\7-\2\2\u0114B\3\2\2\2\u0115\u0116"+
		"\7/\2\2\u0116\u0117\7?\2\2\u0117D\3\2\2\2\u0118\u0119\7/\2\2\u0119\u011a"+
		"\7/\2\2\u011aF\3\2\2\2\u011b\u011c\7,\2\2\u011c\u011d\7?\2\2\u011dH\3"+
		"\2\2\2\u011e\u011f\7\61\2\2\u011f\u0120\7?\2\2\u0120J\3\2\2\2\u0121\u0122"+
		"\7\'\2\2\u0122L\3\2\2\2\u0123\u0124\7`\2\2\u0124N\3\2\2\2\u0125\u0126"+
		"\7E\2\2\u0126\u0127\7K\2\2\u0127\u0128\7V\2\2\u0128\u0129\7G\2\2\u0129"+
		"\u012a\7U\2\2\u012a\u012b\7V\2\2\u012b\u012c\7G\2\2\u012cP\3\2\2\2\u012d"+
		"\u012e\7U\2\2\u012e\u012f\7E\2\2\u012f\u0130\7T\2\2\u0130\u0131\7K\2\2"+
		"\u0131\u0132\7G\2\2\u0132R\3\2\2\2\u0133\u0134\7(\2\2\u0134T\3\2\2\2\u0135"+
		"\u0136\7%\2\2\u0136V\3\2\2\2\u0137\u0138\7*\2\2\u0138X\3\2\2\2\u0139\u013a"+
		"\7+\2\2\u013aZ\3\2\2\2\u013b\u013c\7}\2\2\u013c\\\3\2\2\2\u013d\u013e"+
		"\7\177\2\2\u013e^\3\2\2\2\u013f\u0140\7<\2\2\u0140`\3\2\2\2\u0141\u0142"+
		"\7\60\2\2\u0142b\3\2\2\2\u0143\u0144\7?\2\2\u0144d\3\2\2\2\u0145\u0146"+
		"\7.\2\2\u0146f\3\2\2\2\u0147\u0148\7=\2\2\u0148h\3\2\2\2\u0149\u014a\7"+
		"F\2\2\u014a\u014b\7C\2\2\u014b\u014c\7E\2\2\u014c\u014d\7C\2\2\u014dj"+
		"\3\2\2\2\u014e\u014f\7C\2\2\u014f\u0150\7N\2\2\u0150\u0151\7V\2\2\u0151"+
		"\u0152\7H\2\2\u0152\u0153\7G\2\2\u0153\u0154\7N\2\2\u0154l\3\2\2\2\u0155"+
		"\u0156\7R\2\2\u0156\u0157\7G\2\2\u0157\u0158\7P\2\2\u0158\u0159\7V\2\2"+
		"\u0159\u015a\7T\2\2\u015a\u015b\7W\2\2\u015bn\3\2\2\2\u015c\u015d\7E\2"+
		"\2\u015d\u015e\7C\2\2\u015e\u015f\7V\2\2\u015f\u0160\7a\2\2\u0160\u0161"+
		"\7V\2\2\u0161\u0162\7K\2\2\u0162\u0163\7O\2\2\u0163\u0164\7R\2\2\u0164"+
		"p\3\2\2\2\u0165\u0166\7G\2\2\u0166\u0167\7Z\2\2\u0167\u0168\7G\2\2\u0168"+
		"\u0169\7E\2\2\u0169\u016a\7W\2\2\u016a\u016b\7V\2\2\u016b\u016c\7C\2\2"+
		"\u016cr\3\2\2\2\u016d\u016e\7R\2\2\u016e\u016f\7C\2\2\u016f\u0170\7P\2"+
		"\2\u0170\u0171\7C\2\2\u0171\u0172\7a\2\2\u0172\u0173\7E\2\2\u0173\u0174"+
		"\7C\2\2\u0174\u0175\7P\2\2\u0175\u0176\7F\2\2\u0176t\3\2\2\2\u0177\u0178"+
		"\7U\2\2\u0178\u0179\7G\2\2\u0179\u017a\7N\2\2\u017a\u017b\7G\2\2\u017b"+
		"\u017c\7E\2\2\u017c\u017d\7V\2\2\u017d\u017e\7C\2\2\u017e\u017f\7T\2\2"+
		"\u017f\u0180\7G\2\2\u0180v\3\2\2\2\u0181\u0182\7E\2\2\u0182\u0183\7C\2"+
		"\2\u0183\u0184\7\\\2\2\u0184x\3\2\2\2\u0185\u0186\7K\2\2\u0186\u0187\7"+
		"O\2\2\u0187\u0188\7R\2\2\u0188\u0189\7N\2\2\u0189\u018a\7K\2\2\u018a\u018b"+
		"\7E\2\2\u018b\u018c\7K\2\2\u018c\u018d\7V\2\2\u018dz\3\2\2\2\u018e\u018f"+
		"\7K\2\2\u018f\u0190\7P\2\2\u0190\u0191\7V\2\2\u0191\u0192\7T\2\2\u0192"+
		"\u0193\7G\2\2\u0193\u0194\7T\2\2\u0194\u0195\7W\2\2\u0195\u0196\7R\2\2"+
		"\u0196\u0197\7G\2\2\u0197|\3\2\2\2\u0198\u0199\7H\2\2\u0199\u019a\7W\2"+
		"\2\u019a\u019b\7P\2\2\u019b\u019c\7E\2\2\u019c\u019d\7V\2\2\u019d\u019e"+
		"\7K\2\2\u019e\u019f\7G\2\2\u019f~\3\2\2\2\u01a0\u01a1\7\60\2\2\u01a1\u01a2"+
		"\7\60\2\2\u01a2\u01a3\7\60\2\2\u01a3\u01a7\3\2\2\2\u01a4\u01a6\n\6\2\2"+
		"\u01a5\u01a4\3\2\2\2\u01a6\u01a9\3\2\2\2\u01a7\u01a5\3\2\2\2\u01a7\u01a8"+
		"\3\2\2\2\u01a8\u01aa\3\2\2\2\u01a9\u01a7\3\2\2\2\u01aa\u01ab\b@\2\2\u01ab"+
		"\u0080\3\2\2\2\u01ac\u01ad\t\7\2\2\u01ad\u01ae\3\2\2\2\u01ae\u01af\bA"+
		"\2\2\u01af\u0082\3\2\2\2\u01b0\u01b7\5\3\2\2\u01b1\u01b7\5\5\3\2\u01b2"+
		"\u01b7\5\7\4\2\u01b3\u01b7\5\t\5\2\u01b4\u01b7\5\13\6\2\u01b5\u01b7\5"+
		"\r\7\2\u01b6\u01b0\3\2\2\2\u01b6\u01b1\3\2\2\2\u01b6\u01b2\3\2\2\2\u01b6"+
		"\u01b3\3\2\2\2\u01b6\u01b4\3\2\2\2\u01b6\u01b5\3\2\2\2\u01b7\u0084\3\2"+
		"\2\2\u01b8\u01bd\5\27\f\2\u01b9\u01bc\5\27\f\2\u01ba\u01bc\5\31\r\2\u01bb"+
		"\u01b9\3\2\2\2\u01bb\u01ba\3\2\2\2\u01bc\u01bf\3\2\2\2\u01bd\u01bb\3\2"+
		"\2\2\u01bd\u01be\3\2\2\2\u01be\u0086\3\2\2\2\u01bf\u01bd\3\2\2\2\u01c0"+
		"\u01c6\7$\2\2\u01c1\u01c5\n\b\2\2\u01c2\u01c3\7$\2\2\u01c3\u01c5\7$\2"+
		"\2\u01c4\u01c1\3\2\2\2\u01c4\u01c2\3\2\2\2\u01c5\u01c8\3\2\2\2\u01c6\u01c4"+
		"\3\2\2\2\u01c6\u01c7\3\2\2\2\u01c7\u01c9\3\2\2\2\u01c8\u01c6\3\2\2\2\u01c9"+
		"\u01ca\7$\2\2\u01ca\u0088\3\2\2\2\u01cb\u01cc\t\t\2\2\u01cc\u01cd\3\2"+
		"\2\2\u01cd\u01ce\bE\2\2\u01ce\u008a\3\2\2\2\u01cf\u01d0\13\2\2\2\u01d0"+
		"\u008c\3\2\2\2\16\2\u00c4\u00cd\u00d3\u00d7\u00e1\u01a7\u01b6\u01bb\u01bd"+
		"\u01c4\u01c6\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}