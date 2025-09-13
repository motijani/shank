
public class IntegerNode extends Node {
	private int number;//initializing the field variable
	
	/**
	 * Constructor to assign field number value
	 * @param number value to be assigned
	 */
	public IntegerNode(int number) {
		this.number = number;
	}
	
	/**
	 * 
	 * @return the integer value of the number
	 */
	public int getNumber()
	{
		return number;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return String.valueOf(number);
	}

}
