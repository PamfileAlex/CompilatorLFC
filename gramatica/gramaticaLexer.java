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
		INTREG=1, REAL=2, RETURN=3, SAU=4, SI=5, NU=6, EGAL=7, DIFERIT=8, MARE=9, 
		MIC=10, MARE_EGAL=11, MIC_EGAL=12, PLUS=13, MINUS=14, INMULTIRE=15, IMPARTIRE=16, 
		PLUS_ATR=17, INCREMENTARE=18, MINUS_ATR=19, DECREMENTARE=20, INMULTIRE_ATR=21, 
		IMPARITRE_ATR=22, PROCENT=23, PUTERE=24, CITIRE=25, SCRIERE=26, AMPERSAND=27, 
		DIEZ=28, PARANTEZA_D=29, PARANTEZA_I=30, ACOLADA_D=31, ACOLADA_I=32, DOUA_PUNCTE=33, 
		PUNCT=34, ATRIBUIRE=35, VIRGULA=36, PUNCT_VIRGULA=37, DACA=38, ALTFEL=39, 
		PENTRU=40, CAT_TIMP=41, EXECUTA=42, PANA_CAND=43, SELECTARE=44, CAZ=45, 
		INTRERUPE=46, FUNCTIE=47, COMENTARIU=48, SPATIU=49, TIP_DATA=50, VARIABILA=51, 
		STRING=52, SPACE=53, OTHER=54;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"TIP_INT", "TIP_REAL", "TIP_CARACTER", "TIP_SIR", "TIP_VID", "LITERA_MICA", 
			"LITERA_MARE", "LITERA", "CIFRA", "CIFRA_NENULA", "SEMN", "INTREG", "REAL", 
			"RETURN", "SAU", "SI", "NU", "EGAL", "DIFERIT", "MARE", "MIC", "MARE_EGAL", 
			"MIC_EGAL", "PLUS", "MINUS", "INMULTIRE", "IMPARTIRE", "PLUS_ATR", "INCREMENTARE", 
			"MINUS_ATR", "DECREMENTARE", "INMULTIRE_ATR", "IMPARITRE_ATR", "PROCENT", 
			"PUTERE", "CITIRE", "SCRIERE", "AMPERSAND", "DIEZ", "PARANTEZA_D", "PARANTEZA_I", 
			"ACOLADA_D", "ACOLADA_I", "DOUA_PUNCTE", "PUNCT", "ATRIBUIRE", "VIRGULA", 
			"PUNCT_VIRGULA", "DACA", "ALTFEL", "PENTRU", "CAT_TIMP", "EXECUTA", "PANA_CAND", 
			"SELECTARE", "CAZ", "INTRERUPE", "FUNCTIE", "COMENTARIU", "SPATIU", "TIP_DATA", 
			"VARIABILA", "STRING", "SPACE", "OTHER"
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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\28\u01ac\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4"+
		",\t,\4-\t-\4.\t.\4/\t/\4\60\t\60\4\61\t\61\4\62\t\62\4\63\t\63\4\64\t"+
		"\64\4\65\t\65\4\66\t\66\4\67\t\67\48\t8\49\t9\4:\t:\4;\t;\4<\t<\4=\t="+
		"\4>\t>\4?\t?\4@\t@\4A\tA\4B\tB\3\2\3\2\3\2\3\2\3\2\3\2\3\2\3\3\3\3\3\3"+
		"\3\3\3\3\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3\5\3\6\3"+
		"\6\3\6\3\6\3\7\3\7\3\b\3\b\3\t\3\t\5\t\u00aa\n\t\3\n\3\n\3\13\3\13\3\f"+
		"\3\f\3\r\5\r\u00b3\n\r\3\r\3\r\7\r\u00b7\n\r\f\r\16\r\u00ba\13\r\3\r\5"+
		"\r\u00bd\n\r\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\5\16\u00c7\n\16\3"+
		"\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\17\3\20\3\20\3\20\3"+
		"\21\3\21\3\21\3\22\3\22\3\22\3\23\3\23\3\23\3\24\3\24\3\24\3\25\3\25\3"+
		"\26\3\26\3\27\3\27\3\27\3\30\3\30\3\30\3\31\3\31\3\32\3\32\3\33\3\33\3"+
		"\34\3\34\3\35\3\35\3\35\3\36\3\36\3\36\3\37\3\37\3\37\3 \3 \3 \3!\3!\3"+
		"!\3\"\3\"\3\"\3#\3#\3$\3$\3%\3%\3%\3%\3%\3%\3%\3%\3&\3&\3&\3&\3&\3&\3"+
		"\'\3\'\3(\3(\3)\3)\3*\3*\3+\3+\3,\3,\3-\3-\3.\3.\3/\3/\3\60\3\60\3\61"+
		"\3\61\3\62\3\62\3\62\3\62\3\62\3\63\3\63\3\63\3\63\3\63\3\63\3\63\3\64"+
		"\3\64\3\64\3\64\3\64\3\64\3\64\3\65\3\65\3\65\3\65\3\65\3\65\3\65\3\65"+
		"\3\65\3\66\3\66\3\66\3\66\3\66\3\66\3\66\3\66\3\67\3\67\3\67\3\67\3\67"+
		"\3\67\3\67\3\67\3\67\3\67\38\38\38\38\38\38\38\38\38\38\39\39\39\39\3"+
		":\3:\3:\3:\3:\3:\3:\3:\3:\3:\3;\3;\3;\3;\3;\3;\3;\3;\3<\3<\3<\3<\3<\7"+
		"<\u0182\n<\f<\16<\u0185\13<\3<\3<\3=\3=\3=\3=\3>\3>\3>\3>\3>\5>\u0192"+
		"\n>\3?\3?\3?\7?\u0197\n?\f?\16?\u019a\13?\3@\3@\3@\3@\7@\u01a0\n@\f@\16"+
		"@\u01a3\13@\3@\3@\3A\3A\3A\3A\3B\3B\2\2C\3\2\5\2\7\2\t\2\13\2\r\2\17\2"+
		"\21\2\23\2\25\2\27\2\31\3\33\4\35\5\37\6!\7#\b%\t\'\n)\13+\f-\r/\16\61"+
		"\17\63\20\65\21\67\229\23;\24=\25?\26A\27C\30E\31G\32I\33K\34M\35O\36"+
		"Q\37S U!W\"Y#[$]%_&a\'c(e)g*i+k,m-o.q/s\60u\61w\62y\63{\64}\65\177\66"+
		"\u0081\67\u00838\3\2\13\3\2c|\3\2C\\\3\2\62;\3\2\63;\4\2--//\4\2\f\f\17"+
		"\17\4\2\13\f\"\"\5\2\f\f\17\17$$\5\2\13\f\17\17\"\"\2\u01ae\2\31\3\2\2"+
		"\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2\2\2\2!\3\2\2\2\2#\3\2\2\2\2%\3\2"+
		"\2\2\2\'\3\2\2\2\2)\3\2\2\2\2+\3\2\2\2\2-\3\2\2\2\2/\3\2\2\2\2\61\3\2"+
		"\2\2\2\63\3\2\2\2\2\65\3\2\2\2\2\67\3\2\2\2\29\3\2\2\2\2;\3\2\2\2\2=\3"+
		"\2\2\2\2?\3\2\2\2\2A\3\2\2\2\2C\3\2\2\2\2E\3\2\2\2\2G\3\2\2\2\2I\3\2\2"+
		"\2\2K\3\2\2\2\2M\3\2\2\2\2O\3\2\2\2\2Q\3\2\2\2\2S\3\2\2\2\2U\3\2\2\2\2"+
		"W\3\2\2\2\2Y\3\2\2\2\2[\3\2\2\2\2]\3\2\2\2\2_\3\2\2\2\2a\3\2\2\2\2c\3"+
		"\2\2\2\2e\3\2\2\2\2g\3\2\2\2\2i\3\2\2\2\2k\3\2\2\2\2m\3\2\2\2\2o\3\2\2"+
		"\2\2q\3\2\2\2\2s\3\2\2\2\2u\3\2\2\2\2w\3\2\2\2\2y\3\2\2\2\2{\3\2\2\2\2"+
		"}\3\2\2\2\2\177\3\2\2\2\2\u0081\3\2\2\2\2\u0083\3\2\2\2\3\u0085\3\2\2"+
		"\2\5\u008c\3\2\2\2\7\u0091\3\2\2\2\t\u009b\3\2\2\2\13\u009f\3\2\2\2\r"+
		"\u00a3\3\2\2\2\17\u00a5\3\2\2\2\21\u00a9\3\2\2\2\23\u00ab\3\2\2\2\25\u00ad"+
		"\3\2\2\2\27\u00af\3\2\2\2\31\u00bc\3\2\2\2\33\u00be\3\2\2\2\35\u00c8\3"+
		"\2\2\2\37\u00d3\3\2\2\2!\u00d6\3\2\2\2#\u00d9\3\2\2\2%\u00dc\3\2\2\2\'"+
		"\u00df\3\2\2\2)\u00e2\3\2\2\2+\u00e4\3\2\2\2-\u00e6\3\2\2\2/\u00e9\3\2"+
		"\2\2\61\u00ec\3\2\2\2\63\u00ee\3\2\2\2\65\u00f0\3\2\2\2\67\u00f2\3\2\2"+
		"\29\u00f4\3\2\2\2;\u00f7\3\2\2\2=\u00fa\3\2\2\2?\u00fd\3\2\2\2A\u0100"+
		"\3\2\2\2C\u0103\3\2\2\2E\u0106\3\2\2\2G\u0108\3\2\2\2I\u010a\3\2\2\2K"+
		"\u0112\3\2\2\2M\u0118\3\2\2\2O\u011a\3\2\2\2Q\u011c\3\2\2\2S\u011e\3\2"+
		"\2\2U\u0120\3\2\2\2W\u0122\3\2\2\2Y\u0124\3\2\2\2[\u0126\3\2\2\2]\u0128"+
		"\3\2\2\2_\u012a\3\2\2\2a\u012c\3\2\2\2c\u012e\3\2\2\2e\u0133\3\2\2\2g"+
		"\u013a\3\2\2\2i\u0141\3\2\2\2k\u014a\3\2\2\2m\u0152\3\2\2\2o\u015c\3\2"+
		"\2\2q\u0166\3\2\2\2s\u016a\3\2\2\2u\u0174\3\2\2\2w\u017c\3\2\2\2y\u0188"+
		"\3\2\2\2{\u0191\3\2\2\2}\u0193\3\2\2\2\177\u019b\3\2\2\2\u0081\u01a6\3"+
		"\2\2\2\u0083\u01aa\3\2\2\2\u0085\u0086\7k\2\2\u0086\u0087\7p\2\2\u0087"+
		"\u0088\7v\2\2\u0088\u0089\7t\2\2\u0089\u008a\7g\2\2\u008a\u008b\7i\2\2"+
		"\u008b\4\3\2\2\2\u008c\u008d\7t\2\2\u008d\u008e\7g\2\2\u008e\u008f\7c"+
		"\2\2\u008f\u0090\7n\2\2\u0090\6\3\2\2\2\u0091\u0092\7e\2\2\u0092\u0093"+
		"\7j\2\2\u0093\u0094\7c\2\2\u0094\u0095\7t\2\2\u0095\u0096\7c\2\2\u0096"+
		"\u0097\7e\2\2\u0097\u0098\7v\2\2\u0098\u0099\7g\2\2\u0099\u009a\7t\2\2"+
		"\u009a\b\3\2\2\2\u009b\u009c\7u\2\2\u009c\u009d\7k\2\2\u009d\u009e\7t"+
		"\2\2\u009e\n\3\2\2\2\u009f\u00a0\7x\2\2\u00a0\u00a1\7k\2\2\u00a1\u00a2"+
		"\7f\2\2\u00a2\f\3\2\2\2\u00a3\u00a4\t\2\2\2\u00a4\16\3\2\2\2\u00a5\u00a6"+
		"\t\3\2\2\u00a6\20\3\2\2\2\u00a7\u00aa\5\r\7\2\u00a8\u00aa\5\17\b\2\u00a9"+
		"\u00a7\3\2\2\2\u00a9\u00a8\3\2\2\2\u00aa\22\3\2\2\2\u00ab\u00ac\t\4\2"+
		"\2\u00ac\24\3\2\2\2\u00ad\u00ae\t\5\2\2\u00ae\26\3\2\2\2\u00af\u00b0\t"+
		"\6\2\2\u00b0\30\3\2\2\2\u00b1\u00b3\5\27\f\2\u00b2\u00b1\3\2\2\2\u00b2"+
		"\u00b3\3\2\2\2\u00b3\u00b4\3\2\2\2\u00b4\u00b8\5\25\13\2\u00b5\u00b7\5"+
		"\23\n\2\u00b6\u00b5\3\2\2\2\u00b7\u00ba\3\2\2\2\u00b8\u00b6\3\2\2\2\u00b8"+
		"\u00b9\3\2\2\2\u00b9\u00bd\3\2\2\2\u00ba\u00b8\3\2\2\2\u00bb\u00bd\7\62"+
		"\2\2\u00bc\u00b2\3\2\2\2\u00bc\u00bb\3\2\2\2\u00bd\32\3\2\2\2\u00be\u00bf"+
		"\5\31\r\2\u00bf\u00c0\5[.\2\u00c0\u00c6\5\23\n\2\u00c1\u00c2\7g\2\2\u00c2"+
		"\u00c3\5\27\f\2\u00c3\u00c4\5\25\13\2\u00c4\u00c5\5\23\n\2\u00c5\u00c7"+
		"\3\2\2\2\u00c6\u00c1\3\2\2\2\u00c6\u00c7\3\2\2\2\u00c7\34\3\2\2\2\u00c8"+
		"\u00c9\7t\2\2\u00c9\u00ca\7g\2\2\u00ca\u00cb\7v\2\2\u00cb\u00cc\7w\2\2"+
		"\u00cc\u00cd\7t\2\2\u00cd\u00ce\7p\2\2\u00ce\u00cf\7g\2\2\u00cf\u00d0"+
		"\7c\2\2\u00d0\u00d1\7|\2\2\u00d1\u00d2\7c\2\2\u00d2\36\3\2\2\2\u00d3\u00d4"+
		"\7~\2\2\u00d4\u00d5\7~\2\2\u00d5 \3\2\2\2\u00d6\u00d7\7(\2\2\u00d7\u00d8"+
		"\7(\2\2\u00d8\"\3\2\2\2\u00d9\u00da\7P\2\2\u00da\u00db\7W\2\2\u00db$\3"+
		"\2\2\2\u00dc\u00dd\7?\2\2\u00dd\u00de\7?\2\2\u00de&\3\2\2\2\u00df\u00e0"+
		"\7#\2\2\u00e0\u00e1\7?\2\2\u00e1(\3\2\2\2\u00e2\u00e3\7@\2\2\u00e3*\3"+
		"\2\2\2\u00e4\u00e5\7>\2\2\u00e5,\3\2\2\2\u00e6\u00e7\7@\2\2\u00e7\u00e8"+
		"\7?\2\2\u00e8.\3\2\2\2\u00e9\u00ea\7>\2\2\u00ea\u00eb\7?\2\2\u00eb\60"+
		"\3\2\2\2\u00ec\u00ed\7-\2\2\u00ed\62\3\2\2\2\u00ee\u00ef\7/\2\2\u00ef"+
		"\64\3\2\2\2\u00f0\u00f1\7,\2\2\u00f1\66\3\2\2\2\u00f2\u00f3\7\61\2\2\u00f3"+
		"8\3\2\2\2\u00f4\u00f5\7-\2\2\u00f5\u00f6\7?\2\2\u00f6:\3\2\2\2\u00f7\u00f8"+
		"\7-\2\2\u00f8\u00f9\7-\2\2\u00f9<\3\2\2\2\u00fa\u00fb\7/\2\2\u00fb\u00fc"+
		"\7?\2\2\u00fc>\3\2\2\2\u00fd\u00fe\7/\2\2\u00fe\u00ff\7/\2\2\u00ff@\3"+
		"\2\2\2\u0100\u0101\7,\2\2\u0101\u0102\7?\2\2\u0102B\3\2\2\2\u0103\u0104"+
		"\7\61\2\2\u0104\u0105\7?\2\2\u0105D\3\2\2\2\u0106\u0107\7\'\2\2\u0107"+
		"F\3\2\2\2\u0108\u0109\7`\2\2\u0109H\3\2\2\2\u010a\u010b\7E\2\2\u010b\u010c"+
		"\7K\2\2\u010c\u010d\7V\2\2\u010d\u010e\7G\2\2\u010e\u010f\7U\2\2\u010f"+
		"\u0110\7V\2\2\u0110\u0111\7G\2\2\u0111J\3\2\2\2\u0112\u0113\7U\2\2\u0113"+
		"\u0114\7E\2\2\u0114\u0115\7T\2\2\u0115\u0116\7K\2\2\u0116\u0117\7G\2\2"+
		"\u0117L\3\2\2\2\u0118\u0119\7(\2\2\u0119N\3\2\2\2\u011a\u011b\7%\2\2\u011b"+
		"P\3\2\2\2\u011c\u011d\7*\2\2\u011dR\3\2\2\2\u011e\u011f\7+\2\2\u011fT"+
		"\3\2\2\2\u0120\u0121\7}\2\2\u0121V\3\2\2\2\u0122\u0123\7\177\2\2\u0123"+
		"X\3\2\2\2\u0124\u0125\7<\2\2\u0125Z\3\2\2\2\u0126\u0127\7\60\2\2\u0127"+
		"\\\3\2\2\2\u0128\u0129\7?\2\2\u0129^\3\2\2\2\u012a\u012b\7.\2\2\u012b"+
		"`\3\2\2\2\u012c\u012d\7=\2\2\u012db\3\2\2\2\u012e\u012f\7F\2\2\u012f\u0130"+
		"\7C\2\2\u0130\u0131\7E\2\2\u0131\u0132\7C\2\2\u0132d\3\2\2\2\u0133\u0134"+
		"\7C\2\2\u0134\u0135\7N\2\2\u0135\u0136\7V\2\2\u0136\u0137\7H\2\2\u0137"+
		"\u0138\7G\2\2\u0138\u0139\7N\2\2\u0139f\3\2\2\2\u013a\u013b\7R\2\2\u013b"+
		"\u013c\7G\2\2\u013c\u013d\7P\2\2\u013d\u013e\7V\2\2\u013e\u013f\7T\2\2"+
		"\u013f\u0140\7W\2\2\u0140h\3\2\2\2\u0141\u0142\7E\2\2\u0142\u0143\7C\2"+
		"\2\u0143\u0144\7V\2\2\u0144\u0145\7a\2\2\u0145\u0146\7V\2\2\u0146\u0147"+
		"\7K\2\2\u0147\u0148\7O\2\2\u0148\u0149\7R\2\2\u0149j\3\2\2\2\u014a\u014b"+
		"\7G\2\2\u014b\u014c\7Z\2\2\u014c\u014d\7G\2\2\u014d\u014e\7E\2\2\u014e"+
		"\u014f\7W\2\2\u014f\u0150\7V\2\2\u0150\u0151\7C\2\2\u0151l\3\2\2\2\u0152"+
		"\u0153\7R\2\2\u0153\u0154\7C\2\2\u0154\u0155\7P\2\2\u0155\u0156\7C\2\2"+
		"\u0156\u0157\7a\2\2\u0157\u0158\7E\2\2\u0158\u0159\7C\2\2\u0159\u015a"+
		"\7P\2\2\u015a\u015b\7F\2\2\u015bn\3\2\2\2\u015c\u015d\7U\2\2\u015d\u015e"+
		"\7G\2\2\u015e\u015f\7N\2\2\u015f\u0160\7G\2\2\u0160\u0161\7E\2\2\u0161"+
		"\u0162\7V\2\2\u0162\u0163\7C\2\2\u0163\u0164\7T\2\2\u0164\u0165\7G\2\2"+
		"\u0165p\3\2\2\2\u0166\u0167\7E\2\2\u0167\u0168\7C\2\2\u0168\u0169\7\\"+
		"\2\2\u0169r\3\2\2\2\u016a\u016b\7K\2\2\u016b\u016c\7P\2\2\u016c\u016d"+
		"\7V\2\2\u016d\u016e\7T\2\2\u016e\u016f\7G\2\2\u016f\u0170\7T\2\2\u0170"+
		"\u0171\7W\2\2\u0171\u0172\7R\2\2\u0172\u0173\7G\2\2\u0173t\3\2\2\2\u0174"+
		"\u0175\7H\2\2\u0175\u0176\7W\2\2\u0176\u0177\7P\2\2\u0177\u0178\7E\2\2"+
		"\u0178\u0179\7V\2\2\u0179\u017a\7K\2\2\u017a\u017b\7G\2\2\u017bv\3\2\2"+
		"\2\u017c\u017d\7\60\2\2\u017d\u017e\7\60\2\2\u017e\u017f\7\60\2\2\u017f"+
		"\u0183\3\2\2\2\u0180\u0182\n\7\2\2\u0181\u0180\3\2\2\2\u0182\u0185\3\2"+
		"\2\2\u0183\u0181\3\2\2\2\u0183\u0184\3\2\2\2\u0184\u0186\3\2\2\2\u0185"+
		"\u0183\3\2\2\2\u0186\u0187\b<\2\2\u0187x\3\2\2\2\u0188\u0189\t\b\2\2\u0189"+
		"\u018a\3\2\2\2\u018a\u018b\b=\2\2\u018bz\3\2\2\2\u018c\u0192\5\3\2\2\u018d"+
		"\u0192\5\5\3\2\u018e\u0192\5\7\4\2\u018f\u0192\5\t\5\2\u0190\u0192\5\13"+
		"\6\2\u0191\u018c\3\2\2\2\u0191\u018d\3\2\2\2\u0191\u018e\3\2\2\2\u0191"+
		"\u018f\3\2\2\2\u0191\u0190\3\2\2\2\u0192|\3\2\2\2\u0193\u0198\5\21\t\2"+
		"\u0194\u0197\5\21\t\2\u0195\u0197\5\23\n\2\u0196\u0194\3\2\2\2\u0196\u0195"+
		"\3\2\2\2\u0197\u019a\3\2\2\2\u0198\u0196\3\2\2\2\u0198\u0199\3\2\2\2\u0199"+
		"~\3\2\2\2\u019a\u0198\3\2\2\2\u019b\u01a1\7$\2\2\u019c\u01a0\n\t\2\2\u019d"+
		"\u019e\7$\2\2\u019e\u01a0\7$\2\2\u019f\u019c\3\2\2\2\u019f\u019d\3\2\2"+
		"\2\u01a0\u01a3\3\2\2\2\u01a1\u019f\3\2\2\2\u01a1\u01a2\3\2\2\2\u01a2\u01a4"+
		"\3\2\2\2\u01a3\u01a1\3\2\2\2\u01a4\u01a5\7$\2\2\u01a5\u0080\3\2\2\2\u01a6"+
		"\u01a7\t\n\2\2\u01a7\u01a8\3\2\2\2\u01a8\u01a9\bA\2\2\u01a9\u0082\3\2"+
		"\2\2\u01aa\u01ab\13\2\2\2\u01ab\u0084\3\2\2\2\16\2\u00a9\u00b2\u00b8\u00bc"+
		"\u00c6\u0183\u0191\u0196\u0198\u019f\u01a1\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}