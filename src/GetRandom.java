import java.util.List;
import java.util.Random;

public class GetRandom extends BuiltInFunctionNode {
	public GetRandom() {
		super("getRandom");
		this.isVariadic = false;
	}
	@Override
	public void Execute(List<InterpreterDataType> collection) throws Exception {
		if(collection.size() != 1)
			throw new Exception("Invalid Number of arguments");
		if(collection.get(0) instanceof IntDataType) 
		{
			var r = new Random();
			((IntDataType) collection.get(0)).setValue(r.nextInt());
		}
		else
			throw new Exception("Invalid Data Type to store random int in");
		
	}

}
