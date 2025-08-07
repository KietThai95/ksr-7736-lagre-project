package katalon.enums.platform.tests

public enum ImportTestCasesStep {
	UPLOAD_CSV("Upload CSV"),
	FIELD_MAPPING("Field Mapping"),
	VALUE_MAPPING("Value Mapping"),
	PREVIEW("Preview"),

	String value

	ImportTestCasesStep(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}