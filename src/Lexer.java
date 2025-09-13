import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Lexer {
	
	public enum State{
		DEFAULT, SIGNNUM, LOOPWHOLE, LOOPDECIMAL, LOOPSPACE, LPARENT, RPARENT,
		WORDS, COMMENTS
	}
	/*
	 * Default -> Starting Point
	 * SignNum -> A negative or positive number
	 * LoopWhole -> Dealing with a whole number
	 * LoopDecimal -> Dealing with a number with decimals
	 * LoopSpace -> Dealing with trailing spaces
	 */
	final char[] SYMBOLS = {'+','-','/','*'}; //constant symbols
	HashMap<String, Token.Tokens> reserves = new HashMap<String, Token.Tokens>(); //hash map to store our reserved words
	final String[] DEFINEDWORDS = {"integer","real","begin","end","variables","constants",
			"define","if","then","else","elsif","for","from","to","while","repeat",
			"until","mod","var"};
	public Lexer() {
		for(var mapWord: DEFINEDWORDS)
		{
			reserves.put(mapWord, Token.Tokens.valueOf(mapWord.toUpperCase()));
		}
	}
	
	public List<Token> lex(String expression) throws Exception
	{
		List<Token> tokens = new ArrayList<Token>(); //instantiating a variable to hold each individual tokens
		State state = State.DEFAULT;
		String currentToken = "";
		int pCount =0; //a count variable to keep track of the parentheses
		//Add integer, real, begin, end, variables, constants to the HashMap with their matching token type.


				
		for(var ch = 0; ch < expression.length(); ch ++)
		{
			var i = expression.charAt(ch);
			switch(state) {
				case DEFAULT:
					String tabCheck = expression.charAt(ch) + "";
					if(tabCheck.isBlank())
					{
						continue;
					}
					if(isSymbol(i) && i == '+' || i == '-') //In the case that we start with a symbol
					{
						if(tokens.get(tokens.size() - 1).getToken() == Token.Tokens.IDENTIFIER || tokens.get(tokens.size() - 1).getToken() == Token.Tokens.NUMBER)
						{
							tokens.add(new Token(i));
							state = State.DEFAULT;
							continue;
						}
						if(isSymbol(tokens.get(tokens.size() - 1).getValue()))
							throw new Exception("Cannot have multiple symbols together");
						state = State.SIGNNUM; //this indicates we are now dealing with a value that has a sign in front of it
						currentToken += i; //we add the character to our current token
						continue;	
					}
					else if(Character.isDigit(i))
					{
						state = State.LOOPWHOLE;
						currentToken += i;
						continue;
					}
					else if(Character.isLetter(i)) {
						state = State.WORDS;
						currentToken += i;
						continue;
					}
					switch(i)
					{
					case '(':
						if(expression.charAt(ch + 1) == '*')
						{
							ch ++;
							state = State.COMMENTS;
							continue;
						}
						pCount ++; //track the amount of parentheses
						tokens.add(new Token(i));
						continue;
					case '.':
						state = State.LOOPDECIMAL;
						currentToken += i;
						continue;
					case ',':
						tokens.add(new Token(Token.Tokens.COMMA));
						continue;
					case ':':
						if(expression.charAt(ch + 1) == '=')
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.ASSIGNMENT));
							continue;
						}
						tokens.add(new Token(Token.Tokens.COLON));
						continue;
					case '>':
						if(getNextChar(expression,ch,'='))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.GREATEREQUAL));
							continue;
						}
						tokens.add(new Token(Token.Tokens.GREATERTHAN));
						state = State.DEFAULT;
						continue;
					case '<':
						if(getNextChar(expression,ch,'='))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.LESSEQUAL));
							continue;
						}
						else if(getNextChar(expression,ch,'>'))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.NOTEQUAL));
							continue;
						}		
						tokens.add(new Token(Token.Tokens.LESSTHAN));
						state = State.DEFAULT;
						continue;
					case ';':
						tokens.add(new Token(Token.Tokens.SEMICOLON));
						continue;
					case '=':
						tokens.add(new Token(Token.Tokens.EQUAL));
						continue;
					case ' ':
						continue;
					default:
						throw new Exception("Invalid input to continue expression" + i + "char");
					}					
				case SIGNNUM:
					if(i == '.')
					{
						//adding the current char to our token string
						state = State.LOOPDECIMAL;
						currentToken += i;
						continue;
					}
					else if(Character.isDigit(i))
					{
						//if the char is a digit we go to our loop whole number state
						state = State.LOOPWHOLE;
						currentToken += i;
						continue;
					}
					else if(i == ' ')
					{
						continue;
					}
					throw new Exception("Expected a decimal or a whole number, received: " + i);
				case LOOPDECIMAL:
					if (Character.isDigit(i))
					 {
						 currentToken += i; //since we are in the decimal state we just add our tracing value and go to the next char
						 continue;
					 }
					 else if(isSymbol(i) && !currentToken.equals(".")) //make sure its a valid number by checking the string contents
					 {
						 //we have completed a token, we add it to our list, and reset our state
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(i));//adding the trailing symbol token as well
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					 else if(i == ' ' && !currentToken.equals(".")) //in the case that we encounter a space and there is a valid number, we loop back to this state
					 {
						 state = State.LOOPSPACE;
						 tokens.add(new Token(currentToken));
						 continue;
					 }
					 else if(i == ')') 
					 {
						 pCount --;
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(i)); //adding the symbol token
						 currentToken = "";
						 state = State.RPARENT; 
						 continue;
					 }
					 else if(i == ';') 
					 {
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.SEMICOLON));
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					 else if(i == ',') 
					 {
						 if(currentToken != "")
							 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.COMMA));
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					throw new Exception("Expected a series of number, received: " + i);
				case LOOPWHOLE:
					if (Character.isDigit(i))
					 {
						 currentToken += i; //add the number to the current token
						 continue;
					 }
					 else if(isSymbol(i))
					 {
						 //we have completed a token, we add it to our list, and reset our state
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(i)); //adding the symbol token
						 currentToken = "";
						 state = State.DEFAULT; //go back to default since we have completed our current token
						 continue;
					 }
					 else if(i == '.') //in the case that we have a decimal number
					 {
						 state = State.LOOPDECIMAL;
						 currentToken += i;
						 continue;
					 }
					 else if(i == ')') 
					 {
						 pCount --;
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(i)); //adding the symbol token
						 currentToken = "";
						 state = State.RPARENT;
						 continue;
					 }
					 else if(i == ';') 
					 {
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.SEMICOLON));
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					 else if(i == '=') 
					 {
						 if(!currentToken.isBlank())
							 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.EQUAL));
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					 else if(i == ',') 
					 {
						 if(currentToken != "")
							 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.COMMA));
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					 }
					 else if(i == ' ') //in the case that we encounter a space and there is a valid number, we loop back to this state
					 {
						 state = State.LOOPSPACE;//assign to state machine that we are in the loopspace state
						 tokens.add(new Token(currentToken));
						 currentToken = "";
						 continue;
					 }
					throw new Exception("Expected a series of numbers, received: " + i);	
				case LOOPSPACE:
					if(isSymbol(i))
					{
						tokens.add(new Token(i));
						currentToken = "";
						state = State.DEFAULT;
						continue;
					}
					else if(i == ')') 
					{
						 pCount --;
						 tokens.add(new Token(currentToken));
						 tokens.add(new Token(i)); //adding the symbol token
						 currentToken = "";
						 state = State.RPARENT;
						 continue;
					}
					else if(i == '=') 
					{
						 if(!currentToken.isBlank())
							 tokens.add(new Token(currentToken));
						 tokens.add(new Token(Token.Tokens.EQUAL)); //adding the symbol token
						 currentToken = "";
						 state = State.DEFAULT;
						 continue;
					}
					else if(Character.isAlphabetic(i))
				    {
						 currentToken = ""+i;
						 state = State.WORDS;
						 continue;
					 }
					throw new Exception("Expected a symbol, received: " + i);
				case RPARENT:
					 if(i == ' ') //in the case that we encounter a space and there is a valid number, we loop back to this state
					 {
						 state = State.LOOPSPACE;//assign to state machine that we are in the loopspace state
						 continue;
					 }
					 else if(isSymbol(i))
					 {
						tokens.add(new Token(i));
						currentToken = "";
						state = State.DEFAULT;
						continue;
					}
					throw new Exception("Invalid character after right parenthesses");
					
				case WORDS:
					if(Character.isLetter(i))
					{
						currentToken += i;
						continue;
					}
					if(reserves.containsKey(currentToken.toLowerCase()))
					{
						tokens.add(new Token(reserves.get(currentToken.toLowerCase()))); //add the token of the key
					}
					else if(currentToken != "")
					{
						tokens.add(new Token(currentToken));
					}
					if(isSymbol(i))
					{
						tokens.add(new Token(i));
						state = State.DEFAULT;
						currentToken = "";
						continue;
					}
					currentToken = "";
					state = State.DEFAULT;
					switch(i)
					{
					case ')':
						tokens.add(new Token(i));
						pCount --;
						state = State.DEFAULT;
						continue;
					case '(':
						tokens.add(new Token(i));
						pCount ++;
						state = State.DEFAULT;
						continue;
					case ';':
						tokens.add(new Token(Token.Tokens.SEMICOLON));
						state = State.DEFAULT;
						continue;
					case ':':
						if(expression.charAt(ch + 1) == '=')
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.ASSIGNMENT));
							continue;
						}
						tokens.add(new Token(Token.Tokens.COLON));
						state = State.DEFAULT;
						continue;
					case ',':
						tokens.add(new Token(Token.Tokens.COMMA));
						state = State.DEFAULT;
						continue;
					case '=':
						tokens.add(new Token(Token.Tokens.EQUAL));
						state = State.DEFAULT;
						continue;
					case ' ':
						state = State.DEFAULT;
						continue;
					case '>':
						if(getNextChar(expression,ch,'='))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.GREATEREQUAL));
							continue;
						}
						tokens.add(new Token(Token.Tokens.GREATERTHAN));
						state = State.DEFAULT;
						continue;
					case '<':
						if(getNextChar(expression,ch,'='))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.LESSEQUAL));
							continue;
						}
						else if(getNextChar(expression,ch,'>'))
						{
							ch ++;
							state = State.DEFAULT;
							tokens.add(new Token(Token.Tokens.NOTEQUAL));
							continue;
						}		
						tokens.add(new Token(Token.Tokens.LESSTHAN));
						state = State.DEFAULT;
						continue;
						
					}
				case COMMENTS:
					currentToken += i;
					if(currentToken.length() > 1 && currentToken.substring(currentToken.length() - 2).equals("*)")) //we check the last 2 characters of our string to find the end of the comments
					{
						currentToken = "";
						state = State.DEFAULT;
						continue;
					}
					else if(ch == expression.length()) //if we encounter the end of our string and we dont see the end syntax we throw exception
					{
						throw new Exception("Invalid Syntax error");
					}
					continue;
										
			}
		
		}
		if(pCount != 0)
			throw new Exception("Not an equal amount of left and right parenthesses");
		if(currentToken.length() > 0) //in the instance that the last token was registered as a number, we want to add that to the list
			tokens.add(new Token(currentToken));
		tokens.add(new Token(""));//represents the end of line token
		return tokens;
	}
	
	/**
	 * Function to compare a char to a char array to find a match
	 * @param c the char to find
	 * @return true if char is found, false otherwise
	 */
	private Boolean isSymbol(char c)
	{
		if (new String(SYMBOLS).indexOf(c) < 0) {
		    return false;
		}
		return true;
	}
	
	private Boolean isSymbol(String c)
	{
		if (c.indexOf(c) < 0) {
		    return false;
		}
		return true;
	}
	private Boolean getNextChar(String word, int startIndex, char findChar) throws Exception
	{
		if(startIndex + 1 > word.length())
			throw new Exception("Syntax error, statement cannot end with an operator");
		if(word.charAt(startIndex + 1) == findChar)
			return true;
		return false;
	}
	
}
