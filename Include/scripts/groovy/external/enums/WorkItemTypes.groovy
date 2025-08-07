package external.enums

public enum WorkItemTypes {
	TASK("Task"),
	EPIC("Epic"),
	FEATURE("Feature"),
	USER_STORY("User Story"),
	BUG("Bug"),
	ISSUE("Issue"),
	TEST_CASE("Test Case"),
	TEST_PLAN("Test Plan"),
	TEST_SUITE("Test Suite"),
	RELEASE("Release"),
	CHANGE_REQUEST("Change Request");

	public String value

	WorkItemTypes(String value) {
		this.value = value
	}

	public String getValue() {
		return this.value
	}
}
