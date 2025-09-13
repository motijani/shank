import java.util.ArrayList;
import java.util.List;

public class RepeatLoop extends StatementNode{
	private BooleanExpression expression;
	private List<StatementNode> statements = new ArrayList<StatementNode>();
	public RepeatLoop(BooleanExpression exp, List<StatementNode> statements) {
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
		s+= "repeat";
		s+= "\n\t begin";
		for(var i: statements)
		{
			s += " \n\t\t" + i.toString();
		}
		s += "\n\t end";
		s += "\n\t UNTIL ";
		s += this.expression.toString();
		return s;
	}

}
