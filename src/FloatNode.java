
public class FloatNode extends Node {
	private float number;
	
	/**
	 * Floating number constructor to assign value
	 * @param number the float value of the number
	 */
	public FloatNode(float number) {
		this.number = number;
	}
	
	/**
	 * 
	 * @return the float value of the number
	 */
	public float getNumber()
	{
		return number;
	}

	@Override
	public String toString() {
		return String.valueOf(number);
	}

}
