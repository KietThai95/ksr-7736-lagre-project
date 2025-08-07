package katalon.enums.platform.manualtest

public enum TestCaseStatus {
	PASSED("PASSED"),
	FAILED("FAILED"),
	TODO("TO DO"),
	BLOCKED("BLOCKED"),
	SKIPPED("SKIPPED")

	String value

	TestCaseStatus(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}