import java.util.ArrayList;
import java.util.List;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;


public class Parser {
	private List<Token> tokens = new ArrayList<Token>(); //The list of tokens to parse
	private String[] expVal = {"LESSTHAN","GREATERTHAN","LESSEQUAL","GREATEREQUAL","NOTEQUAL","EQUAL","MOD"};

	public Parser(List<Token> tokens)
	{
		this.tokens = tokens;
	}
	
	
	/**
	 * 
	 * @return The Node from of the expression
	 * @throws Exception throws, if the expression is invalid
	 */
	public Node parse() throws Exception
	{
		return Expression();
	}
	
	/**
	 *This method deals with expressions	 
	 * @return the node value of the expression
	 * @throws Exception
	 */
	private Node Expression() throws Exception
	{
		Node term = Term();
		if(matchandRemove(Token.Tokens.PLUS)) //Finding and matching the tokens, the removing it from the list
		{
			return new MathOpNode(MathOpNode.OPERATIONS.ADD, term, Expression()); // Return our new node, with the proper sub nodes
		}
		else if(matchandRemove(Token.Tokens.MINUS))
		{
			return new MathOpNode(MathOpNode.OPERATIONS.SUBTRACT, term, Expression());
		}
		return term;
		
	}
	
	/**
	 * This method returns a term node
	 * @return operations on two factors
	 * @throws Exception throws exception if the expression is invalid
	 */
	private Node Term() throws Exception
	{

		Node factor = Factor();
		if(matchandRemove(Token.Tokens.TIMES))
		{
			return new MathOpNode(MathOpNode.OPERATIONS.MULTIPLY, factor, Term());
		}
		else if(matchandRemove(Token.Tokens.DIVIDE))
		{
			return new MathOpNode(MathOpNode.OPERATIONS.DIVIDE, factor, Term());
		}
		else if(matchandRemove(Token.Tokens.MOD))
			return new MathOpNode(MathOpNode.OPERATIONS.MOD, factor, Term());
		else
			return factor;
	}
	
	/**
	 * This method returns a number value and handles parentheses
	 * @return number value, or expression if parentheses
	 * @throws Exception if the expression is invalid
	 */
	private Node Factor() throws Exception {
		if(tokens.get(0).getValue().contains(".")) //Checking if its a floating point value
		{
			FloatNode node = new FloatNode(Float.parseFloat(tokens.get(0).getValue()));
			if(matchandRemove(Token.Tokens.NUMBER))
			{
				return node;
			}
		}
		else if(matchandPeek(Token.Tokens.NUMBER))
		{
			IntegerNode node = new IntegerNode(Integer.parseInt(tokens.get(0).getValue()));
			if(matchandRemove(Token.Tokens.NUMBER))
			{
				return node;
			}
		}
		else if(matchandPeek(Token.Tokens.IDENTIFIER))
		{
			VariableReferenceNode node = new VariableReferenceNode(tokens.get(0).getValue());
			if(matchandRemove(Token.Tokens.IDENTIFIER))
			{
				return node;
			}
		}
		else if(matchandRemove(Token.Tokens.LPAREN))
		{
			Node tempNode = Expression(); //we call expression, after encountering our left parentheses
			matchandRemove(Token.Tokens.RPAREN); //after the expression, the right parentheses will be next and it will be removed
			return tempNode; //the expression called between the left and right parentheses
		}
		
		throw new Exception("Could not find a valid character for Factor request");
	}
	
	/**
	 * This method finds and removes a token
	 * @param token the token to find and remove
	 * @return True if the token is found and removed, false otherwise
	 */
	private Boolean matchandRemove(Token.Tokens token)
	{
		if (tokens.size() > 0 && tokens.get(0).getToken() == token)
		{
			tokens.remove(0);
			return true;
		}
		return false;
	}
	
	/**
	 * This method peeks the next token
	 * @param token the token to find 
	 * @return True if the peeked token is the same as the param token, false otherwise
	 */
	private Boolean matchandPeek(Token.Tokens token)
	{
		if (tokens.size() > 0 && tokens.get(0).getToken() == token)
		{
			return true;
		}
		return false;
	}
	
	public FunctionNode FunctionDefinition() throws Exception
	{	
		if(matchandRemove(Token.Tokens.DEFINE))
		{

			String functionName = tokens.get(0).getValue();
			FunctionNode fNode = new FunctionNode(functionName);
			//Finding and adding all the parameter variables
			if(matchandRemove(Token.Tokens.IDENTIFIER) && matchandRemove(Token.Tokens.LPAREN))
			{
				while(!matchandRemove(Token.Tokens.RPAREN))
				{
					List<VariableNode> paramVar = findVarDeclarations();
					if(paramVar != null)
					{
						for(var i: paramVar)
							fNode.parameters.add(i);
					}
					if(matchandRemove(Token.Tokens.SEMICOLON)) //there is more parameters
					{
						for(var i: findVarDeclarations())
							fNode.parameters.add(i);
					}
				}
			}
			matchandRemove(Token.Tokens.EndOfLine);
			//Find all the constant fields
			while(matchandRemove(Token.Tokens.CONSTANTS))
			{
				VariableNode constVar = findConstant();
				if(!matchandRemove(Token.Tokens.EndOfLine)) //invalid syntax
				{
					throw new Exception("Expected an end of line token");
				}
				if(constVar != null)
				{
					fNode.constants.add(constVar);
				}
			}
			//Find all the variable fields
			while(matchandRemove(Token.Tokens.VARIABLES))
			{
				for(var i: findVariables())
				{
					fNode.variables.add(i);
				}
				
			}
			//find all statements in the body
			if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
			for(var statement: BodyFunction()){
				fNode.statements.add(statement);
				}
			}
			else
				throw new Exception("Syntax error, expected method body");
			if(tokens.size() == 0)
				return fNode;
			throw new Exception("Invalid tokens detected");
		}
		throw new Exception("Invalid syntax to begin function parse");
	}
	
	public List<VariableNode> findVarDeclarations() throws Exception
	{
		String name = "";
		VariableNode.Type type = null;
		Node node = null;
		/**
		 * Finding all variables within the parameters
		 * and assign the proper variable node parameters
		 */
		List<String> identifiers = new ArrayList<String>();
		List<VariableNode> vNodes = new ArrayList<VariableNode>();
		if(matchandPeek(Token.Tokens.IDENTIFIER))
		{
			identifiers.add(tokens.get(0).getValue());
			matchandRemove(Token.Tokens.IDENTIFIER);
		}
		else
			return null; //no variable nodes
		while(!matchandRemove(Token.Tokens.COLON)) //loop through all of them
		{
			if(matchandRemove(Token.Tokens.COMMA))
			{
				identifiers.add(tokens.get(0).getValue());
				if(!matchandRemove(Token.Tokens.IDENTIFIER))
					throw new Exception("Expected another identifier after comma");
			}
			
		}
		if(matchandRemove(Token.Tokens.REAL))
		{
			for(var i: identifiers)
				vNodes.add(new VariableNode(i,VariableNode.Type.REAL,new FloatNode(0),false));

		}
		else if(matchandRemove(Token.Tokens.INTEGER))
		{
			for(var i: identifiers)
				vNodes.add(new VariableNode(i,VariableNode.Type.INTEGER,new IntegerNode(0),false));
		}
		return vNodes;
	}

		
	
	
	public List<StatementNode> Statements() throws Exception
	{
		/**
		 * Find all the assignment token and add it to a list
		 * and return that list
		 */
		List<StatementNode> stateList = new ArrayList<StatementNode>();
		if(matchandPeek(Token.Tokens.IDENTIFIER)){
		while(matchandPeek(Token.Tokens.IDENTIFIER)){
			String identName = tokens.get(0).getValue();
			matchandRemove(Token.Tokens.IDENTIFIER);
			if(matchandPeek(Token.Tokens.ASSIGNMENT))
			{
				matchandRemove(Token.Tokens.ASSIGNMENT);
				stateList.add(new AssignmentNode(new VariableReferenceNode(identName), Expression()));
			}
			else if(matchandPeek(Token.Tokens.VAR) || matchandPeek(Token.Tokens.IDENTIFIER) || matchandPeek(Token.Tokens.NUMBER))
			{
				List<Node> funcParams = new ArrayList<Node>();
				do {
				matchandRemove(Token.Tokens.COMMA);
				if(matchandPeek(Token.Tokens.VAR))
				{
					matchandRemove(Token.Tokens.VAR);
					if(matchandPeek(Token.Tokens.IDENTIFIER))
					{
						String varName = tokens.get(0).getValue();
						matchandRemove(Token.Tokens.IDENTIFIER);
						//we are assuming non constant parameters are doubles
						funcParams.add(new VariableNode(varName, VariableNode.Type.REAL,new FloatNode(0),false));
					}
				}
				/**
				 * We can just call factor for both of these cases to get the values
				 * instead of rewriting the same lines again
				 */
				else if(matchandPeek(Token.Tokens.IDENTIFIER) || matchandPeek(Token.Tokens.NUMBER))
				{
					funcParams.add(Factor());
				}
				else {
					throw new Exception("Expected var name or constant value");
				}
				} while(matchandPeek(Token.Tokens.COMMA));
				stateList.add(new FunctionCall(identName,funcParams));

			}
			else
			{
				throw new Exception("Syntax error, identifier should have an assignment");
			}
			
			if(matchandPeek(Token.Tokens.EndOfLine))
				matchandRemove(Token.Tokens.EndOfLine); 			 
			else
				throw new Exception("Syntax error, expecting an assignment from identifier");
			}
		}
		else if(matchandPeek(Token.Tokens.WHILE))
		{
			/**
			 * We remove the while token
			 * Find a leftexpression operation rightexpression combination
			 * get the body of the loop
			 */
			matchandRemove(Token.Tokens.WHILE);
			Node leftHand = Expression();
			Token.Tokens operand = null;
			Boolean foundExp = false;
			for(var i: expVal) //we loop through our possible boolean compparison symbols to see if any matches
			{
				if(tokens.get(0).toString().equals(i))
				{
					operand = tokens.get(0).getToken();
					foundExp = true;
				}
			}
			if(!foundExp)
				throw new Exception("Invalid operator to compare expressions");
			matchandRemove(operand);
			Node rightHand = Expression();
			if(!matchandRemove(Token.Tokens.EndOfLine))
				throw new Exception("Expected an end of line token after expression");
			//Get the statements within the body of the current statement
			List<StatementNode> loopStatements = new ArrayList<StatementNode>();
			if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
				for(var statement: Statements()){
					loopStatements.add(statement);
					}
			}
			else
				throw new Exception("Syntax error, expected loop body");
			if(!matchandPeek(Token.Tokens.END))
				for(var i: Statements())
					stateList.add(i);
			if(!(matchandRemove(Token.Tokens.END) && matchandRemove(Token.Tokens.EndOfLine)))
				throw new Exception("Expecting End and end of line");
			stateList.add(new WhileLoop(new BooleanExpression(leftHand,rightHand,operand),loopStatements));
			
		}
		else if(matchandPeek(Token.Tokens.REPEAT))
		{
			/**
			 * Find the repeat token
			 * Get the body of the function
			 * Find the until token and check the valid expression
			 * look for more statements
			 */
			if(!(matchandRemove(Token.Tokens.REPEAT) && matchandRemove(Token.Tokens.EndOfLine)))
				throw new Exception("Expected a repeat and end of line token");
			List<StatementNode> loopStatements = new ArrayList<StatementNode>();
			if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
				for(var statement: Statements()){
					loopStatements.add(statement);
					}
			}
				else
					throw new Exception("Syntax error, expected loop body");
			if(!matchandPeek(Token.Tokens.END)) //if we dont see an end, we assume there are more statements
				for(var i: Statements())
					stateList.add(i);
			if(matchandRemove(Token.Tokens.END) && matchandRemove(Token.Tokens.EndOfLine))
			{
				if(matchandRemove(Token.Tokens.UNTIL))
				{
					Node leftHand = Expression();
					Token.Tokens operand = null;
					Boolean foundExp = false;
					for(var i: expVal)
					{
						if(tokens.get(0).toString().equals(i))
						{
							operand = tokens.get(0).getToken();
							foundExp = true;
						}
					}
					if(!foundExp)
						throw new Exception("Invalid operator to compare expressions");
					matchandRemove(operand);
					Node rightHand = Expression();
					matchandRemove(Token.Tokens.EndOfLine);
					stateList.add(new RepeatLoop(new BooleanExpression(leftHand,rightHand,operand),loopStatements));
					
				}
			}
			else
				throw new Exception("Expected end and end of line token for repeat loop");
		}
		else if(matchandPeek(Token.Tokens.FOR))
		{
			/**
			 * Find our for token
			 * Find the from and to ranges and assign it to a temp variable
			 * get the body of the loop statement
			 * look for more statements
			 */
			matchandRemove(Token.Tokens.FOR);
			String holdRefName = tokens.get(0).getValue();
			int start =0;
			int end = 0;
			if(matchandRemove(Token.Tokens.IDENTIFIER)) {
				if(matchandRemove(Token.Tokens.FROM))
				{
					start = Integer.parseInt(tokens.get(0).getValue());
					matchandRemove(Token.Tokens.NUMBER);
					if (matchandRemove(Token.Tokens.TO)) {
						end = Integer.parseInt(tokens.get(0).getValue());
						matchandRemove(Token.Tokens.NUMBER);
					}
					else
						throw new Exception("End range for for loop not found");
				}
				else
					throw new Exception("Start range for for loop not found");
			}
			matchandRemove(Token.Tokens.EndOfLine);
			List<StatementNode> loopStatements = new ArrayList<StatementNode>();
			if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
				for(var statement: Statements()){
					loopStatements.add(statement);
					}
			}
			else
				throw new Exception("Syntax error, expected loop body");
			stateList.add(new ForLoop(new VariableReferenceNode(holdRefName),new IntegerNode(start), new IntegerNode(end),loopStatements));
			if(!matchandPeek(Token.Tokens.END))
				for(var i: Statements())
					stateList.add(i);
			if(!(matchandRemove(Token.Tokens.END) && matchandRemove(Token.Tokens.EndOfLine)))
				throw new Exception("Expecting End and end of line");
			
		}
		else if(matchandPeek(Token.Tokens.IF))
		{
			matchandRemove(Token.Tokens.IF);
			Node leftHand = Expression();
			Token.Tokens operand = null;
			Boolean foundExp = false;
			for(var i: expVal) //looking for a valid boolean expression symbol
			{
				if(tokens.get(0).toString().equals(i))
				{
					operand = tokens.get(0).getToken();
					foundExp = true;
				}
			}
			if(!foundExp)
				throw new Exception("Invalid operator to compare expressions");
			matchandRemove(operand);
			Node rightHand = Expression();
			if(!(matchandRemove(Token.Tokens.THEN) && matchandRemove(Token.Tokens.EndOfLine)))
				throw new Exception("Expected then and end of line");
			List<StatementNode> ifStatements = new ArrayList<StatementNode>();
			if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
				for(var statement: BodyFunction()){
						ifStatements.add(statement);
					}
				//we must expect an else or elseif statement after an if statement
				if(matchandPeek(Token.Tokens.ELSE) || matchandPeek(Token.Tokens.ELSIF))
				{
					//we call getNextIf on the constructor nextNode, which would initiate the linked list, with elseNode representing the end
					stateList.add(new IfNode(new BooleanExpression(leftHand,rightHand,operand),ifStatements,getNextIf()));
				}
				
			}
				else
					throw new Exception("Syntax error, expected function body");
			
		}
		return stateList;
	}
	
	public StatementNode getNextIf() throws Exception
	{
		/**
		 * We loop through our if chain 
		 * we ensure that it is the right structure meaning it ends with an else node
		 * and the consecutive followig if statements are elsif's
		 */
		Boolean lastElse = false; //a variable to indicate we are done with the chain of if elsif
		if(matchandRemove(Token.Tokens.ELSE)) {
			lastElse = true;
		}
		else
			matchandRemove(Token.Tokens.ELSIF);
		Node leftHand = null;
		Node rightHand = null;
		Token.Tokens operand = null;
		//if we are at not at the last else, we look for more elsif blocks
		if(!lastElse)
		{
			leftHand = Expression();
			Boolean foundExp = false;
			for(var i: expVal)
			{
				if(tokens.get(0).toString().equals(i))
				{
					operand = tokens.get(0).getToken();
					foundExp = true;
				}
			}
			if(!foundExp)
				throw new Exception("Invalid operator to compare expressions");
			matchandRemove(operand);
			rightHand = Expression();	
			if(!(matchandRemove(Token.Tokens.THEN) && matchandRemove(Token.Tokens.EndOfLine)))
				throw new Exception("Expected then and end of line");
		}
		else
		{
			matchandRemove(Token.Tokens.EndOfLine);
		}
		List<StatementNode> ifStatements = new ArrayList<StatementNode>();
		if(matchandRemove(Token.Tokens.BEGIN) && matchandRemove(Token.Tokens.EndOfLine)){
			for(var statement: BodyFunction()){
					ifStatements.add(statement);
				}
		}
		if(lastElse)
		{
			return new ElseNode(ifStatements);
		}
		//if we are not at the last else block we look for an elsif or else token
		else if(matchandPeek(Token.Tokens.ELSIF) || matchandPeek(Token.Tokens.ELSE))
		{
			return (new IfNode(new BooleanExpression(leftHand,rightHand,operand),ifStatements,getNextIf()));

		}
		throw new Exception("Syntax error in If statements, should end in an else block");
	}
	public List<StatementNode> BodyFunction() throws Exception
	{
		/**
		 * Body function can contain a list of assignments only for now
		 */
		List<StatementNode> stateList = new ArrayList<StatementNode>();
		for(var i: Statements())
			stateList.add(i);
		if(!matchandPeek(Token.Tokens.END))
			for(var i: Statements())
				stateList.add(i);
		if(!(matchandRemove(Token.Tokens.END) && matchandRemove(Token.Tokens.EndOfLine)))
			throw new Exception("Expecting an end and end of line token");
		return stateList;
	}
	
	public List<VariableNode> findVariables() throws Exception
	{
		List<VariableNode> vNodes = new ArrayList<VariableNode>();
		List<String> identifiers = new ArrayList<String>();
		/**
		 * Loop through all identifiers in a single line and add to a list
		 * once encounter a colon, take all the identifiers in the list and assign the variable nodes
		 */
		while(tokens.size() > 0 && matchandPeek(Token.Tokens.IDENTIFIER))
		{
			Token currToken = tokens.get(0);
			matchandRemove(Token.Tokens.IDENTIFIER);
			identifiers.add(currToken.getValue());
			if(!matchandRemove(Token.Tokens.COMMA))
			{
				if(matchandRemove(Token.Tokens.COLON))
				{
					if(matchandRemove(Token.Tokens.INTEGER))
					{
						for(String currVar: identifiers)
						{
							vNodes.add(new VariableNode(currVar,VariableNode.Type.INTEGER,new IntegerNode(0), false));
						}
					}
					else if(matchandRemove(Token.Tokens.REAL))
					{
						for(String currVar: identifiers)
						{
							vNodes.add(new VariableNode(currVar,VariableNode.Type.REAL,new FloatNode(0), false));
						}
					}
				}
			}
		}
		if(matchandRemove(Token.Tokens.EndOfLine) || matchandRemove(Token.Tokens.SEMICOLON))
		{
			return vNodes;
		}
		else
			throw new Exception("Expected an end of line or semicolon received");
	}
	
	public VariableNode findConstant() throws Exception
	{
		String name = "";
		VariableNode.Type type = null;
		name = tokens.get(0).getValue();
		/**
		 * 	Find a sequence of identifier, equals, number, then tokenize and return it
		 */
		if(matchandRemove(Token.Tokens.IDENTIFIER) && matchandRemove(Token.Tokens.EQUAL))
		{
			Token currToken = tokens.get(0);
			if(matchandRemove(Token.Tokens.NUMBER))
			{
				float val = Float.parseFloat(currToken.getValue());
				return new VariableNode(name,VariableNode.Type.REAL,new FloatNode(val),true);
			}
		}
		
		return null; //no constant declarations
	}
	
	
}
