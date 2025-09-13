import java.util.ArrayList;
import java.util.List;

public class IfNode extends StatementNode {
	private BooleanExpression expression;
	private StatementNode nextNode;
	private List<StatementNode> statements = new ArrayList<StatementNode>();
	
	public IfNode(BooleanExpression exp,List<StatementNode> statements,StatementNode nextNode) {
		this.expression = exp;
		this.nextNode = nextNode;
		for(var i: statements)
		{
			this.statements.add(i);
		}
	}

	public String toString()
	{
		String s = "";
		StatementNode holdNode = nextNode;
		s+= "if " + expression.toString() + " then ";
		s+= "\n begin";
		for(var i: statements)
		{
			s += "\n " + i;
		}
		s+= "\n end";
		if(nextNode instanceof ElseNode)
		{
			s += ((ElseNode) holdNode).toString();
		}
		else
		{
			s+= "\n els"+nextNode.toString();
		}
		return s;
	}

}
