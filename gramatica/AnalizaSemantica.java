// Generated from gramatica.g4 by ANTLR 4.9

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLSyntaxErrorException;
import java.util.HashMap;
import java.util.Stack;

import org.antlr.runtime.tree.ParseTree;
import org.antlr.runtime.tree.Tree;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * This class provides an empty implementation of {@link gramaticaListener},
 * which can be extended to create a listener which only needs to handle a
 * subset of the available methods.
 */

public class AnalizaSemantica implements gramaticaListener {
	FileWriter fileWriter;
	int counter = 1;
	boolean error = false;
	int counterLoop = 0;
	int counterElse = 0;
	int counterEndIf = 0;
	int counterSwitch = 0;
	int counterCase = 0;
	Stack<Integer> stackIf = new Stack<>();
	Stack<Integer> stackLoop = new Stack<>();
	Stack<Integer> stackElse = new Stack<>();
	Stack<Integer> stackSwitch = new Stack<>();
	HashMap<String, Variabila> variabile = new HashMap<>();
	HashMap<String, FuncParams<String, Boolean>> functii = new HashMap<>();

	public String getTipAtom(gramaticaParser.AtomContext ctx) {
		if (ctx.INTREG() != null) {
			return "intreg";
		} else if (ctx.REAL() != null) {
			return "real";
		} else if (ctx.CARACTER() != null) {
			return "character";
		} else if (ctx.folosireVariabila() != null) {
			if (variabile.get(ctx.folosireVariabila().VARIABILA().toString()) != null) {
				return variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getTip();
			}
		} else if (ctx.apelareFunctie() != null) {
			return functii.get(ctx.apelareFunctie().VARIABILA().toString()).funcType;
		}
		return "invalid";
	}

	public void printMipsConditieRecursiv(gramaticaParser.ExprContext ctx, String label) {

		if (ctx != null) {

			if (ctx.SI() == null && ctx.SAU() == null) {

				printMipsExpresie(ctx, label);
			} else {
				printMipsConditieRecursiv(ctx.expr(0), label);
				printMipsConditieRecursiv(ctx.expr(1), label);
			}
		}
	}

	public void printMipsCommand(String comanda, int firstParameter, String secondParameter, String thirdParameter) {
		try {
			fileWriter.write(String.format("\t%s %s, %s, %s\n", comanda, getMipsVariable(firstParameter),
					secondParameter, thirdParameter));
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public void printMipsCommand(String comanda, String firstParameter, String secondParameter, String thirdParameter) {
		try {
			fileWriter.write(
					String.format("\t%s %s, %s, %s\n", comanda, firstParameter, secondParameter, thirdParameter));
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public void printMipsCommand(String comanda, String firstParameter, String secondParameter) {
		try {
			fileWriter.write(String.format("\t%s %s, %s\n", comanda, firstParameter, secondParameter));
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public void printMipsExpresie(gramaticaParser.ExprContext ctx, String label) {
		String comanda = "beq";
		String lhs = "";
		String rhs = "";

		if (ctx.atom(0) != null) {
			if (ctx.atom(0).folosireVariabila() != null) {
				if (variabile.get(ctx.atom(0).folosireVariabila().VARIABILA().toString()) != null) {
					lhs = getMipsVariable(
							variabile.get(ctx.atom(0).folosireVariabila().VARIABILA().toString()).getIndex());
				}
			} else {

				lhs = ctx.atom(0).INTREG().toString();
			}
		}

		if (ctx.atom(1) != null) {
			if (ctx.atom(1).folosireVariabila() != null) {
				if (variabile.get(ctx.atom(0).folosireVariabila().VARIABILA().toString()) != null) {
					rhs = getMipsVariable(
							variabile.get(ctx.atom(1).folosireVariabila().VARIABILA().toString()).getIndex());
				}
			} else {
				rhs = ctx.atom(1).INTREG().toString();
			}
		}

		if (ctx.EGAL() != null) {

			printMipsCommand("beq", counter, lhs, rhs);

		}

		if (ctx.MIC() != null) {

			printMipsCommand("slt", counter, lhs, rhs);
		} else if (ctx.MARE() != null) {

			printMipsCommand("slt", counter, rhs, lhs);
		} else if (ctx.MIC_EGAL() != null) {
			printMipsCommand("slt", counter, rhs, lhs);
			comanda = "bne";
		} else if (ctx.MARE_EGAL() != null) {
			printMipsCommand("slt", counter, lhs, rhs);
			comanda = "bne";
		}
		if (!(getTipRecursiv(ctx).equals("intreg") || getTipRecursiv(ctx).equals("real")))
			printMipsCommand(comanda, counter, "0", label);
		else {

		}
	}

	public void printMipsAtribuire(int index, gramaticaParser.ExprContext ctx) {
		try {
			if (ctx.atom() != null) {
				if (ctx.atom(0).INTREG() != null || ctx.atom(0).CARACTER() != null) {
					fileWriter.write(String.format("\taddi %s, $0, %d\n", getMipsVariable(index),
							(int) getValoareRecursiv(ctx)));
				}
				if (ctx.atom(0).REAL() != null) {
					double d = getValoareRecursiv(ctx);
					float f = (float) d;

					boolean lossless = d == f;
					if (lossless) {
						fileWriter.write(String.format("\taddi %s, $0, %s\n", getMipsVariable(index),
								"0x" + Integer.toHexString(Float.floatToIntBits(f)).toUpperCase()));
					} else {
						fileWriter.write(String.format("\taddi %s, $0, %s\n", getMipsVariable(index),
								"0x" + Long.toHexString(Double.doubleToRawLongBits(d))));
					}
				}
				if (ctx.atom(0).apelareFunctie() != null) {
					printMipsCommand("move", "$s1", "$v0");
				}
			}
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public String getMipsVariable(int index) {
		return String.format("$%d", index);
	}

	public double getValoareRecursiv(gramaticaParser.ExprContext ctx) {
		if (ctx.atom().size() == 1) {
			if (ctx.atom(0).expr() != null) {
				return getValoareRecursiv(ctx.atom(0).expr());
			}
			if (ctx.atom(0).INTREG() != null) {
				return Integer.valueOf(ctx.atom(0).INTREG().toString());
			}
			if (ctx.atom(0).CARACTER() != null) {
				return Integer.valueOf(ctx.atom(0).CARACTER().toString().charAt(1));
			}
			if (ctx.atom(0).REAL() != null) {
				return Double.valueOf(ctx.atom(0).REAL().toString());
			}
		}
		if (ctx.expr().size() == 2) {
			double valoare1 = getValoareRecursiv(ctx.expr(0));
			double valoare2 = getValoareRecursiv(ctx.expr(1));
			if (ctx.PLUS() != null) {
				return valoare1 + valoare2;
			}
			if (ctx.MINUS() != null) {
				return valoare1 - valoare2;
			}
			if (ctx.INMULTIRE() != null) {
				return valoare1 * valoare2;
			}
			if (ctx.IMPARTIRE() != null) {
				return valoare1 / valoare2;
			}
			if (ctx.PROCENT() != null) {
				return valoare1 % valoare2;
			}
		}
		return 0;
	}

	public String getTipRecursiv(gramaticaParser.ExprContext ctx) {

		if (ctx.atom().size() == 1) {
			if (ctx.atom(0).expr() != null) {
				return getTipRecursiv(ctx.atom(0).expr());
			}
			return getTipAtom(ctx.atom(0));
		}
		if (ctx.expr().size() == 2) {
			String tip1 = getTipRecursiv(ctx.expr(0));
			String tip2 = getTipRecursiv(ctx.expr(1));
			if (tip1.equals(tip2)) {
				return tip1;
			}
			if ((tip1.equals("intreg") && tip2.equals("real")) || (tip1.equals("real") && tip2.equals("intreg"))) {
				return "real";
			}
		}
		return "invalid";
	}

	public boolean checkMatchingType(String tip1, String tip2) {
		return tip1.equals(tip2) || (tip2.equals("intreg") && tip1.equals("real"))
				|| (tip2.equals("real") && tip1.equals("intreg"));
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterDeclarareVariabila(gramaticaParser.DeclarareVariabilaContext ctx) {
		String variableType = ctx.TIP_DATA().toString();
		if (ctx.expr() != null) {
			gramaticaParser.ExprContext expr = ctx.expr();
			String tip = getTipRecursiv(expr);
			if (checkMatchingType(tip, variableType)) {
				if (ctx.expr().atom(0).apelareFunctie() == null) {
					if (!(ctx.getParent() instanceof gramaticaParser.Pentru_initializariContext)) {
						printMipsAtribuire(counter, ctx.expr());
					}

				}

				if (!(ctx.getParent() instanceof gramaticaParser.Pentru_initializariContext)) {
					if (variabile.get(ctx.VARIABILA().toString()) == null) {
						variabile.put(ctx.VARIABILA().toString(), new Variabila(variableType, counter++));

						// System.out.println(counter);
					} else {
						System.err.println("Variabila deja declarata");
						error = true;
					}
				}
			} else {
				System.err.println("Tip invalid.");
				error = true;
			}
		} else {

			if (!(ctx.getParent() instanceof gramaticaParser.Pentru_initializariContext)) {
				variabile.put(ctx.VARIABILA().toString(), new Variabila(variableType, counter++));

			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitDeclarareVariabila(gramaticaParser.DeclarareVariabilaContext ctx) {
		if (ctx.expr() != null && ctx.expr().atom(0) != null && ctx.expr().atom(0).apelareFunctie() != null) {
			printMipsAtribuire(counter, ctx.expr());
		}

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterDeclarareFunctie(gramaticaParser.DeclarareFunctieContext ctx) {
		boolean isRef = false;
		if (ctx.AMPERSAND() != null) {
			isRef = true;
		}
		if (ctx.VARIABILA().size() == 2) {
			functii.put(ctx.VARIABILA(0).toString(),
					new FuncParams(ctx.TIP_DATA(1).toString(), ctx.TIP_DATA(0).toString(), false, isRef));
			variabile.put(ctx.VARIABILA(1).toString(), new Variabila(ctx.TIP_DATA(0).toString(), counter++));
		} else {
			functii.put(ctx.VARIABILA(0).toString(), new FuncParams(ctx.TIP_DATA(0).toString(), "vid", false, isRef));
		}
		try {
			fileWriter.write(String.format("\n%s:\n", ctx.VARIABILA(0).toString()));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitDeclarareFunctie(gramaticaParser.DeclarareFunctieContext ctx) {
		if (!functii.get(ctx.VARIABILA(0).toString()).funcType.equals("vid")
				&& functii.get(ctx.VARIABILA(0).toString()).isReturning == false) {
			System.err.println("Trebuia sa returnezi o valoare");
			error = true;
		}
		if (ctx.VARIABILA().size() == 2) {
			variabile.remove(ctx.VARIABILA(1).toString());
		}
		if (!error) {
			try {
				if (ctx.VARIABILA(0).toString().equals("main")) {
					fileWriter.write("\tj exit\n");
				} else if (functii.get(ctx.VARIABILA(0).toString()).funcType.equals("vid")) {
					fileWriter.write("\tjr $ra\n");
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterApelareFunctie(gramaticaParser.ApelareFunctieContext ctx) {
		if (functii.get(ctx.VARIABILA().toString()) == null) {
			System.err.println("Functia nu a fost declarata");
			error = true;
		} else {
			String tipParam = functii.get(ctx.VARIABILA().toString()).paramType;
			if (!tipParam.equals("vid")) {
				if (ctx.expr() != null) {
					String tipDat = getTipRecursiv(ctx.expr());
					if (!checkMatchingType(tipParam, tipDat)) {
						System.err.println("Tipul valorii date nu este acelasi cu tipul parametrului");
						error = true;
					}
				} else {
					System.err.println("Functia necesita un parametru");
					error = true;
				}
			} else {
				if (ctx.expr() != null) {
					System.err.println("Functia nu are parametrii");
					error = true;
				}
			}
		}
		if (!error) {
			try {
				if (!functii.get(ctx.VARIABILA().toString()).paramType.equals("vid")) {
					printMipsCommand("move", "$a0", "$s0");
				}
				fileWriter.write("\tjal " + ctx.VARIABILA().toString() + "\n");
				if (functii.get(ctx.VARIABILA().toString()).paramByReference) {
					printMipsCommand("move", "$s0", "$a0");
				}
			} catch (IOException e) {

				e.printStackTrace();
			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitApelareFunctie(gramaticaParser.ApelareFunctieContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterParsare(gramaticaParser.ParsareContext ctx) {
		try {
			fileWriter = new FileWriter("fisier.MIPS");
			fileWriter.write("\t.globl main\n");
			fileWriter.write("\tj main\n\n");
			fileWriter.write("exit:\n");
			fileWriter.write("\tli $v0, 10\n");
			fileWriter.write("\tsyscall\n");
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitParsare(gramaticaParser.ParsareContext ctx) {
		if (functii.get("main") == null) {
			System.err.println("Nu exista functia main");
			error = true;
		}
		try {
			fileWriter.close();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterBloc(gramaticaParser.BlocContext ctx) {

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitBloc(gramaticaParser.BlocContext ctx) {
		for (gramaticaParser.LinieContext linie : ctx.linie()) {
			if (linie.declarareVariabila() != null) {
				variabile.remove(linie.declarareVariabila().VARIABILA().toString());
			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterLinie(gramaticaParser.LinieContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitLinie(gramaticaParser.LinieContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterAtribuire(gramaticaParser.AtribuireContext ctx) {
		String currentVariable = null;
		if (variabile.get(ctx.folosireVariabila().VARIABILA().toString()) != null) {
			currentVariable = variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getTip();
		}
		if (currentVariable != null) {
			if (ctx.expr() != null) {
				String tip = getTipRecursiv(ctx.expr());
				if (!checkMatchingType(currentVariable, tip)) {
					System.err.println("Tipul variabilei " + ctx.folosireVariabila().VARIABILA().toString()
							+ " este diferit fata de expresie.");
					error = true;
				} else {
					if (ctx.expr().atom(0) != null) {
						if (ctx.expr().atom(0).apelareFunctie() == null
								&& !(ctx.getParent() instanceof gramaticaParser.Pentru_operatiiContext)) {
							printMipsAtribuire(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex(),
									ctx.expr());
						}
					}
				}

			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitAtribuire(gramaticaParser.AtribuireContext ctx) {
		if (ctx.expr() != null) {
			if (ctx.expr().atom(0) != null) {
				if (ctx.expr().atom(0).apelareFunctie() != null) {
					printMipsAtribuire(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex(),
							ctx.expr());
				}
			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterDaca_parametrii(gramaticaParser.Daca_parametriiContext ctx) {
		++counterEndIf;
		stackIf.push(counterEndIf);
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */

	@Override
	public void exitDaca_parametrii(gramaticaParser.Daca_parametriiContext ctx) {
		try {
			fileWriter.write(String.format("EndIf%d:\n", stackIf.peek()));
		} catch (IOException e) {
			e.printStackTrace();
		}
		stackIf.pop();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	public void printLabelElse(int number) {
		try {
			fileWriter.write(String.format("Else%d:\n", number));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void enterBloc_conditie(gramaticaParser.Bloc_conditieContext ctx) {

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitBloc_conditie(gramaticaParser.Bloc_conditieContext ctx) {
		gramaticaParser.Daca_parametriiContext parent = (gramaticaParser.Daca_parametriiContext) ctx.getParent();
		if (parent.bloc_conditie(parent.ALTFEL().size()) == ctx) {
			return;
		}
		try {
			fileWriter.write(String.format("\tj EndIf%d\n", counterEndIf));
			printLabelElse(stackElse.peek());
			stackElse.pop();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterBloc_declaratii(gramaticaParser.Bloc_declaratiiContext ctx) {
		ParserRuleContext parent = ctx.getParent();
		if (parent instanceof gramaticaParser.Daca_parametriiContext) {
			// printLabelElse(counterElse - 1);
		} else if (parent instanceof gramaticaParser.Bloc_conditieContext) {
			gramaticaParser.Daca_parametriiContext parent2 = (gramaticaParser.Daca_parametriiContext) parent
					.getParent();
			if (parent2.bloc_conditie(parent2.ALTFEL().size()) != parent) {
				String label = String.format("Else%d", ++counterElse);
				stackElse.push(counterElse);
				printMipsConditieRecursiv(((gramaticaParser.Bloc_conditieContext) parent).expr(), label);
			}
			if (parent2.bloc_declaratii() == null) {
				if (parent2.bloc_conditie(parent2.ALTFEL().size()) == parent) {
					String label = String.format("EndIf%d", counterEndIf);
					printMipsConditieRecursiv(((gramaticaParser.Bloc_conditieContext) parent).expr(), label);
				}
			} else {
				if (parent2.bloc_conditie(parent2.ALTFEL().size()) == parent) {
					String label = String.format("Else%d", ++counterElse);
					stackElse.push(counterElse);
					printMipsConditieRecursiv(((gramaticaParser.Bloc_conditieContext) parent).expr(), label);
				}
			}
		}

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitBloc_declaratii(gramaticaParser.Bloc_declaratiiContext ctx) {

	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */

	public void printLabelLoop(int number) {
		try {
			fileWriter.write(String.format("L%d:\n", number));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void enterCat_timp_parametrii(gramaticaParser.Cat_timp_parametriiContext ctx) {
		printLabelLoop(++counterLoop);
		stackLoop.push(counterLoop);
		printMipsConditieRecursiv(ctx.expr(), String.format("endLoop%d", counterLoop));
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */

	@Override
	public void exitCat_timp_parametrii(gramaticaParser.Cat_timp_parametriiContext ctx) {
		try {
			fileWriter.write(String.format("\tj L%d\n", stackLoop.peek()));
		} catch (IOException e) {
			e.printStackTrace();
		}
		printEndLoop(stackLoop.peek());
		stackLoop.pop();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterExpr(gramaticaParser.ExprContext ctx) {
		if (ctx.SI() == null && ctx.SAU() == null) {
			if (ctx.expr().size() == 2) {
				String tip1 = getTipRecursiv(ctx.expr(0));
				String tip2 = getTipRecursiv(ctx.expr(1));
				if (!checkMatchingType(tip1, tip2)) {
					System.err.println("Expresia nu are acelasi tip pe ambele parti");
					error = true;
				}
			}
			if (ctx.atom().size() == 2) {
				String tip1 = getTipAtom(ctx.atom(0));
				String tip2 = getTipAtom(ctx.atom(1));
				if (!checkMatchingType(tip1, tip2)) {
					System.err.println("Expresia nu are acelasi tip pe ambele parti");
					error = true;
				}
			}
		}
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitExpr(gramaticaParser.ExprContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterAtom(gramaticaParser.AtomContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitAtom(gramaticaParser.AtomContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void enterEveryRule(ParserRuleContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void exitEveryRule(ParserRuleContext ctx) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void visitTerminal(TerminalNode node) {
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * The default implementation does nothing.
	 * </p>
	 */
	@Override
	public void visitErrorNode(ErrorNode node) {
	}

	@Override
	public void enterReturn_line(gramaticaParser.Return_lineContext ctx) {
		ParserRuleContext current = ctx;
		String tip = getTipRecursiv(ctx.expr());
		while (current.getParent() != null) {
			if (current instanceof gramaticaParser.DeclarareFunctieContext) {
				functii.get(
						((gramaticaParser.DeclarareFunctieContext) current).VARIABILA(0).toString()).isReturning = true;
				if (!functii.get(((gramaticaParser.DeclarareFunctieContext) current).VARIABILA(0).toString()).funcType
						.equals(tip)) {
					System.err.println("Tip returnat invalid");
					error = true;
				}
				break;
			}
			current = current.getParent();
		}
	}

	@Override
	public void exitReturn_line(gramaticaParser.Return_lineContext ctx) {
		try {
			printMipsCommand("move", "$v0", "$s1");
			fileWriter.write("\tjr $ra\n");
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

	@Override
	public void enterPentru_parametri(gramaticaParser.Pentru_parametriContext ctx) {

		for (gramaticaParser.Pentru_initializariContext cttx : ctx.pentru_initializari()) {

			if (cttx.declarareVariabila() != null) {

				variabile.put(cttx.declarareVariabila().VARIABILA().toString(),
						new Variabila(getTipRecursiv(cttx.declarareVariabila().expr()), counter));
				printMipsAtribuire(counter, cttx.declarareVariabila().expr());
				++counter;

			}

		}

		printLabelLoop(++counterLoop);
		stackLoop.push(counterLoop);
		printMipsConditieRecursiv(ctx.expr(0), String.format("endLoop%d", counterLoop));

		int sizeInitializari = ctx.pentru_initializari().size() - 1;
		int sizeOperatii = ctx.pentru_operatii().size() - 1;

		if (sizeInitializari >= 0 && ctx.pentru_initializari().get(sizeInitializari).VIRGULA() != null) {
			System.err.println("Exista virgula dupa ultima initializare din PENTRU (L" + counterLoop + ")!\n");
			error = true;

		}

		if (sizeOperatii >= 0 && ctx.pentru_operatii().get(sizeOperatii).VIRGULA() != null) {
			System.err.println("Exista virgula dupa ultima operatie din PENTRU (L" + counterLoop + ")!\n");
			error = true;

		}

	}

	@Override
	public void exitPentru_parametri(gramaticaParser.Pentru_parametriContext ctx) {

		try {

			for (gramaticaParser.Pentru_operatiiContext cttx : ctx.pentru_operatii()) {
				System.out.println("a");
				if (cttx.atribuire() != null) {

					printMipsAtribuire(
							variabile.get(cttx.incrementari_decrementari().folosireVariabila().VARIABILA().toString())
									.getIndex(),
							cttx.atribuire().expr());

				}

				if (cttx.incrementari_decrementari() != null) {
					printMipsIncrementariDecrementari(cttx.incrementari_decrementari());

				}

			}
			fileWriter.write(String.format("\tj L%d\n", stackLoop.peek()));

		} catch (IOException e) {
			e.printStackTrace();
		}
		printEndLoop(stackLoop.peek());
		stackLoop.pop();
		for (gramaticaParser.Pentru_initializariContext init : ctx.pentru_initializari()) {
			if (init.declarareVariabila() != null) {
				variabile.remove(init.declarareVariabila().VARIABILA().toString());
			}
		}
	}

	public void printEndLoop(int value) {
		try {
			fileWriter.write(String.format("endLoop%d:\n", stackLoop.peek()));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void enterPentru_initializari(gramaticaParser.Pentru_initializariContext ctx) {

	}

	@Override
	public void exitPentru_initializari(gramaticaParser.Pentru_initializariContext ctx) {
		// TODO Auto-generated method stub

	}

	public void printMipsIncrementariDecrementari(gramaticaParser.Incrementari_decrementariContext ctx) {

		if (variabile.containsKey(ctx.folosireVariabila().VARIABILA().toString())) {
			if (variabile.get(ctx.folosireVariabila().VARIABILA().toString()).equals("sir")) {
				System.err.println("Operatia nu poate fi realizata pe un sir");
				error = true;
			}
			if (ctx.INCREMENTARE() != null) {
				try {
					fileWriter.write("\taddi "
							+ getMipsVariable(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex())
							+ ", "
							+ getMipsVariable(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex())
							+ ", 1\n");
				} catch (IOException e) {

					e.printStackTrace();
				}
			}
			if (ctx.DECREMENTARE() != null) {
				try {
					fileWriter.write("\taddi "
							+ getMipsVariable(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex())
							+ ", "
							+ getMipsVariable(variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getIndex())
							+ ", -1\n");
				} catch (IOException e) {

					e.printStackTrace();
				}
			}
		}

	}

	@Override
	public void enterIncrementari_decrementari(gramaticaParser.Incrementari_decrementariContext ctx) {
		// TODO Auto-generated method stub
		if (!(ctx.getParent() instanceof gramaticaParser.Pentru_operatiiContext)) {
			printMipsIncrementariDecrementari(ctx);
		}
	}

	@Override
	public void exitIncrementari_decrementari(gramaticaParser.Incrementari_decrementariContext ctx) {
		// TODO Auto-generated method stub

	}

	@Override
	public void enterSelectare_parametri(gramaticaParser.Selectare_parametriContext ctx) {
		counterCase = 0;

		if (ctx.getParent().getParent() instanceof gramaticaParser.Bloc_caz_selectareContext) {

			try {
				fileWriter.write("\t");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		if (variabile.get(ctx.folosireVariabila().VARIABILA().toString()) != null) {
			for (gramaticaParser.Bloc_caz_selectareContext blocCaz : ctx.bloc_caz_selectare()) {
				String tip1 = variabile.get(ctx.folosireVariabila().VARIABILA().toString()).getTip();
				String tip2 = getTipRecursiv(blocCaz.expr());
				if (!checkMatchingType(tip1, tip2)) {
					System.err.println("Tipul cazului nu coincide cu tipul variabilei din selectare");
					error = true;
				}
			}
		}

		stackSwitch.push(++counterSwitch);

	}

	@Override
	public void exitSelectare_parametri(gramaticaParser.Selectare_parametriContext ctx) {
		// TODO Auto-generated method stub

		printEndSelectare(stackSwitch.pop());

	}

	public void printEndSelectare(int value) {

		try {
			fileWriter.write(String.format("endSelectare%d:\n", value));
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void enterBloc_caz_selectare(gramaticaParser.Bloc_caz_selectareContext ctx) {

		try {

			if (counterCase > 0)
				fileWriter.write("\t");

			// printMipsConditieRecursiv(ctx.expr(), Integer.toString(++counterCase));

		} catch (IOException e) {

			e.printStackTrace();
		}

		if (!error) {

			try {
				int exprValue = (int) getValoareRecursiv(ctx.expr());

				if (ctx.expr().atom().size() != 0) {
					if (ctx.expr().atom(0).folosireVariabila() != null) {

						fileWriter.write(String.format("Selectare" + stackSwitch.peek().toString() + "Caz"
								+ (++counterCase) + ":\n" + "\tmove $a0 " + "$s0 \n"));
					} else {

						fileWriter.write(String.format("Selectare" + stackSwitch.peek().toString() + "Caz"
								+ (++counterCase) + ":\n" + "\tli $a0 " + exprValue + "\n"));
					}

				}

				else {

					fileWriter.write(String.format("Selectare" + stackSwitch.peek().toString() + "Caz" + (++counterCase)
							+ ":\n" + "\tli $a0 " + Integer.toString(exprValue)) + "\n");
				}

				String jumpCase = ("Selectare" + ((Integer) counterSwitch).toString() + "Caz");
				boolean hasBreak = (ctx.INTRERUPE() != null);
				gramaticaParser.Selectare_parametriContext switchParent = (gramaticaParser.Selectare_parametriContext) ctx
						.getParent();

				if (switchParent.bloc_caz_selectare().size() - 1 >= counterCase && !hasBreak) {

					jumpCase += (counterCase + 1);
				}

				else if (switchParent.caz_implicit_selectare() != null && !hasBreak) {
					jumpCase = "Selectare" + counterSwitch + "Implicit";

				} else {

					jumpCase = ("endSelectare" + stackSwitch.peek());
				}

				printMipsCommand("bne",
						"$" + variabile.get(switchParent.folosireVariabila().VARIABILA().toString()).getIndex(), "$a0",
						jumpCase);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			;
		}

	}

	@Override
	public void exitBloc_caz_selectare(gramaticaParser.Bloc_caz_selectareContext ctx) {

		gramaticaParser.Selectare_parametriContext parent = (gramaticaParser.Selectare_parametriContext) ctx.parent;

		if (ctx.INTRERUPE() != null) {
			try {
				fileWriter.write("\tj endSelectare" + stackSwitch.peek() + "\n");

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	@Override
	public void enterCaz_implicit_selectare(gramaticaParser.Caz_implicit_selectareContext ctx) {
		// TODO Auto-generated method stub

		try {
			fileWriter.write(String.format("\tSelectare%dImplicit:\n", stackSwitch.peek()));
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void exitCaz_implicit_selectare(gramaticaParser.Caz_implicit_selectareContext ctx) {
		// TODO Auto-generated method stub

		try {
			fileWriter.write(String.format("\tj endSelectare" + stackSwitch.peek() + "\n"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void enterPentru_operatii(gramaticaParser.Pentru_operatiiContext ctx) {
		// TODO Auto-generated method stub

	}

	@Override
	public void exitPentru_operatii(gramaticaParser.Pentru_operatiiContext ctx) {
		// TODO Auto-generated method stub

	}

	@Override
	public void enterExecuta_pana_cand_parametri(gramaticaParser.Executa_pana_cand_parametriContext ctx) {
		printLabelLoop(++counterLoop);
		stackLoop.push(counterLoop);
		printMipsConditieRecursiv(ctx.expr(), String.format("endLoop%d", stackLoop.peek()));

	}

	@Override
	public void exitExecuta_pana_cand_parametri(gramaticaParser.Executa_pana_cand_parametriContext ctx) {

		try {
			fileWriter.write(String.format("\tj L%d\n", stackLoop.peek()));
		} catch (IOException e) {
			e.printStackTrace();
		}
		printEndLoop(stackLoop.peek());
		stackLoop.pop();
	}

	@Override
	public void enterFolosireVariabila(gramaticaParser.FolosireVariabilaContext ctx) {
		if (variabile.get(ctx.VARIABILA().toString()) == null) {
			System.err.println("Variabila " + ctx.VARIABILA().toString() + " nu a fost declarata");
			error = true;
		}
	}

	@Override
	public void exitFolosireVariabila(gramaticaParser.FolosireVariabilaContext ctx) {
		// TODO Auto-generated method stub

	}
}