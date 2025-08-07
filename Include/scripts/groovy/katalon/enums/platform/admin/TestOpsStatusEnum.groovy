package katalon.enums.platform.admin

public enum TestOpsStatusEnum {
	IN_PROGRESS("In Progress"),
	TO_DO("To Do"),
	RESOLVED("Resolved"),
	CANCEL("Cancel")

	String value

	TestOpsStatusEnum(String value){
		this.value = value
	}

	public String getValue(){
		return this.value
	}
}

