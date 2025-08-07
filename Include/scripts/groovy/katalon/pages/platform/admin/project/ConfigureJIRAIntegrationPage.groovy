package katalon.pages.platform.admin.project

import org.apache.commons.text.CaseUtils

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.PriorityEnum
import katalon.enums.platform.admin.SeverityEnum
import katalon.enums.platform.admin.TestOpsStatusEnum

public class ConfigureJIRAIntegrationPage extends ConfigureADOIntegrationPage {
	private def drpProject = id("alm.jira.integration.configuration.step1.select.project")
	private def radJiraResolution = css("input[type='radio'][value='RESOLUTION']")
	private def radJiraStatus = css("input[type='radio'][value='STATUS']")
	
	public ConfigureJIRAIntegrationPage selectProject(String projectName) {
		WebUI.click(drpProject)
		WebUI.click(optionItem(projectName))
		waitForPageLoad()
		return this
	}
	
	public ConfigureJIRAIntegrationPage mapJiraPriorityToTestOpsPriority(String fromJira, PriorityEnum toTestOps) {
		mapALMToTestOps('4', "Jira Priority", fromJira, CaseUtils.toCamelCase(toTestOps.toString(), true))
		return this
	}

	public ConfigureJIRAIntegrationPage mapJiraStatusToTestOpsStatusyInStep5(String fromJira, TestOpsStatusEnum toTestOps) {
		mapALMToTestOps('5', "Jira Status", fromJira, toTestOps.getValue())
		return this
	}

	public ConfigureJIRAIntegrationPage mapJiraSeverityToTestOpsSeverity(String fromJira, SeverityEnum toTestOps) {
		mapALMToTestOps('6', "Jira Severity", fromJira, CaseUtils.toCamelCase(toTestOps.toString(), true))
		return this
	}

	public ConfigureJIRAIntegrationPage mapJiraStatusToTestOpsStatusyInStep6(String fromJira, TestOpsStatusEnum toTestOps) {
		mapALMToTestOps('6', "Jira Status", fromJira, toTestOps.getValue())
		return this
	}
	
	public ConfigureJIRAIntegrationPage mapJiraResolutionsToTestOpsStatusyInStep6(String fromJira, TestOpsStatusEnum toTestOps) {
		mapALMToTestOps('6', "Jira Resolutions", fromJira, toTestOps.getValue())
		return this
	}
	
	public ConfigureJIRAIntegrationPage checkJiraResolutionRadio() {
		checkElement(radJiraResolution)
		return this
	}
	
	public ConfigureJIRAIntegrationPage checkJiraStatusRadio() {
		checkElement(radJiraStatus)
		return this
	}
}
