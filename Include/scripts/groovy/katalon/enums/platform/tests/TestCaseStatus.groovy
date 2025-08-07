package katalon.enums.platform.tests

public enum TestCaseStatus {
	DRAFT("Draft"),
	READY_TO_REVIEW("Ready To Review"),
	IN_REVIEW("In Review"),
	PUBLISHED("Published"),
	INACTIVE("Inactive");

	String value

	TestCaseStatus(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}