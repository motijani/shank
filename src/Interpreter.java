
public class Interpreter {

	public float Resolve(Node node) throws Exception
	{
		if(node instanceof FloatNode)
		{
			return ((FloatNode) node).getNumber();
		}
		else if(node instanceof IntegerNode)
		{
			return (float) ((IntegerNode) node).getNumber();
		}
		else if(node instanceof MathOpNode)
		{
			//We call resolve on the left and right nodes and perform the operations
			float leftOp = Resolve(((MathOpNode)node).leftOperand);
			float rightOp = Resolve(((MathOpNode)node).rightOperand);
			switch(((MathOpNode)node).operation)
			{
			case ADD: return leftOp + rightOp;
			case DIVIDE: return leftOp / rightOp;
			case MULTIPLY: return leftOp * rightOp;
			case SUBTRACT: return leftOp - rightOp;
			case MOD: return leftOp % rightOp;

			
			}

		}
		
		throw new Exception("Error interpreting parsed expression");

	}

}
