package external.enums

public enum ReleaseStatusTypes {
	UNRELEASED("unreleased"),
	RELEASED("released");

	String value

	ReleaseStatusTypes(String value) {
		this.value = value
	}

	public String getValue() {
		return value;
	}
}
