// Generated from gramatica.g4 by ANTLR 4.7.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link gramaticaParser}.
 */
public interface gramaticaListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link gramaticaParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(gramaticaParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link gramaticaParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(gramaticaParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link gramaticaParser#linie}.
	 * @param ctx the parse tree
	 */
	void enterLinie(gramaticaParser.LinieContext ctx);
	/**
	 * Exit a parse tree produced by {@link gramaticaParser#linie}.
	 * @param ctx the parse tree
	 */
	void exitLinie(gramaticaParser.LinieContext ctx);
}