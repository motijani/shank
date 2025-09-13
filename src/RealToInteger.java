import java.util.List;

public class RealToInteger extends BuiltInFunctionNode {
	public RealToInteger()
	{
		super("realToInteger");
		this.isVariadic = false;
	}

	@Override
	public void Execute(List<InterpreterDataType> collection) throws Exception {
		if(collection.size() != 2)
		{
			throw new Exception("Invalid number of arguments");
		}
		if(collection.get(0) instanceof FloatDataType && collection.get(1) instanceof IntDataType) { //make sure it is a float data type
			float num = ((FloatDataType) collection.get(0)).getValue();
				((IntDataType) collection.get(1)).setValue((int) num);
		}
		else
				throw new Exception("Invalid Data Type to call function on");
		}

}
