package katalon.pages.platform.admin.project

import org.apache.commons.text.CaseUtils

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.PriorityEnum
import katalon.enums.platform.admin.SeverityEnum
import katalon.enums.platform.admin.TestOpsStatusEnum
import katalon.fw.lib.BasePage
import katalon.pages.platform.admin.organization.AddUserPopup



public class ConfigureADOIntegrationPage extends BasePage<ConfigureADOIntegrationPage> {
	private def saveButton = id("main_layout.button.secondary.action")
	private def cancelButton = id("main_layout.button.cancel")
	private def proceedButton = id("main_layout.button.action")
	private def breadcrumTitle = {String name -> xpath("//li[@class='MuiBreadcrumbs-li']/span[text()='Configure Azure DevOps Integration: $name']")}
	private def projectDropdown = id("alm.ADO.integration.configuration.step1.select.project")
	private def descriptionTextbox = id("alm.ADO.integration.configuration.step1.description")
	private def teamDropdown = id("alm.ADO.integration.configuration.step1.select.teams")
	protected def optionItem = {String text -> xpath("//li[@role='option'][./p[text()='$text']]")}
	private def requirementCheckboxText = xpath("//p[contains(text(),'Step 2')]/following-sibling::div//span[contains(text(),'Pull Requirements')]")
	private def requirementCheckbox = xpath("//p[contains(text(),'Step 2')]/following-sibling::div//span[contains(text(),'Pull Requirements')]/..//input")
	private def bugMappingCheckboxText = xpath("//p[contains(text(),'Step 2')]/following-sibling::div//span[contains(text(),'Bug Mapping')]")
	private def bugMappingCheckbox = xpath("//p[contains(text(),'Step 2')]/following-sibling::div//span[contains(text(),'Bug Mapping')]/..//input")
	private def adoBoardRadio = xpath("//input[@value='ADO_BOARD']/..")
	private def adoBoardRadioTooltip = xpath("//input[@value='ADO_BOARD']/ancestor::div[@aria-label]")
	private def errorMessage = xpath("//*[local-name()='svg'][@data-icon='circle-exclamation']/following-sibling::p")
	private def mappingDrodown = {String stepName, String mappingName, String ADOTest -> xpath("//p[contains(text(),'$stepName')]/../div//p[text()='$mappingName']/../following-sibling::div/div/div[text()='$ADOTest']/following-sibling::div//*[@role='combobox']")}
	private def tierDropdownRelease = xpath("//p[text()='Release']/../following-sibling::div//div[@role='combobox']")
	private def tierDropdownSprint = xpath("//p[text()='Sprint']/../following-sibling::div//div[@role='combobox']")
	private def releaseDateDropdwon = {String number -> xpath("(//div[./*[contains(text(),'Release Date for Requirement')]]/following-sibling::div//div[@role='combobox'])[$number]")}
	private def dropdownItem = {String value -> css("li[role='option'][data-value='$value']")}

	public ConfigureADOIntegrationPage clickCancelButton() {
		WebUI.click(cancelButton)
		return this
	}

	public ConfigureADOIntegrationPage clickSaveButton() {
		WebUI.click(saveButton)
		return this
	}

	public ConfigureADOIntegrationPage clickProceedButton() {
		WebUI.click(proceedButton)
		return this
	}

	public ConfigureADOIntegrationPage verifyTitle(String integrationName) {
		WebUI.verifyElementVisible(breadcrumTitle(integrationName))
		return this
	}

	public ConfigureADOIntegrationPage selectProject(String projectName) {
		WebUI.click(projectDropdown)
		WebUI.click(optionItem(projectName))
		waitForPageLoad()
		return this
	}

	public ConfigureADOIntegrationPage selectSprintADOTeamBoardOption() {
		verifyADOTeamBoardRadioEnabled()
		WebUI.click(adoBoardRadio)
		return this
	}

	public ConfigureADOIntegrationPage clickTeamDropdown() {
		WebUI.click(teamDropdown)
		return this
	}

	public ConfigureADOIntegrationPage selectTeam(String teamName) {
		if(!isTeamSelected(teamName)) {
			click(optionItem(teamName))
		}

		return this
	}

	public ConfigureADOIntegrationPage unSelectTeam(String teamName) {
		if(isTeamSelected(teamName)) {
			click(optionItem(teamName))
		}
		return this
	}

	public ConfigureADOIntegrationPage selectPullRequirementOption() {
		WebUI.waitForElementVisible(requirementCheckbox, 10)
		checkElement(requirementCheckbox)
		return this
	}

	public AddUserPopup unselectPullRequirementOption() {
		WebUI.waitForElementVisible(requirementCheckbox, 10)
		uncheckElement(requirementCheckbox)
		return this
	}

	public ConfigureADOIntegrationPage selectBugMappingOption() {
		WebUI.waitForElementVisible(bugMappingCheckbox, 10)
		checkElement(bugMappingCheckbox)
		return this
	}

	public ConfigureADOIntegrationPage unselectBugMappingOption() {
		WebUI.waitForElementVisible(bugMappingCheckbox, 10)
		uncheckElement(bugMappingCheckbox)
		return this
	}

	public ConfigureADOIntegrationPage mapADOPriorityToTestOpsPriority(String fromADO, PriorityEnum toTestOps) {
		mapALMToTestOps('4', "ADO Priority", fromADO, CaseUtils.toCamelCase(toTestOps.toString(), true))
		return this
	}

	public ConfigureADOIntegrationPage mapADOStateToTestOpsStatusyInStep5(String fromADO, TestOpsStatusEnum toTestOps) {
		mapALMToTestOps('5', "ADO State", fromADO, toTestOps.getValue())
		return this
	}

	public ConfigureADOIntegrationPage mapADOSeverityToTestOpsSeverity(String fromADO, SeverityEnum toTestOps) {
		mapALMToTestOps('6', "ADO Severity", fromADO, CaseUtils.toCamelCase(toTestOps.toString(), true))
		return this
	}

	public ConfigureADOIntegrationPage mapADOStateToTestOpsStatusyInStep6(String fromADO, TestOpsStatusEnum toTestOps) {
		mapALMToTestOps('6', "ADO State", fromADO, toTestOps.getValue())
		return this
	}

	public ConfigureADOIntegrationPage selectTierForRelease(int tierNumber) {
		WebUI.click(tierDropdownRelease)
		WebUI.click(dropdownItem(tierNumber.toString()))
		return this
	}

	public ConfigureADOIntegrationPage selectTierForSprint(int tierNumber) {
		WebUI.click(tierDropdownSprint)
		WebUI.click(dropdownItem(tierNumber.toString()))
		return this
	}

	public ConfigureADOIntegrationPage selectReleaseDateDropdown(int dropdownNumber, String itemName) {
		WebUI.click(releaseDateDropdwon(dropdownNumber.toString()))
		WebUI.click(dropdownItem(itemName))
		return this
	}

	public ConfigureADOIntegrationPage verifyStep1Text(String integrationName) {
		WebUI.verifyElementVisible(text("Before starting, ensure you have access to your Azure DevOps project and a clear understanding of ADO Objects."))
		WebUI.verifyElementVisible(xpath("//p[string()='Step 1: Select ADO Project and Team from $integrationName Integration']"))
		WebUI.verifyElementVisible(text("Includes selecting an Azure DevOps project and team for syncing work items with Katalon."))
		WebUI.verifyElementVisible(text("Omits explicit mention of mapping options depending on project configuration, as it’s implied in the context of mapping."))
		WebUI.verifyElementVisible(text("Retains the emphasis on the benefits of proper mapping and the risks of misalignment."))
		return this
	}

	public ConfigureADOIntegrationPage verifyStep2Text() {
		WebUI.verifyElementVisible(text("Step 2: Integration Options with Azure DevOps"))
		WebUI.verifyElementVisible(text("Customize the sync between Katalon TestOps and Azure DevOps to align with your workflow, ensuring traceability between test cases, requirements, and bugs."))
		WebUI.verifyElementText(requirementCheckboxText, "Pull Requirements (enable generation of test cases from requirements and links requirements with test cases for traceability)")
		WebUI.verifyElementText(bugMappingCheckboxText, "Bug Mapping (Pull bugs from ADO)")
		return this
	}

	public ConfigureADOIntegrationPage verifyStep3Text() {
		WebUI.verifyElementVisible(text("Step 3: Map Iteration Path to Release and Sprint"))
		WebUI.verifyElementVisible(text("Base on your selected project and mapped iteration paths, the system will generate release and sprints."))
		WebUI.verifyElementVisible(text("Review the list to confirm that each release and sprint aligns with the iteration paths you’ve mapped. This step ensures that all configurations are accurate before proceeding."))
		return this
	}

	public ConfigureADOIntegrationPage verifyStep4Text() {
		WebUI.verifyElementVisible(text("Step 4: Common Fields and Values Mapping"))
		WebUI.verifyElementVisible(text("Review Field Mapping"))
		WebUI.verifyElementVisible(text("Mapping Priority is essential for effective issue prioritization and resource allocation. Priority reflects urgency (e.g., High, Medium, Low)"))
		WebUI.verifyElementVisible(text("Consistent mapping ensures clear prioritization and resource efficiency. Without alignment, workflows may become inefficient."))
		return this
	}

	public ConfigureADOIntegrationPage verifyStep5Text() {
		WebUI.verifyElementVisible(text("Step 5: Requirement Fields and Value Mapping"))
		WebUI.verifyElementVisible(text("Select up to three date fields to set the Release Date, where the system will use the first available date in your order of selection."))
		WebUI.verifyElementVisible(text("Select work item type that you want to integrate/define as TestOps Requirements."))
		return this
	}

	public ConfigureADOIntegrationPage verifyStep6Text() {
		WebUI.verifyElementVisible(text("Step 6: Bug Fields and Values Mapping"))
		WebUI.verifyElementVisible(text("Map bug severity to categorize issues by impact and align bug states (e.g., New, Active, Resolved) to sync lifecycles between ADO and TestOps, ensuring consistent tracking and prioritization."))
		return this
	}

	public ConfigureADOIntegrationPage verifyTeamDropdownDisabled() {
		WebUI.verifyElementAttributeValue(teamDropdown, "aria-disabled", "true", 5)
		return this
	}

	public ConfigureADOIntegrationPage verifyTeamDropdownEnable() {
		WebUI.verifyElementVisible(teamDropdown)
		return this
	}

	public ConfigureADOIntegrationPage verifyProjectDropdownVisible() {
		WebUI.verifyElementVisible(projectDropdown)
		return this
	}

	public ConfigureADOIntegrationPage verifyDescriptionTextboxVisible() {
		WebUI.verifyElementVisible(descriptionTextbox)
		return this
	}

	public ConfigureADOIntegrationPage verifyADOTeamBoardRadioDisabled() {
		WebUI.verifyElementHasAttribute(adoBoardRadio, "aria-disabled", 5)
		WebUI.verifyElementAttributeValue(adoBoardRadioTooltip, "aria-label", "Select Team in Step 1 to enable this option.", 5)
		return this
	}

	public ConfigureADOIntegrationPage verifyADOTeamBoardRadioEnabled() {
		WebUI.verifyElementNotHasAttribute(adoBoardRadio, "aria-disabled", 5)
		return this
	}

	public ConfigureADOIntegrationPage verifyErrorMessage(String message) {
		WebUI.verifyElementText(errorMessage, message)
		return this
	}

	public ConfigureADOIntegrationPage waitForPageLoad(){
		waitUntilElementInvisibleWithWebDriverWait(css("[role='progressbar']"), 30)
		return this
	}

	private boolean isTeamSelected(String teamName) {
		WebUI.waitForElementVisible(optionItem(teamName), 10)
		return WebUI.getAttribute(optionItem(teamName), "aria-selected").equals("true") ? true : false
	}

	protected void mapALMToTestOps(String stepNumber, String mappingName, String fromAdo, String toTestOps) {
		WebUI.click(mappingDrodown("Step $stepNumber", mappingName, fromAdo))
		WebUI.click(dropdownItem(toTestOps))
	}
}
