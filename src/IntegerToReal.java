import java.util.List;

public class IntegerToReal extends BuiltInFunctionNode {
	public IntegerToReal()
	{
		super("integerToReal");
		this.isVariadic = false;
	}

	@Override
	public void Execute(List<InterpreterDataType> collection) throws Exception {
		if(collection.size() != 2)
		{
			throw new Exception("Invalid number of arguments");
		}
		if(collection.get(0) instanceof IntDataType && collection.get(1) instanceof FloatDataType) { //make sure it is a float data type
			int num = ((IntDataType) collection.get(0)).getValue();
				((FloatDataType) collection.get(1)).setValue((float) num);
		}
		else
				throw new Exception("Invalid Data Type to call function on");
		}

}
