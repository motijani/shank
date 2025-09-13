import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Shank {

	public static void main(String[] args) throws Exception {
		if(args.length != 1)//Checking if there is more than one argument passed
				System.out.println("Detected more than 1 argument or no argument");
		else
		{
			try {
				List<String> fileData = Files.readAllLines(FileSystems.getDefault().getPath(args[0]));//Instantiating a variable to read the file
				List<Token> mainTokenList = new ArrayList<Token>();//Initializing a list to store all tokens

				for(String line: fileData) //looping through each file line
				{
					List<Token> tokenList = new ArrayList<Token>();//Initializing a token list
					var lexer = new Lexer(); //instantiating one lexer class
					tokenList = lexer.lex(line); 
					String tokenPrint = "";
					for(var token: tokenList)
					{
						tokenPrint += token.toString() + " ";
						mainTokenList.add(token);
					}
					System.out.println(tokenPrint);
					
				}
				Parser parser = new Parser(mainTokenList);
				System.out.println(parser.FunctionDefinition());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

}
