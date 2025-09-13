import java.util.List;

public class SquareRoot extends BuiltInFunctionNode {
	public SquareRoot()
	{	
		super("squareRoot");
		this.isVariadic = false;
	}
	@Override
	public void Execute(List<InterpreterDataType> collection) throws Exception {
		if(collection.size() != 2)
		{
			throw new Exception("Invalid number of arguments");
		}
		if(collection.get(0) instanceof FloatDataType) { //make sure it is a float data type
			float num = ((FloatDataType) collection.get(0)).getValue();
				((FloatDataType) collection.get(1)).setValue((float) Math.pow(num, 0.5F));
		}
		else
				throw new Exception("Invalid Data Type to call square root on");
		}

}
