package katalon.enums.platform.admin

public enum IntegrationTypeEnum {
	GITHUB("GitHub"),
	ADO("Azure DevOps"),
	AZURE_REPO("Azure Repos"),
	JIRA("Jira")
	

	String value

	IntegrationTypeEnum(String value){
		this.value = value
	}

	public String getValue(){
		return this.value
	}
}
