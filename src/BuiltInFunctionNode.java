import java.util.List;

public abstract class BuiltInFunctionNode extends CallableNode{
	public BuiltInFunctionNode(String name) {
		super(name);
	}

	public Boolean isVariadic = false;	
	
	public abstract void Execute(List<InterpreterDataType> collection) throws Exception;
}
