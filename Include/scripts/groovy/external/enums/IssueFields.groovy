package external.enums

public enum IssueFields {
	ISSUE_TYPE("Issue Type"),
	SUMMARY("Summary"),
	DESCRIPTION("Description"),
	FIX_VERSION("Fix version"),
	LABELS("Labels"),
	ENVIRONMENT("Environment"),
	ASSIGNEE("Assignee"),
	REPORTER("Reporter");

	String value

	IssueFields(String value) {
		this.value = value
	}

	public String getValue() {
		return this.value
	}
}
