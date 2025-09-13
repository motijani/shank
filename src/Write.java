import java.util.List;

public class Write extends BuiltInFunctionNode {
	public Write()
	{
		super("write");
		this.isVariadic = true;
	}
	@Override
	public void Execute(List<InterpreterDataType> collection) {
		for(var i: collection)
		{
			System.out.println(i.toString() + " ");
		}
		
	}

}
