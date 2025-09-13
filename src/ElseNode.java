import java.util.ArrayList;
import java.util.List;


public class ElseNode extends StatementNode {
	private List<StatementNode> statements = new ArrayList<StatementNode>();
	public ElseNode(List<StatementNode> statements) {
		for(var i :statements)
			this.statements.add(i);
	}
	
	public String toString()
	{
		String s = "";
		s += "\n else";
		s += "\n begin";
		for(var i: statements)
		{
		s+= "\n\t" + i;
		}
		s+="\n end";
		return s;
	}

}
