package katalon.pages.platform.reports

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import external.enums.IssueFields
import external.enums.WorkItemFields
import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class ReportDefectDialog extends BasePage<ReportDefectDialog>{
	private def jiraBugField = [
		"Issue Type*",
		"Summary*",
		"Description(Optional)",
		"Fix versions(Optional)",
		"Priority(Optional)",
		"Labels(Optional)",
		"Environment(Optional)",
		"Assignee(Optional)"
	]

	private def adoBugField = [
		"Iteration Path*",
		"Work Item Type*",
		"Title*",
		"State*",
		"Description(Optional)",
		"Repro Steps(Optional)",
		"System Info(Optional)",
		"Priority(Optional)",
		"Severity(Optional)",
		"Value Area*"
	]

	private static final String DEFAULT_ISSUE_TYPE = "Bug"

	private def dialogText = { String text -> xpath("//*[@role='dialog']//*[text()='$text']") }
	private def fieldInput = { String text -> xpath("//*[contains(@id,'create-new-defect')]//*[./*[./span][contains(.,'$text')]]//*[self::input|self::textarea]") }
	private def dialogButton = { String text -> xpath("//*[@role='dialog']//button[text()='$text']") }
	private def linkExistingOption = { String text -> xpath("//*[@role='listbox']//a[text()='$text']") }
	private def title = xpath("//*[contains(text(),'Report Defect')]")
	private def currentProject = xpath("//*[./*[text()='Project']]//input")
	private def projectOption = { String text -> xpath("//*[@role='listbox']//*[@role='option']//*[text()='$text']") }
	private def linkToExistingDefectTab = css("button[id*='link-existing-defect']")
	private def createDefectTab = css("button[id*='create-new-defect']")
	private def linkExistingTab = css("button[id*='link-existing-defect']")
	private def linkExistingInput = css("*[id*='link-existing-defect'] input")
	private def linkBtn = dialogButton("Link")
	private def cancelBtn = dialogButton("Cancel")
	private def createBtn = dialogButton("Create")
	private def saveAndCreateAnotherBtn = dialogButton("Save & Create Another")
	private def testCaseName = xpath("//*[@role='dialog']//strong[text()]")
	private def linkExistingListFirstOption = xpath("//*[@role='option']//a[text()]")
	private def noOptionText = xpath("//*[@role='listbox']//*[text()='No option']")
	private def createBtnInLinkExisting = xpath("//*[@role='listbox']//button[text()]")

	// Action
	public ReportDefectDialog clickCreateDefectTab() {
		WebUI.click(createDefectTab)
		return this
	}

	public ReportDefectDialog clickLinkExistingTab() {
		WebUI.click(linkExistingTab)
		return this
	}

	public ReportDefectDialog clickLinkExistingInput() {
		WebUI.click(linkExistingInput)
		return this
	}

	public ReportDefectDialog inputLinkExisting(String text) {
		WebUI.sendKeys(linkExistingInput, text)
		return this
	}

	public ReportDefectDialog clickLinkBtn() {
		WebUI.click(linkBtn)
		return this
	}

	public ReportDefectDialog clickCreateBtn() {
		WebUI.click(createBtn)
		return this
	}

	public ReportDefectDialog inputSummary(String name) {
		WebUI.sendKeys(fieldInput("Summary"), name)
		return this
	}

	public ReportDefectDialog inputTitle(String name) {
		WebUI.sendKeys(fieldInput("Title"), name)
		return this
	}

	public ReportDefectDialog clickFirstLinkExistingOption() {
		WebUI.click(linkExistingListFirstOption)
		return this
	}

	public ReportDefectDialog selectProject(String name) {
		WebUI.scrollToElement(currentProject, GlobalVariable.sleepSomeTime)
		WebUI.click(currentProject)
		WebUI.click(projectOption(name))
		return this
	}

	// Verify
	public ReportDefectDialog verifyDialogDisplayed() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(dialogText("Link to test Result"))
		WebUI.verifyElementVisible(testCaseName)
		WebUI.verifyElementVisible(currentProject)
		WebUI.verifyElementVisible(createDefectTab)
		WebUI.verifyElementVisible(linkToExistingDefectTab)
		WebUI.verifyElementClickable(cancelBtn)
		WebUI.verifyElementClickable(linkBtn)
		return this
	}

	public ReportDefectDialog verifyLinkToExistingJiraDefectDisplayed() {
		WebUI.verifyMatch(WebUI.getAttribute(linkToExistingDefectTab, "aria-selected"), "true", false)
		WebUI.verifyElementVisible(dialogText("Jira Issues"))
		WebUI.verifyElementAttributeValue(linkExistingInput, "placeholder", "Select Issue ID", GlobalVariable.smallSleepTime)
		return this
	}

	public ReportDefectDialog verifyListIssueOptionIsDisplayed() {
		WebUI.click(linkExistingInput)
		WebUI.verifyElementVisible(linkExistingListFirstOption)
		return this
	}

	public ReportDefectDialog verifyLinkToExistingJiraOptionDisplayed() {
		WebUI.verifyElementVisible(createBtnInLinkExisting)
		WebUI.verifyElementText(createBtnInLinkExisting, "+ Create new issue")
		return this
	}

	public ReportDefectDialog verifyLinkToExistingAdoDefectDisplayed() {
		WebUI.verifyMatch(WebUI.getAttribute(linkToExistingDefectTab, "aria-selected"), "true", false)
		WebUI.verifyElementVisible(dialogText("Azure DevOps Work Items"))
		WebUI.verifyElementAttributeValue(linkExistingInput, "placeholder", "Select Work Item ID", GlobalVariable.smallSleepTime)
		return this
	}

	public ReportDefectDialog verifyLinkToExistingAdoOptionDisplayed() {
		WebUI.verifyElementVisible(createBtnInLinkExisting)
		WebUI.verifyElementText(createBtnInLinkExisting, "+ Create new work item")
		return this
	}

	private ReportDefectDialog verifyFieldsDisplayed(List<String> fields) {
		for (field in fields) {
			def to = fieldInput(field)
			if(!field.contains("Optional")) {
				WebUI.scrollToElement(to, GlobalVariable.sleepSomeTime)
				WebUI.verifyElementVisible(to)
			} else {
				try {
					WebUI.scrollToElement(to, GlobalVariable.smallSleepTime)
					WebUI.verifyElementVisible(to)
				} catch (Exception e) {}
			}
		}
	}

	public ReportDefectDialog verifyCreateJiraDefectDisplayed() {
		WebUI.verifyMatch(WebUI.getAttribute(createDefectTab, "aria-selected"), "true", false)
		verifyFieldsDisplayed(jiraBugField)
		WebUI.verifyElementAttributeValue(fieldInput(IssueFields.ISSUE_TYPE.getValue()), "value", DEFAULT_ISSUE_TYPE, GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(IssueFields.REPORTER.getValue()), "value", GlobalVariable.smallSleepTime)

		WebUI.verifyElementClickable(cancelBtn)
		WebUI.verifyElementClickable(createBtn)
		WebUI.verifyElementClickable(saveAndCreateAnotherBtn)
		return this
	}

	public ReportDefectDialog verifyCreateAdoDefectDisplayed() {
		WebUI.verifyMatch(WebUI.getAttribute(createDefectTab, "aria-selected"), "true", false)
		verifyFieldsDisplayed(adoBugField)
		WebUI.verifyElementAttributeValue(fieldInput(WorkItemFields.WORK_ITEM_TYPE.getValue()), "value", DEFAULT_ISSUE_TYPE, GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.ITERATION_PATH.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.DESCRIPTION.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.REPRO_STEPS.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.SYSTEM_INFO.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.PRIORITY.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.SEVERITY.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.VALUE_AREA.getValue()), "value", GlobalVariable.smallSleepTime)
		WebUI.verifyElementHasAttribute(fieldInput(WorkItemFields.STATE.getValue()), "value", GlobalVariable.smallSleepTime)

		WebUI.verifyElementClickable(cancelBtn)
		WebUI.verifyElementClickable(createBtn)
		WebUI.verifyElementClickable(saveAndCreateAnotherBtn)
		return this
	}
}
