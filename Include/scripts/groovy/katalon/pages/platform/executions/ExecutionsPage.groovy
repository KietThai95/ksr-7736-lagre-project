package katalon.pages.platform.executions

import java.text.SimpleDateFormat

import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.enums.platform.executions.TestRunStatus
import katalon.enums.platform.executions.VisualTestingStatus
import katalon.fw.lib.BasePage
import groovy.json.JsonSlurper


public class ExecutionsPage extends BasePage<ExecutionsPage> {
	def createOptionLst = [
		"Create Automated Test Run",
		"Create Manual Test Run"
	]

	def testRunActionLst = [
		"Run Now",
		"Run with TestPak",
		"View Report"
	]

	Map<String, String> scheAttr = [
		"StartTime": "\\d\\d:\\d\\d",
		"Status": "Status: (.+)",
		"Creator": "Email: (.+)@(.+)",
		"TestRunName": "Name: (.+)",
		"TestRunType": "",
		"TestCasesCount": "Number of test case: (\\d+)",
		"DeviceCount": "",
		"TestRunTime": ""
	]

	Map<String, String> errorMesLst = [
		"Test Run Name": "This is a required field.",
		"Select Test Suites": "This section is required. Please select test suites.",
		"Selected Configurations": "This section is required. Please select test configurations."
	]

	Map<String, String> commandLst = [
		"Katalon Command": "Enter Katalon Command Line",
		"Generic Command": "Enter Generic Command Line"
	]

	/* Filter elemement */
	def createOption = { String option -> xpath("//*[@role='menuitem']//*[text()='$option']") }
	def statusOption = { String status -> return xpath("//li[@role='option']/div[text()='${status}']") }
	def executorOption = { String executor -> return xpath("//li[contains(@id, 'platform-user-autocomplete-option')]//div[text()='${executor}']") }
	def timeOption = { String time -> return xpath("//div[@role='tooltip']//li/div/span[text()='${time}']") }
	def filterBy = { String name -> xpath("//*[./*[text()='$name:']][./input]") }

	// date format is yyyy-MM-dd
	def toolbar = { String locator -> return xpath("//*[@id='schedule-filter-toolbar']$locator") }
	def scheduledDate = { String date -> toolbar("/following-sibling::div/div/div/p[contains(.,'$date')]") }
	def sprintOfScheduledDate = { String date -> toolbar("/following-sibling::div/div/div[./p[text()='$date']]//span") }
	def scheduledRunInDate = { String date, name -> xpath("//*[contains(@data-id,'$date')][.//*[text()='$name']]//*[@data-field]") }
	def scheduledRunAttribute = { String date, name, attributeName -> xpath("//*[contains(@data-id,'$date')][.//*[text()='$name']]//*[@data-field='$attributeName']//*[@aria-label]") }
	def createdTestRunName = {String testRunName -> return xpath("//div[@data-field='TestRunName']//p[text()='$testRunName']")}
	def selectTestRunByName = {String name -> xpath("(//*[@aria-label='Name: $name'])[1]")}
	def cancelDialogText = {String date -> xpath("//*[contains(text(), 'Are you sure you want to cancel this scheduled test run? This will prevent the test from running at $date:00.')]")}
	def statusOfTestRun = {String testRun, String status -> return xpath("//div[div[@aria-label='Name: ${testRun}']]/preceding-sibling::div[div[@aria-label='Status: ${status}']]")}
	def recurTestRun = {String name -> xpath("//*[@data-field='TestRunName'][.//*[text()='$name']]//*[text()='RECURRING']")}
	def errMes = { String name, String err -> xpath("//*[./*[text()='$name']]//*[text()='$err'] | //*[./*[text()='$name']]//following-sibling::*//*[text()='$err']") }
	def numOfTs = { num -> xpath("//*[./*[text()='Number of Test Suites']]//*[text()='$num']") }
	def numOfConf = { num -> xpath("//*[./*[text()='Number of Configurations']]//*[text()='$num']") }
	def creator = { String name -> xpath("//div[./*[text()='Creator']]//*[contains(@class,'KuiAvatar')][contains(text(),'$name')]") }
	def attribute = { String attributeName -> xpath("//*[contains(@data-id,'test-run')]//*[@data-field='$attributeName']") }

	def scheActionBtn = {String name -> xpath("//*[@data-field='TestRunAction']//*[@aria-label='$name']")}

	def selectTRType = {String value -> return xpath("//ul/li/div[text() ='${value}']")}
	def releaseList = {String value -> return xpath("(//ul/li[text()='${value}'])[1]")}
	def selectProfile = {String value -> return xpath("//ul/li[text()='${value}']")}

	def commandTab = {String name -> return xpath("//*[@role='tab'][.='$name']")}

	// Button
	TestObject todayBtn = toolbar("//button[text()='Today']")
	TestObject previousBtn = toolbar("//button[./*[@data-icon='angle-left']]")
	TestObject nextBtn = toolbar("//button[./*[@data-icon='angle-right']]")
	TestObject createBtn = xpath("//button[text() = 'Create']")
	TestObject switchCMLBtn = xpath("//*[./*[text()='Switch to Command Line Mode']]/*[.//*[input]]")
	TestObject selectTestSuiteBtn = xpath("//button[text() = 'Select Test Suites']")
	TestObject runNowBtn = xpath("//button[text()='Run Now']")
	TestObject scheduleBtn = btn("Schedule")
	TestObject advBtn = xpath("//*[@type='button' and text() = 'Advanced Settings']")
	TestObject cancelBtn = btn("Cancel")
	TestObject confirmCancelBtn = xpath("//button[text() = 'Cancel Test Run']")
	TestObject confirmScheduleBtn = xpath("//*[@role='dialog']//button[text() = 'Schedule']")
	TestObject selectConfigurationsBtn = xpath("//button[text() = 'Select Configurations']")

	// List
	TestObject TRTypeDropdownList = xpath("//*[text()='Test Run Type']/following-sibling::*")
	TestObject releaseDropdownList = xpath("//*[@placeholder='Select Release Version']/following-sibling::*")
	TestObject profileDropdownList = xpath("//*[@placeholder='Select Profile']/following-sibling::div")
	TestObject statusDropdownList = xpath("//p[contains(text(), 'Status')]/parent::div")
	TestObject executorDropdownList = xpath("//p[contains(text(), 'Executor')]/parent::div")
	TestObject listTestSuite = xpath("(//div[text() = 'Selected Test Suites']/parent::*/following-sibling::div//p)[2]")
	TestObject listConfiguration = xpath("//div[text() = 'Configuration']/following-sibling::*//p")
	TestObject repoDropdownList = css("input[placeholder='Select Repository']")

	// Input
	TestObject inputNumOfRecur = xpath("//*[.='Every']//parent::*//input[@type='number']")
	TestObject inputTypeOfRecur = xpath("//*[.='Every']//parent::*//*[@role='combobox']")
	TestObject inputTestRunName = xpath("//input[@placeholder='Enter Test Run Name']")
	TestObject inputCommand = css("textarea[placeholder]")

	// Text
	TestObject txtSearch = xpath("//input[@id = 'search-schedule-test-run']")
	TestObject txtTimeFilter = xpath("//*[name()='svg'][@data-icon='calendar-clock']/preceding-sibling::input")
	TestObject startTimeInfo = xpath("//*[text() = 'Start Time']/parent::div/following-sibling::span")

	// Filter
	TestObject filterByType = filterBy("Type")
	TestObject filterByStatus = filterBy("Status")
	TestObject filterByExecutor = filterBy("Executor")

	TestObject tooltip = css('div[role="tooltip"] div')
	TestObject dateRange = xpath("//input[@placeholder='DD/MM/YYYY – DD/MM/YYYY']")
	TestObject elapsedTime = xpath("(//*[contains(@aria-label,'Elapsed time')])[1]")
	TestObject estimatedTime = xpath("(//*[contains(@aria-label,'Estimated time')])[1]")

	/* Action */
	public ExecutionsPage navigateTo(String projectId) {
		WebUI.navigateToUrl("${GlobalVariable.platformUrl}project/${projectId}/executions")
		return this
	}

	public ExecutionsPage searchTestRun(String name) {
		WebUI.verifyElementVisible(txtSearch)
		clearTextAndSendKeysByActions(txtSearch, name)
		WebUI.waitForElementPresent(createdTestRunName(name), 60)
		return this
	 }

	public ExecutionsPage clearSearch() {
		clickElement(xpath("//input[@id='search-input']/following-sibling::button"))
		return this
	}

	// Input
	public ExecutionsPage inputTestRunName(String name) {
		WebUI.setText(inputTestRunName, name)
		return this
	}

	// Filter
	public ExecutionsPage filterByStatus(String status) {
		clickElement(statusDropdownList)
		clickElement(statusOption(status))
		return this
	}

	public ExecutionsPage filterByTestRunName(String testRunName) {
		WebUI.click(txtSearch)
		WebUI.setText(txtSearch, testRunName)
		return this
	}

	public ExecutionsPage filterByExecutor(String executor) {
		clickElement(executorDropdownList)
		clickElement(xpath("//p[contains(text(), 'Executor')]/following-sibling::div/button[@aria-label='Clear']"))
		WebUI.setText(xpath("//p[contains(text(), 'Executor')]/following-sibling::input"), executor)
		clickElement(executorOption(executor))
		return this
	}

	public ExecutionsPage filterByTime(String timeRange) {
		clickElement(txtTimeFilter)
		clickElement(timeOption(timeRange))
		return this
	}

	// Clear
	public ExecutionsPage clearFilterExecutor() {
		clickElement(xpath("//p[contains(text(), 'Executor')]/following-sibling::div/button[@aria-label='Clear']"))
		return this
	}

	// Hover
	public ExecutionsPage hoverTerminateButton(String testRunName) {
		String strXpath = "//div[contains(@aria-label, '${testRunName}')]//ancestor::div[@data-field='TestRunName']//following-sibling::div[@data-field='TestRunActions']//button"
		Actions action = new Actions(DriverFactory.getWebDriver())
		action.moveToElement(WebUI.findWebElement(xpath(strXpath))).perform()
		return this
	}

	// Click
	public ExecutionsPage clickCreateTestRun(String type) {
		WebUI.click(createBtn)
		WebUI.click(createOption(type))
		return this
	}

	public ExecutionsPage clickCreatedTestRunName(String testRunName) {
		WebUI.verifyElementVisible(createdTestRunName(testRunName))
		WebUI.click(createdTestRunName(testRunName))
		return this
	}

	public ExecutionsPage clickCreateButton() {
		WebUI.click(createBtn)
		return this
	}

	public ExecutionsPage clickTestSuiteBtn() {
		WebUI.click(selectTestSuiteBtn)
		return this
	}

	public ExecutionsPage clickRunNow() {
		WebUI.click(runNowBtn)
		return this
	}

	public ExecutionsPage clickScheduleButton() {
		WebUI.click(scheduleBtn)
		return this
	}

	public ExecutionsPage clickTerminateButton(String testRunName) {
		String strXpath = "//div[contains(@aria-label, '${testRunName}')]//ancestor::div[@data-field='TestRunName']//following-sibling::div[@data-field='TestRunActions']//div[@aria-label='Terminate']/button"
		clickElement(xpath(strXpath))
		return this
	}

	public ExecutionsPage clickCancelBtn() {
		WebUI.click(cancelBtn)
		return this
	}

	public ExecutionsPage clickConfirmCancelBtn() {
		WebUI.click(confirmCancelBtn)
		return this
	}

	public ExecutionsPage clickConfirmScheduleButton() {
		WebUI.click(confirmScheduleBtn)
		return this
	}

	public ExecutionsPage clickTestRun(String testRunName) {
		WebUI.waitForElementVisible(selectTestRunByName(testRunName), GlobalVariable.sleepSomeTime)
		WebUI.click(selectTestRunByName(testRunName))
		return this
	}

	public ExecutionsPage clickOKButtonOnTerminateConfirmDialog() {
		clickElement(xpath("//div[contains(@class, 'MuiDialogActions')]/button"))
		return this
	}

	public ExecutionsPage clickSwitchCMLToggle() {
		WebUI.click(switchCMLBtn)
		return this
	}

	// Select
	public ExecutionsPage selectTestRunType(String testRunType) {
		WebUI.click(TRTypeDropdownList)
		WebUI.click(selectTRType(testRunType))
		return this
	}

	public ExecutionsPage selectedRelease(String release) {
		WebUI.click(releaseDropdownList)
		WebUI.click(releaseList(release))
		return this
	}

	public ExecutionsPage selectedProfile(String profile) {
		WebUI.click(profileDropdownList)
		WebUI.click(selectProfile(profile))
		return this
	}

	// Get
	public String getTestRunIDByRowIndex(int rowIndex) {
		String id = "//div[@data-rowindex='${rowIndex}']//div[@data-field='TestRunName']//div[contains(@aria-label,'ID')]"
		return WebUI.getText(xpath(id))
	}

	public String getTestRunIDByTestRunName(String testRunName) {
		String testRunID = WebUI.getText(xpath("//div[@data-field='TestRunName']//div[text()='${testRunName}']//preceding-sibling::div[contains(@aria-label, 'ID')]")).split("-")[1].trim()
		return testRunID
	}

	public String getTestRunNameByRowIndex(int rowIndex) {
		String name = "//div[@data-rowindex='${rowIndex}']//div[@data-field='TestRunName']//div[contains(@aria-label,'Name')]"
		return WebUI.getText(xpath(name))
	}

	private String getClassFromTestRunStatus(String status) {
		String strAttClass = ""
		switch (status) {
			case TestRunStatus.RUNNING.value:
				strAttClass = "fa-spinner-third"
				break
			case TestRunStatus.PASSED.value:
				strAttClass = "fa-circle-check"
				break
			case TestRunStatus.FAILED.value:
				strAttClass = "fa-circle-xmark"
				break
			case TestRunStatus.IMPORTING.value:
				strAttClass = "fa-file-import"
				break
			case TestRunStatus.INCOMPLETE.value:
				strAttClass = "fa-circle-half-stroke"
				break
			case TestRunStatus.NOT_STARTED.value:
				strAttClass = "fa-circle-dashed"
				break
			case TestRunStatus.CANCELLED.value:
				strAttClass = "fa-calendar-xmark"
				break
		}
		return strAttClass
	}

	private String getClassFromVTStatus(String status) {
		String strColor = ""
		switch (status) {
			case VisualTestingStatus.PASSED.value:
				strColor = "#1e6728"
			case VisualTestingStatus.UNRESOLVED.value:
				strColor = "#995700"
			case VisualTestingStatus.FAILED.value:
				strColor = "#8c210d"
			case VisualTestingStatus.NOT_STARTED.value:
				strColor = "#6d6d6d"
		}
		return strColor
	}

	/* -------------------- Verification -----------------------------*/

	// Schedule list
	public ExecutionsPage verifyCreateButtonClickable() {
		WebUI.verifyElementClickable(createBtn)
		return this
	}

	public ExecutionsPage verifyToolbarVisible() {
		WebUI.verifyElementClickable(todayBtn)
		WebUI.verifyElementClickable(previousBtn)
		WebUI.verifyElementClickable(nextBtn)
		WebUI.verifyElementVisible(txtSearch)
		WebUI.verifyElementVisible(dateRange)
		WebUI.verifyElementVisible(filterByType)
		WebUI.verifyElementVisible(filterByStatus)
		WebUI.verifyElementVisible(filterByExecutor)
		return this
	}

	public ExecutionsPage verifySprintVisible(String date, String sprintName, boolean stopOnFailed = true) {
		List<String> sprintLst = getTextOfAllElements(sprintOfScheduledDate(date), GlobalVariable.sleepSomeTime)

		if(stopOnFailed) {
			if(sprintLst.isEmpty())
				KeywordUtil.markFailedAndStop("Sprint is not present in $date")

			if(sprintName in sprintLst)
				KeywordUtil.markPassed("Sprint $sprintName is visible")
			else
				KeywordUtil.markFailedAndStop("Sprint $sprintName is not present")
		}

		return this
	}

	public ExecutionsPage verifyDateVisible(String date) {
		WebUI.verifyElementVisible(scheduledDate(date))
		return this
	}

	public ExecutionsPage verifyScheduledRunInDateVisible(String date, String scheduleName) {
		WebUI.verifyElementVisible(scheduledRunInDate(date, scheduleName))
		return this
	}

	public ExecutionsPage verifyScheduleInDateNotPresent(String date, String scheduleName) {
		WebUI.verifyElementNotPresent(scheduledRunInDate(date, scheduleName), GlobalVariable.sleepSomeTime)
		return this
	}

	public ExecutionsPage verifyScheduleRunAttribute() {
		for(attr in scheAttr.keySet()) {
			WebUI.verifyElementVisible(attribute(attr))
		}
		return this
	}

	public ExecutionsPage verifyScheduleRunTooltip() {
		for(attr in scheAttr.keySet()) {
			if(scheAttr[attr].isEmpty())
				continue
			WebUI.mouseOver(attribute(attr))
			WebUI.verifyElementVisible(attribute(attr))
		}
		return this
	}

	public ExecutionsPage verifyCreateOptionListVisible() {
		for (opt in createOptionLst) {
			WebUI.verifyElementVisible(createOption(opt))
		}
		return this
	}

	// Create-edit schedule
	public ExecutionsPage verifySelectedTS(String testSuite) {
		List<WebElement> lstTestSuite = WebUI.findWebElements(listTestSuite, 10)
		for (WebElement ele : lstTestSuite) {
			String ts = ele.getText().trim()
			WebUI.verifyEqual(ts.contains(testSuite), true)
		}
		return this
	}

	public ExecutionsPage verifySelectedConfig(String config) {
		List<WebElement> lstConfig = WebUI.findWebElements(listConfiguration, 10)
		for (WebElement ele : lstConfig) {
			String expectedconfig = ele.getText().trim()
			WebUI.verifyEqual(config.contains(expectedconfig), true)
		}
	}
	
	public ExecutionsPage verifySelectedMobileConfig(String config) {
			def jsonSlurper = new JsonSlurper()
			def devices = jsonSlurper.parseText(config)
			
			for (def device : devices) {
				String expectedText = "${device.type} ${device.version} ${device.deviceName}"
				WebUI.verifyTextPresent(expectedText, false)
			}
			return this
	}

	public ExecutionsPage verifyNoRecordsTextDisplayed() {
		WebUI.verifyElementText(xpath("//div[contains(@class, 'MuiDataGrid-overlayWrapperInner')]"), "There is no data to display.")
		return this
	}

	public ExecutionsPage verifyListTestRunMatchSearchKeywordDisplayCorrectly(String expectedName) {
		List<WebElement> lstTestRunName = WebUI.findWebElements(xpath("//div[@data-field='TestRunName']//div[contains(@aria-label,'Name')]"), 10)
		for (WebElement ele : lstTestRunName) {
			String name = ele.getText().trim()
			WebUI.verifyEqual(name.contains(expectedName), true)
		}
		return this
	}

	public ExecutionsPage verifyListTestRunMatchStatusDisplayCorrectly(String expectedStatus) {
		List<WebElement> lstTestRunStatus = WebUI.findWebElements(xpath("//div[@data-field='TestRunStatus']//i"), 10)
		String expectedClass = getClassFromTestRunStatus(expectedStatus)

		if (lstTestRunStatus.size() == 0) {
			verifyNoRecordsTextDisplayed()
		} else {
			for (WebElement ele : lstTestRunStatus) {
				String actualStatus = ele.getAttribute("class")
				WebUI.verifyEqual(actualStatus.contains(expectedClass), true)
			}
		}
		return this
	}

	public ExecutionsPage verifyListTestRunMatchExecutorDisplayCorrectly(String expectedExecutor) {
		List<WebElement> lstTestRunExecutor = WebUI.findWebElements(xpath("//div[@data-field='TestRunName']//div[contains(@class, 'MuiAvatar')]/ancestor::div[@aria-label]"), 10)
		if (lstTestRunExecutor.size() == 0) {
			verifyNoRecordsTextDisplayed()
		} else {
			for (WebElement ele : lstTestRunExecutor) {
				String actualExecutor = ele.getAttribute("aria-label")
				WebUI.verifyEqual(actualExecutor.contains(expectedExecutor), true)
			}
		}
		return this
	}

	public ExecutionsPage verifyListTestRunMatchTimeRangeDisplayCorrectly() {
		List<WebElement> lstStartTime = WebUI.findWebElements(xpath("//div[contains(@class, 'MuiDataGrid')]//div[@data-id][@role='row']"), 10)
		if (lstStartTime.size() == 0) {
			verifyNoRecordsTextDisplayed()
		} else {
			String strDateValue = WebUI.getAttribute(txtTimeFilter, "value")
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy")
			long millisecondsOfStartDay = dateFormat.parse(strDateValue.split(" ")[0].trim()).getTime()
			Date strDate = dateFormat.parse(strDateValue.split(" ")[2].trim())
			long millisecondsOfEndDay = strDate.getTime()

			Date date
			List<String> lstTime = lstStartTime.collect{ it.getAttribute("data-id") }.findAll{ !it.matches("^[0-9]*\$") }
			for (String strTime : lstTime) {
				if (strTime.equals("Today")) {
					date = dateFormat.parse(new SimpleDateFormat("MM/dd/yyyy").format(new Date()))
				} else {
					dateFormat = new SimpleDateFormat("dd MMM yy")
					date = dateFormat.parse(strTime)
				}
				long millisecondsOfDay = date.getTime()
				WebUI.verifyEqual(millisecondsOfStartDay <= millisecondsOfDay && millisecondsOfDay <= millisecondsOfEndDay, true)
			}
		}
		return this
	}

	public ExecutionsPage waitUntilTestRunCompleted(String testRunName, int timeOut) {
		String strStatus = "//div[contains(@aria-label, '${testRunName}')]//ancestor::div[@data-field='TestRunName']//preceding-sibling::div[@data-field='TestRunStatus']//i[not(contains(@class, 'fa-spinner-third'))]"
		WebUI.waitForElementVisible(xpath(strStatus), timeOut)
		return this
	}

	public ExecutionsPage waitUntilTestRunDisplayed(String testRunName, int timeOut) {
		String strStatus = statusOfTestRun()
		WebUI.waitForElementVisible(xpath(strStatus), timeOut)
		return this
	}

	public ExecutionsPage verifyToastMsg(String expectedMsg) {
		WebUI.verifyTextPresent(expectedMsg, false)
		return this
	}

	public ExecutionsPage verifyTestRunStartedSuccess(String testRunName, String status = "RUNNING" , int timeOut) {
		WebUI.waitForElementVisible(statusOfTestRun(testRunName, status), timeOut)
		return this
	}

	public ExecutionsPage verifyTerminateButtonIsNotClickable(String testRunName) {
		String strXpath = "//div[contains(@aria-label, '${testRunName}')]//ancestor::div[@data-field='TestRunName']//following-sibling::div[@data-field='TestRunActions']//button"
		WebUI.verifyElementNotClickable(xpath(strXpath))
		return this
	}

	public ExecutionsPage verifyTooltipTextOfTerminateButton() {
		String expectedText = "The local agent execution termination has not been supported yet."
		WebUI.verifyElementText(tooltip, expectedText)
		return this
	}

	public ExecutionsPage verifyMessageOnTerminateConfirmDialog(String expectedMessage) {
		WebUI.verifyElementText(xpath("//div[contains(@class, 'MuiDialogContent')]"), expectedMessage)
		return this
	}

	public ExecutionsPage verifyTestRunIsTerminated(String testRunName, String expectedStatus) {
		String status = "//div[contains(@aria-label, '${testRunName}')]//ancestor::div[@data-field='TestRunName']//preceding-sibling::div[@data-field='TestRunStatus']//i"
		WebUI.verifyEqual(WebUI.getAttribute(xpath(status), "class").contains(getClassFromTestRunStatus(expectedStatus)), true)
		return this
	}

	public ExecutionsPage verifyTestRunIsRecurring(String testRunName) {
		try {
			WebUI.verifyElementVisible(recurTestRun(testRunName))
		} catch (Exception e) {
			KeywordUtil.logInfo("'$testRunName' is a nonrecurring test run")
		}
		return this
	}

	public ExecutionsPage verifyTestRunActionButtonIsVisible() {
		for (var in testRunActionLst) {
			try {
				WebUI.verifyElementVisible(scheActionBtn(var))
				KeywordUtil.logInfo("Action button $var is displayed")
			} catch (Exception e) {
				KeywordUtil.logInfo("Action button $var is not displayed")
			}
		}
		return this
	}

	public ExecutionsPage verifyCreateAutomatedTestRunDisplayed(String creatorName) {
		WebUI.verifyElementVisible(inputTestRunName)
		WebUI.verifyElementVisible(creator(creatorName))
		WebUI.verifyElementVisible(TRTypeDropdownList)
		WebUI.verifyElementVisible(releaseDropdownList)
		WebUI.verifyElementVisible(numOfTs(0))
		WebUI.verifyElementVisible(numOfConf(0))
		WebUI.verifyElementVisible(text("Selected Test Suites"))
		WebUI.verifyElementClickable(selectTestSuiteBtn)
		WebUI.verifyElementVisible(text("Selected Configurations"))
		WebUI.verifyElementClickable(selectConfigurationsBtn)
		WebUI.verifyElementClickable(switchCMLBtn)
		WebUI.verifyElementClickable(advBtn)
		WebUI.verifyElementClickable(scheduleBtn)
		WebUI.verifyElementClickable(cancelBtn)
		WebUI.verifyElementClickable(runNowBtn)
		return this
	}

	public ExecutionsPage verifyCommandLineModeDisplayed() {
		WebUI.verifyElementVisible(repoDropdownList)
		for (item in commandLst.keySet()) {
			WebUI.click(commandTab(item))
			WebUI.verifyElementAttributeValue(inputCommand, "placeholder", commandLst[item], GlobalVariable.sleepSomeTime)
		}
		return this
	}

	public ExecutionsPage verifyAllErrorMessagesVisible() {
		for (err in errorMesLst.keySet()) {
			WebUI.verifyElementVisible(errMes(err, errorMesLst[err]))
		}
		return this
	}

	public ExecutionsPage verifyCancelDialog() {
		String startTime = WebUI.getText(startTimeInfo)
		WebUI.verifyElementPresent(cancelDialogText(startTime), GlobalVariable.sleepSomeTime)
		return this
	}

	private int actualNoOfScheduledTestRun = 0
	//Verify No of Scheduled Test Run
	public ExecutionsPage verifyNoOfScheduledTestRunIsEqual(String scheduledTestRunName, int expectedNoOfScheduledTestRun) {
		WebUI.verifyElementVisible(createdTestRunName(scheduledTestRunName))
		// Find all elements matching the locator
		List<WebElement> records = WebUI.findWebElements(createdTestRunName(scheduledTestRunName), 60)
		actualNoOfScheduledTestRun = records.size()
		assert expectedNoOfScheduledTestRun == actualNoOfScheduledTestRun : "Expected ${expectedNoOfScheduledTestRun} is displayed on Schedule List, but got Actual ${actualNoOfScheduledTestRun} Test Run"
		return this
	}

	def statusElement = { String color -> xpath("//*[@color = '$color']/following-sibling::p[text() = 'VISUAL TESTING']")}

	public ExecutionsPage verifyStatusOfVisualTesting(String expectedStatus) {
		String expectedColor = getClassFromTestRunStatus(expectedStatus)
		WebUI.verifyElementVisible(statusElement(expectedColor))
		//*[@color = '#6d6d6d']/following-sibling::p[text() = 'VISUAL TESTING']
	}
}
