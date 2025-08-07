package katalon.enums.platform.admin

public enum FeatureEnum {
	HOME("Dashboard-InformationBoard-Messages-UserActivities"),
	PLANNING("Milestone-Requirements-TestStrategy"),
	TESTS("TestCases-TestSuites-JourneyMaps"),
	RESOURCES ("TestObjects-TestEnvironments-TestData-API-MobileApplications-ResourceTags"),
	EXECUTIONS ("Executions"),
	REPORTS ("Reports-TestRunList"),
	ACCOUNT ("AccountGeneral-Subscription-LicenseUtilization"),
	ORGANIZATION ("OrgManagement-PortfolioManagement-UserManagement"),
	SYSTEM ("SystemGeneral-Permission-SystemTags-SystemConfig-SystemIntegration"),
	PROJECT ("ProjectGeneral-ProjectMember-ScriptRepo-ProjectConfig-ProjectIntegration")

	String value

	FeatureEnum(String value){
		this.value = value
	}

	public String getValue(){
		return this.value
	}
}