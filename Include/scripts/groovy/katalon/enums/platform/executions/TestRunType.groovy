package katalon.enums.platform.executions

public enum TestRunType {
	ALL(""),
	AUTOMATED("Automated"),
	MANUAL("Manual");

	String value;

	TestRunType(String value){
		this.value = value
	}

	public String getValue() {
		return this.value
	}
}
