
public class AssignmentNode extends StatementNode {
	
	private VariableReferenceNode varName;
	private Node expression;
	public AssignmentNode(VariableReferenceNode nameNode, Node exp) {
		this.varName = nameNode;
		this.expression = exp;
	}

	@Override
	public String toString() {
		return varName.toString() + ":= " + expression.toString();
	}

}
