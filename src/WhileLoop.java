import java.util.ArrayList;
import java.util.List;

public class WhileLoop extends StatementNode{
	private BooleanExpression expression;
	private List<StatementNode> statements = new ArrayList<StatementNode>();
	public WhileLoop(BooleanExpression exp, List<StatementNode> statements) {
		this.expression = exp;
		for(var i: statements)
		{
			this.statements.add(i);
		}
	}
	@Override
	public String toString()
	{
		String s = " ";
		s+= "while " + expression.toString();
		s+= "\n\t begin ";
		for(var i: statements)
		{
			s += " \n\t\t" + i.toString();
		}
		s+= "\n\t end";
		return s;
	}

}
