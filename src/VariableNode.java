
public class VariableNode extends Node {
	private String name;
	private Boolean isConstant;
	public enum Type{
		INTEGER, REAL
	}
	private Type nodeType;
	private Node vNode;
	
	/**
	 * A Variable node class
	 * @param name the name of the variable	
	 * @param type the enum type 
	 * @param node the node type
	 * @param constant t/f if the variable is constant
	 */
	public VariableNode(String name, Type type, Node node, Boolean constant)
	{
		this.name = name;
		this.nodeType = type;
		this.vNode = node;
		this.isConstant = constant;
	}
	
	public String toString()
	{
		return "Name: " + name + " Type: " + nodeType.toString() + " Value: " + vNode.toString() +
				" Constant: " + isConstant;
	}
	
	public String name() {
		return this.name;
	}
	
}
