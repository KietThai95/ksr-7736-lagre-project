package katalon.enums.platform.executions

public enum VisualTestingStatus {
	ALL(""),
	PASSED("Passed"),
	FAILED("Failed"),
	UNRESOLVED("Unresolved"),
	NOT_STARTED("Not Started")

	String value

	VisualTestingStatus(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}
