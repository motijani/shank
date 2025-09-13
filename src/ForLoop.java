import java.util.ArrayList;
import java.util.List;

public class ForLoop extends StatementNode{
	private VariableReferenceNode varReference;
	private Node start;
	private Node end;
	private List<StatementNode> statements = new ArrayList<StatementNode>();
	
	/**
	 * This constructor holds a for loop
	 * @param reference the counter variable
	 * @param start the starting integer value
	 * @param end the ending integer value
	 * @param statements the list of statements within the for loop
	 */
	public ForLoop(VariableReferenceNode reference, Node start, Node end, List<StatementNode> statements) {
		this.varReference = reference;
		this.start = start;
		this.end = end;
		for(var i: statements)
		{
			this.statements.add(i);
		}
	}
	
	@Override
	public String toString()
	{
		String s = " ";
		s += "for " + varReference + " from " + start.toString() + " to " + end.toString();
		s += "\n\t begin";
		for(var i: statements)
		{
			s += " \n\t\t" + i.toString();
		}
		s+= "\n\t end";
		return s;
	}

}
