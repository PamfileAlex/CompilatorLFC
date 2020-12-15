// Generated from gramatica.g4 by ANTLR 4.9

import java.util.HashMap;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * This class provides an empty implementation of {@link gramaticaListener},
 * which can be extended to create a listener which only needs to handle a subset
 * of the available methods.
 */

public class AnalizaSemantica implements gramaticaListener {
	static HashMap<String, String> variabile = new HashMap<String, String>();
	static HashMap<String, FuncParams<String,Boolean>> functii = new HashMap<String, FuncParams<String,Boolean>>();
	public String getTipRecursiv(gramaticaParser.ExprContext ctx) {
		
		if(ctx.atom() != null) {
			if(ctx.atom().expr() != null) {
				return getTipRecursiv(ctx.atom().expr());
			}
			if(ctx.atom().INTREG() != null) {
				return "intreg";
			} else if(ctx.atom().REAL() != null) {
				return  "real";
			} else if (ctx.atom().STRING() != null) {
				return "sir";
			} else if(ctx.atom().VARIABILA() != null) {
				return variabile.get(ctx.atom().VARIABILA().toString());
			} else if(ctx.atom().apelareFunctie()!=null) {
				return functii.get(ctx.atom().apelareFunctie().VARIABILA().toString()).first;
			}
		}
		if(ctx.expr().size() == 2) {
			String tip1 = getTipRecursiv(ctx.expr(0));
			String tip2 = getTipRecursiv(ctx.expr(1));
			if(tip1.equals(tip2)) {
				return tip1;
			}
			if((tip1.equals("intreg") && tip2.equals("real")) || (tip1.equals("real") && tip2.equals("intreg"))) {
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
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterDeclarareVariabila(gramaticaParser.DeclarareVariabilaContext ctx) {
		if(ctx.expr() != null) {
			gramaticaParser.ExprContext expr = ctx.expr();
			String tip = getTipRecursiv(expr);
			String variableType = ctx.getChild(0).toString();
			if(checkMatchingType(tip, variableType)) {
				variabile.put(ctx.getChild(1).toString(), variableType);
			} else {
				System.err.println("Tip invalid.");	
			}
		} else {
			variabile.put(ctx.getChild(1).toString(), ctx.getChild(0).toString());
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitDeclarareVariabila(gramaticaParser.DeclarareVariabilaContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterDeclarareFunctie(gramaticaParser.DeclarareFunctieContext ctx) {
		if(ctx.VARIABILA().size()==2) {
			functii.put(ctx.VARIABILA(0).toString(),new FuncParams(ctx.TIP_DATA(1).toString(),ctx.TIP_DATA(0).toString(),false));
		}
		else {
			functii.put(ctx.VARIABILA(0).toString(),new FuncParams(ctx.TIP_DATA(0).toString(),"vid",false));
		}
	}
	/**
	 * {@inheritDoc}
	 *	
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitDeclarareFunctie(gramaticaParser.DeclarareFunctieContext ctx) {
		if(!functii.get(ctx.VARIABILA(0).toString()).first.equals("vid") && functii.get(ctx.VARIABILA(0).toString()).third==false){
			System.err.println("Trebuia sa returnezi o valoare");
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterApelareFunctie(gramaticaParser.ApelareFunctieContext ctx) { 
		if(functii.get(ctx.VARIABILA().toString()) ==null)
		{
			System.err.println("Functia nu a fost declarata");
		}
		else {
			String tipParam = functii.get(ctx.VARIABILA().toString()).second;
			if(!tipParam.equals("vid")) {
				if(ctx.expr()!=null) {
					String tipDat = getTipRecursiv(ctx.expr());
					if(!checkMatchingType(tipParam,tipDat)) {
						System.err.println("Tipul valorii date nu este acelasi cu tipul parametrului");
					}
				}
				else {
					System.err.println("Functia necesita un parametru");
				}
			}
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitApelareFunctie(gramaticaParser.ApelareFunctieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterParsare(gramaticaParser.ParsareContext ctx) {
		
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitParsare(gramaticaParser.ParsareContext ctx) {
		if(functii.get("main")==null) {
			System.err.println("Nu exista functia main");
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterBloc(gramaticaParser.BlocContext ctx) { 
		
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitBloc(gramaticaParser.BlocContext ctx) {
		for(gramaticaParser.LinieContext linie:ctx.linie()) {
			if(linie.declarareVariabila()!=null) {
				variabile.remove(linie.declarareVariabila().VARIABILA().toString());
			}
		}		
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterLinie(gramaticaParser.LinieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitLinie(gramaticaParser.LinieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAtribuire(gramaticaParser.AtribuireContext ctx) {
		String currentVariable = variabile.get(ctx.VARIABILA().toString());
		if(currentVariable == null) {
			System.err.println("Variabila " + ctx.VARIABILA().toString() + " nu a fost declarata.");
		} else {
			if(ctx.expr() != null) {
				String tip = getTipRecursiv(ctx.expr());
				if(!checkMatchingType(currentVariable, tip)) {
					System.err.println("Tipul variabilei " + currentVariable + " este diferit fata de expresie." );
				}
			}
			if(ctx.INCREMENTARE() != null || ctx.DECREMENTARE() != null) {
				if(currentVariable.equals("sir")) {
					System.err.println("Nu se poate decrementa/incrementa tipul de date sir.");
				}
			}
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAtribuire(gramaticaParser.AtribuireContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterDaca_parametrii(gramaticaParser.Daca_parametriiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitDaca_parametrii(gramaticaParser.Daca_parametriiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterBloc_conditie(gramaticaParser.Bloc_conditieContext ctx) { 
		gramaticaParser.ExprContext expr=ctx.expr();
		if(expr.atom()!=null) {
			if(expr.atom().STRING() != null) {
				System.err.println("Tip incorect in blocul de conditie");
			}
			if(expr.atom().VARIABILA()!=null) {
				if(variabile.get(expr.atom().VARIABILA().toString()).equals("sir")) {
					System.err.println("Tip incorect in blocul de conditie");
				}
			}
		}
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitBloc_conditie(gramaticaParser.Bloc_conditieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterBloc_declaratii(gramaticaParser.Bloc_declaratiiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitBloc_declaratii(gramaticaParser.Bloc_declaratiiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterCat_timp_parametrii(gramaticaParser.Cat_timp_parametriiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitCat_timp_parametrii(gramaticaParser.Cat_timp_parametriiContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterScrie(gramaticaParser.ScrieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitScrie(gramaticaParser.ScrieContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterExpr(gramaticaParser.ExprContext ctx) {
		
		if(ctx.SI()==null && ctx.SAU()==null) {
			if(ctx.expr().size()==2) {
				String tip1 = getTipRecursiv(ctx.expr(0));
				String tip2 = getTipRecursiv(ctx.expr(1));
				if(!checkMatchingType(tip1,tip2)) {
					System.err.println("Expresia nu are acelasi tip pe ambele parti");
				}
			}
		}
		
	}
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitExpr(gramaticaParser.ExprContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterAtom(gramaticaParser.AtomContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitAtom(gramaticaParser.AtomContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void enterEveryRule(ParserRuleContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void exitEveryRule(ParserRuleContext ctx) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void visitTerminal(TerminalNode node) { }
	/**
	 * {@inheritDoc}
	 *
	 * <p>The default implementation does nothing.</p>
	 */
	@Override public void visitErrorNode(ErrorNode node) { }

	@Override
	public void enterReturn_line(gramaticaParser.Return_lineContext ctx) {
		ParserRuleContext current = ctx;
		String tip = getTipRecursiv(ctx.expr());
		while(current.getParent()!=null){
			if(current instanceof gramaticaParser.DeclarareFunctieContext) {
				functii.get(((gramaticaParser.DeclarareFunctieContext) current).VARIABILA(0).toString()).third = true;			
				if(!functii.get(((gramaticaParser.DeclarareFunctieContext) current).VARIABILA(0).toString()).first.equals(tip)) {
					System.err.println("Tip returnat invalid");
				}
				break;
			}
			current=current.getParent();
		}
	}

	@Override
	public void exitReturn_line(gramaticaParser.Return_lineContext ctx) {
		// TODO Auto-generated method stub
		
	}
}