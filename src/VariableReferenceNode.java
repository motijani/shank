
public class VariableReferenceNode extends Node {

	private String varName;
	public VariableReferenceNode(String varName) {
		this.varName = varName;
	}

	@Override
	public String toString() {
		return this.varName;
	}

}
