package katalon.enums.platform.executions

public enum TestRunAttribute {
	START_TIME("StartTime"),
	STATUS("Status"),
	CREATOR("Creator"),
	TEST_RUN_NAME("TestRunName"),
	TEST_RUN_TYPE("TestRunType"),
	TEST_CASE_COUNT("TestCasesCount"),
	DEVICE_COUNT("DeviceCount"),
	TEST_RUN_TIME("TestRunTime");

	String value;

	TestRunAttribute(String value) {
		this.value = value
	}

	public String getValue() {
		return this.value
	}
}

public enum TestRunAttributeNumber {
	START_TIME,
	STATUS,
	CREATOR,
	TEST_RUN_NAME,
	TEST_RUN_TYPE,
	TEST_CASE_COUNT,
	DEVICE_COUNT,
	TEST_RUN_TIME;
}