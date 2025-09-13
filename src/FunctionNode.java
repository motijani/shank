import java.util.ArrayList;

public class FunctionNode extends CallableNode {
	ArrayList<VariableNode> constants = new ArrayList<VariableNode>();
	ArrayList<VariableNode> variables = new ArrayList<VariableNode>();
	ArrayList<StatementNode> statements = new ArrayList<StatementNode>();
	
	public FunctionNode(String functionName)
	{
		super(functionName);
	}
	
	public String toString()
	{
		String s = "";
		s += " Method name: " + this.getFuncName();
		s += "\n Parameters: ";
		for(var i: parameters)
		{
			s += "\n \t"+i.toString();
		}
		s += "\n Constants: ";
		for(var i: constants)
		{
			s += "\n \t"+i.toString();
		}
		s += "\n Variables: ";
		for(var i: variables)
		{
			s += "\n \t"+i.toString();
		}
		s += "\n Statements: ";
		for(var i: statements)
		{
			s += "\n "+i.toString();
		}
		return s;
		
	}
}
