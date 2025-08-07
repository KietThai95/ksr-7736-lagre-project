package katalon.enums.platform.executions

public enum TestRunStatus {
	ALL(""),
	RUNNING("Running"),
	PASSED("Passed"),
	FAILED("Failed"),
	IMPORTING("Importing"),
	TERMINATED("Terminate"),
	CANCELLED("Cancelled"),
	NOT_STARTED("Not Started"),
	INCOMPLETE("Incomplete")

	String value

	TestRunStatus(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}
