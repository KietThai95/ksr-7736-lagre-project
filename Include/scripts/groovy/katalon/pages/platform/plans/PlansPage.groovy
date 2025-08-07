package katalon.pages.platform.plans

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable
import katalon.fw.lib.BasePage

public class PlansPage extends BasePage<PlansPage>{
	TestObject syncIcon = xpath('//*[@aria-label="Sync"]')
	TestObject currentLine = css("[style*='rgb(0, 0, 255)']")
	TestObject releasedRelease = xpath("//*[contains(@class,'rct-item-content')][.//*[@data-icon='circle-check']]")
	TestObject unreleasedRelease = xpath("//*[contains(@class,'rct-item-content')][.//*[@data-icon='circle']]")
	TestObject activeSprint = id("active-sprint")
	TestObject activeMonth = css(".active-month")
	TestObject tooltipDate = xpath("//*[@role='tooltip']//div[./*[@data-icon='calendar']]")
	TestObject tooltipStatus = css("*[role='tooltip'] div[class*='MuiChip']")
	TestObject tooltipName = xpath("//*[@role='tooltip']//*[text()]")
	TestObject sidebarName = xpath("//div[./button//*[@data-icon='xmark']]//preceding-sibling::span")
	TestObject sidebarDate = xpath("//*[contains(@class,'MuiPaper-root')]//div[./*[@data-icon='calendar']]")
	TestObject sidebarStatus = xpath("(//*[contains(@class,'MuiPaper-root')]//div[./*/*[@data-icon='calendar']]//*[text()])[1]")
	TestObject filterByAssignee = xpath("//*[contains(@class,'MuiPaper-root')]//*[@role='combobox'][.//*[text()='Filter Tester']]")
	TestObject xBtn = xpath("//button[.//*[@data-icon='xmark'] and not(contains(@title,'Clear'))]")
	TestObject openJiraBtn = xpath("//button[.//*[@data-icon='arrow-up-right-from-square']]")
	TestObject todayBtn = btn("Today")
	TestObject changeProject = xpath("//*[./*[@aria-label='Sync']]//input")
	def assignee = { name -> xpath("//*[./a/span[contains(text(),'$name')]]//div[@aria-label]") }
	def sprint = { name -> xpath("//*[contains(@class,'rct-item-content')][not(.//*[@data-icon])]//*[contains(text(),'$name')]") }
	def release = { name -> xpath("//*[contains(@class,'rct-item-content')][.//*[@data-icon]]//*[contains(text(),'$name')]") }
	def requirement = { name -> xpath("//*[contains(@class,'MuiPaper-root')]//a[contains(@aria-label,'$name')][./span]") }
	def reqTCNumber = { name -> xpath("//*[./a[contains(@aria-label,'$name')]]//span[./span[text() = 'Test Cases']]") }
	def sidebarStatusText = { text -> xpath("//*[contains(@class,'MuiPaper-root')]//div[./*/*[@data-icon='calendar']]//*[text()='$text']") }
	def sidebarDateText = { text -> xpath("//*[contains(@class,'MuiPaper-root')]//div[./*[@data-icon='calendar']][.='$text']") }
	def optionName = { text -> xpath("//*[@role='option'][text()='$text']") }
	def monthObj = {month -> xpath("//*[contains(text() ,'$month')]")}

	public PlansPage navigateToPlanPage(String projectId) {
		WebUI.navigateToUrl(GlobalVariable.platformUrl + "project/$projectId/plans")
		return this
	}

	public PlansPage clickSyncButton() {
		WebUI.click(syncIcon)
		return this
	}

	public PlansPage clickCloseSidebarButton() {
		WebUI.click(xBtn)
		return this
	}

	public PlansPage clickOpenJiraButton() {
		WebUI.click(openJiraBtn)
		return this
	}

	public PlansPage hoverSprint(String name = "") {
		WebUI.mouseOver(sprint(name))
		return this
	}

	public PlansPage hoverActiveSprint() {
		WebUI.mouseOver(activeSprint)
		return this
	}

	public PlansPage hoverReleasedRelease() {
		WebUI.mouseOver(releasedRelease)
		return this
	}

	public PlansPage hoverUnreleasedRelease() {
		WebUI.mouseOver(unreleasedRelease)
		return this
	}

	public PlansPage clickSprint(String name = "") {
		WebUI.click(sprint(name))
		return this
	}

	public PlansPage clickRelease(String name = "") {
		WebUI.click(release(name))
		return this
	}

	public PlansPage switchProject(String name) {
		WebUI.click(changeProject)
		WebUI.click(optionName(name))
		return this
	}

	// ------ Verification -------------
	public PlansPage verifyTimeLineDisplayed() {
		WebUI.waitForElementPresent(currentLine, GlobalVariable.sleepSomeTime)
		WebUI.verifyElementVisible(currentLine)
		WebUI.verifyElementVisible(activeMonth)
		WebUI.verifyElementVisible(sprint("DEF Sprint 2"))
		WebUI.verifyElementVisible(release("Release Public Lauch"))
		WebUI.verifyElementVisible(unreleasedRelease)
		return this
	}

	public PlansPage verifyTooltipDisplayed(String name = "") {
		if(!name.isEmpty())
			WebUI.verifyMatch(WebUI.getText(tooltipName), name, false)
		else
			WebUI.verifyElementVisible(tooltipName)
		WebUI.verifyElementVisible(tooltipDate)
		WebUI.verifyElementVisible(tooltipStatus)
		return this
	}

	public PlansPage verifySidebarDisplayed(String name = "") {
		if(!name.isEmpty())
			WebUI.verifyMatch(WebUI.getText(sidebarName), name, false)
		else
			WebUI.verifyElementVisible(sidebarName)
		WebUI.verifyElementVisible(text("REQUIREMENT LIST"))
		WebUI.verifyElementVisible(sidebarDate)
		WebUI.verifyElementVisible(sidebarStatus)
		WebUI.verifyElementVisible(filterByAssignee)
		return this
	}

	public PlansPage verifyRequirementDisplayed(String name = "") {
		if(!WebUI.waitForElementPresent(requirement(name), GlobalVariable.sleepSomeTime))
			return
		WebUI.verifyElementVisible(requirement(name))
		WebUI.verifyMatch(WebUI.getText(reqTCNumber(name)), "Test Cases\n(.*)", true)
		WebUI.verifyElementVisible(assignee(""))
		return this
	}

	public PlansPage verifySyncBtnClickable() {
		WebUI.verifyElementClickable(syncIcon)
		return this
	}

	public PlansPage verifySyncBtnNotClickable() {
		WebUI.verifyElementNotClickable(syncIcon)
		return this
	}

	public PlansPage verifyTodayBtnClickable() {
		WebUI.verifyElementClickable(todayBtn)
		return this
	}

	public PlansPage verifySidebarStatus(String status) {
		WebUI.refresh()
		WebUI.verifyElementVisible(sidebarStatusText(status))
		return this
	}

	public PlansPage verifySidebarDate(String startDate, String endDate) {
		WebUI.verifyElementVisible(sidebarDateText("$startDate - $endDate"))
		return this
	}

	public PlansPage verifySidebarDate(String releaseDate) {
		WebUI.verifyElementVisible(sidebarDateText(releaseDate))
		return this
	}

	public PlansPage verifyOpenJiraClickable() {
		WebUI.verifyElementClickable(openJiraBtn)
		return this
	}

	public PlansPage verifyConnectToALMMessage() {
		WebUI.verifyElementVisible(xpath("//*[@data-testid='EmptyIcon']"))
		WebUI.verifyElementVisible(text("Connect to ALM to Get Started"))
		WebUI.verifyElementVisible(text("To view sprints and releases, ask your administrator to set up ALM integration."))
		return this
	}

	public PlansPage verifySprintPresent(String name) {
		WebUI.verifyElementPresent(sprint(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public PlansPage verifySprintVisible(String name) {
		WebUI.refresh()
		WebUI.verifyElementVisible(sprint(name))
		return this
	}


	public PlansPage verifyReleaseVisible(String name) {
		WebUI.refresh()
		WebUI.verifyElementVisible(release(name))
		return this
	}

	public PlansPage verifySprintNotPresent(String name) {
		WebUI.verifyElementNotPresent(sprint(name), GlobalVariable.sleepSomeTime)
		return this
	}

	public PlansPage verifyReleaseNotPresent(String name) {
		WebUI.refresh()
		WebUI.verifyElementNotPresent(release(name), GlobalVariable.sleepSomeTime)
		return this
	}
}
