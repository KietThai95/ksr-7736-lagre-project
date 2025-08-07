package external.enums

public enum WorkItemFields {
	ITERATION_PATH("Iteration Path"),
	WORK_ITEM_TYPE("Work Item Type"),
	TITLE("Title"),
	STATE("State"),
	DESCRIPTION("Description"),
	REPRO_STEPS("Repro Steps"),
	SYSTEM_INFO("System Info"),
	PRIORITY("Priority"),
	SEVERITY("Severity"),
	VALUE_AREA("Value Area");

	private String value

	WorkItemFields(String value) {
		this.value = value
	}

	public String getValue() {
		return value
	}
}
