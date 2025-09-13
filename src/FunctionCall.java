import java.util.ArrayList;
import java.util.List;

public class FunctionCall extends StatementNode {
	private String funcName;
	private List<Node> parameters = new ArrayList<Node>();

	public FunctionCall(String funcName, List<Node> params)
	{
		this.funcName = funcName;
		for(var i:params)
		{
			parameters.add(i);
		}
	}
	
	@Override
	public String toString() {
		String s = funcName + " ";
		for(var i = 0; i < parameters.size(); i++)
		{	
			if(i <= parameters.size() - 2)
				s+= parameters.get(i) + ",";
			else
				s+= parameters.get(i);
		}
		return s;
	}

}
