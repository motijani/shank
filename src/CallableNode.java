import java.util.ArrayList;
import java.util.List;

public abstract class CallableNode extends Node{
	
	private String funcName;
	protected List<VariableNode> parameters = new ArrayList<VariableNode>();
	
	public CallableNode(String name) {
		this.setFuncName(name);
	}

	/**
	 * @return the funcName
	 */
	public String getFuncName() {
		return funcName;
	}

	/**
	 * @param funcName the funcName to set
	 */
	public void setFuncName(String funcName) {
		this.funcName = funcName;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return null;
	}

}
