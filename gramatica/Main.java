import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

import static org.antlr.v4.runtime.CharStreams.fromFileName;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import java.util.HashMap;

public class Main {
	public static void main(String[] args) {

	    CharStream cs;
		try {
			cs = fromFileName("test.ro");
		    gramaticaLexer lexer = new gramaticaLexer(cs);  //instantiate a lexer
		    CommonTokenStream tokens = new CommonTokenStream(lexer); //scan stream for tokens
		    gramaticaParser parser = new gramaticaParser(tokens);  //parse the tokens

		    ParseTree tree = parser.parsare(); // parse the content and get the tree

		    ParseTreeWalker walker = new ParseTreeWalker();
		    walker.walk(new AnalizaSemantica(),tree);
		    
		    for (Map.Entry me : AnalizaSemantica.variabile.entrySet()) {
		          System.out.println("Key: "+me.getKey() + " & Value: " + me.getValue());
		        }
		    for (Map.Entry me : AnalizaSemantica.functii.entrySet()) {
		          System.out.println("Key: "+me.getKey() + " & Tip Func: " + ((FuncParams)me.getValue()).first +" & Tip Param: " + ((FuncParams)me.getValue()).second + " & Are return: "+ ((FuncParams)me.getValue()).third);
		        }

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
