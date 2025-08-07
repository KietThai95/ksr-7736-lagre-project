package katalon.enums.platform.manualtest

public enum TestRunStatus {
	PASSED("circle-check"),
	FAILED("circle-xmark"),
	RUNNING("spinner-third"),
	INCOMPLETE("spinner-third"),
	NOT_STARTED("circle-dashed")

	String value

	TestRunStatus(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}
