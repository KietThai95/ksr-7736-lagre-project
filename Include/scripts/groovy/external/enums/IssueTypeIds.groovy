package external.enums

public enum IssueTypeIds {
	BUG(10007),
	TASK(10005),
	STORY(10004),
	EPIC(10000);

	Number value

	IssueTypeIds(Number value) {
		this.value = value
	}

	public Number getValue() {
		return value;
	}
}

public enum IssueTypeStrings {
	BUG("Bug"),
	TASK("Task"),
	STORY("Story"),
	EPIC("Epic");

	String value

	IssueTypeStrings(String value) {
		this.value = value
	}

	public String getValue() {
		return value;
	}
}