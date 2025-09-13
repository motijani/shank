
public class IntDataType extends InterpreterDataType {

	private int value;
	public String toString() {
		return String.valueOf(getValue());
	}

	@Override
	public void FromString(String input) {
		setValue(Integer.parseInt(input));
		
	}

	/**
	 * @return the value
	 */
	public int getValue() {
		return value;
	}

	/**
	 * @param value the value to set
	 */
	public void setValue(int value) {
		this.value = value;
	}

}
