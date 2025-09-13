
public class BooleanExpression extends StatementNode  {
	private Node leftExpression;
	private Node rightExpression;
	private Token.Tokens condition;
	
	/**
	 * This constructor holds boolean expressions
	 * @param leftExp the left hand side of the expression
	 * @param rightExp the right hand side of the expression
	 * @param cond the condition to compare the left to the right hand expression
	 */
	public BooleanExpression(Node leftExp, Node rightExp,Token.Tokens cond) {
		this.leftExpression = leftExp;
		this.rightExpression = rightExp;
		this.condition = cond;
	}
	
	@Override
	public String toString()
	{
		return (this.leftExpression.toString() + " " + condition + " " + rightExpression.toString());
	}

}