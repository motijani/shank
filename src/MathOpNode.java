
public class MathOpNode extends Node {
	public final Node leftOperand;
	public final Node rightOperand;
	public final OPERATIONS operation;

	public enum OPERATIONS{
		ADD, SUBTRACT, MULTIPLY, DIVIDE, MOD
	}
	
	public MathOpNode(OPERATIONS op, Node leftOp, Node rightOp)
	{
		//Assigning the field variables to the passed values
		this.leftOperand = leftOp;
		this.rightOperand = rightOp;
		this.operation = op;
	}

	@Override
	public String toString() {
		return  leftOperand.toString()+ " " + operation + " " + rightOperand.toString() + " ";
	}

}
