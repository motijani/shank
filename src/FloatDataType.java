public class FloatDataType extends InterpreterDataType {

	private Float value;
	public String toString() {
		return String.valueOf(getValue());
	}

	@Override
	public void FromString(String input) {
		setValue(Float.parseFloat(input));
		
	}

	/**
	 * @return the value
	 */
	public Float getValue() {
		return value;
	}

	/**
	 * @param value the value to set
	 */
	public void setValue(Float value) {
		this.value = value;
	}

}
