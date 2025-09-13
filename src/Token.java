
public class Token {
	
	public enum Tokens{
		PLUS, MINUS, TIMES, DIVIDE, NUMBER, LPAREN, RPAREN, EndOfLine, //the list of possible token names
		IDENTIFIER, DEFINE, INTEGER, REAL, BEGIN, END, SEMICOLON, COLON, EQUAL, COMMA, VARIABLES, CONSTANTS, ASSIGNMENT,
		IF,THEN,ELSE,ELSIF,FOR,FROM,TO,WHILE,REPEAT,UNTIL,MOD,LESSTHAN,GREATERTHAN,LESSEQUAL,GREATEREQUAL,NOTEQUAL,VAR
	}
	private String data; //the value string in the token
	private Tokens token; //a private instance of our token class
	public Token(String s)
	{
		data = s;
		if(s.isBlank())
		{
			token = Tokens.EndOfLine; //the end of line token
			return;
		}
		
		/*In the case that we end with an input, we ensure that we add it as the proper enum and not an identifer
		 **/
		try {
			//we check if the string has a token equals, if so we add the enum value
			if(Tokens.valueOf(s.toUpperCase()).toString().equals(s.toUpperCase()))
			{
				token = Tokens.valueOf(s.toUpperCase());
				data = s; // Assigning the string field to the value of the token
				return;
			}
		}
		catch(Exception e)
		{
			//System.out.println("String is not a noted enum: " + s);
		}
		//try to see if our string is a number, otherwise we know its an identifier
		try {
		        double tryNum = Double.parseDouble(s);
		        token = Tokens.NUMBER;
		        data = s;
		   } 
		catch (NumberFormatException nfe) {
		        token = Tokens.IDENTIFIER;
		        data = s;
		    }
	}
	
	public Token(char c) { //constructor for symbols
		//assign appropriate symbol to token
		switch(c)
		{
		case '+': token = Tokens.PLUS; data += c; break;
		case '-': token = Tokens.MINUS; data += c; break;
		case '/': token = Tokens.DIVIDE; data += c; break;
		case '*': token = Tokens.TIMES; data += c; break;
		case '(': token = Tokens.LPAREN; data += c; break;
		case ')': token = Tokens.RPAREN; data += c; break;
		}
	}

	public Token(Tokens token) {
		this.token = token;
		this.data = token.toString();
	}

	/**
	 * A get token method that returns the current token
	 * @return current token
	 */
	public Tokens getToken()
	{
		return token;
	}
	
	/**
	 * A get value method that returns the current token data
	 * @return the current token data
	 */
	public String getValue()
	{
		return data;
	}
	
	/**
	 * To string method to return the token data prettied up
	 */
	@Override
	public String toString()
	{
		if(token == Tokens.NUMBER)
			return token.toString() + "("+data+")";
		return token.toString();
	}
}
