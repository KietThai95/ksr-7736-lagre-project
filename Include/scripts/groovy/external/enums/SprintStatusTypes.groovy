package external.enums

public enum SprintStatusTypes {
	FUTURE("future"),
	ACTIVE("active"),
	CLOSED("closed");

	String value

	SprintStatusTypes(String value) {
		this.value = value
	}

	public String getValue() {
		return value;
	}
}
