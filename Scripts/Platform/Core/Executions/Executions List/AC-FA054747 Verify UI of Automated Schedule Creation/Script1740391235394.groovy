import com.kms.katalon.core.annotation.SetUp

import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Dialog
import katalon.pages.platform.common.DropdownList
import katalon.pages.platform.common.HelperText
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.AdvancedSettingsDialog
import katalon.pages.platform.executions.CreateTestRunPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.executions.ScheduleDialog
import katalon.pages.platform.executions.SelectConfigurationsDialog
import katalon.pages.platform.executions.SelectTestSuitesDialog
import katalon.utilities.DateTimeUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)

'Navigate to Plans page'
Page.nav(ExecutionsPage).navigateTo(user.projectId)

'Click Create button -> Create Automated Test Run'
Page.nav(ExecutionsPage).clickCreateTestRun(testRunType)
	
'Verify'
'- Test Run Name, Creator, Test Run Type, Desktop Browser, Release Version are displayed'
'- Number of test suites and number of configurations are displayed'
'- Select test suites, configurations buttons are clickable'
'- Advanced Settings button is clickable'
Page.nav(ExecutionsPage).verifyCreateAutomatedTestRunDisplayed(userName)

'Click Run now'
Page.nav(ExecutionsPage).clickRunNow()

'Verify'
'- All error messages are displayed'
Page.nav(ExecutionsPage).verifyAllErrorMessagesVisible()

'Input test run name'
Page.nav(ExecutionsPage).inputTestRunName(testRunName)

'Click Test Suite button'
Page.nav(ExecutionsPage).clickTestSuiteBtn()

'Click expand icon of Repository'
'Select Repo -> Select Test Suite'
Page.nav(SelectTestSuitesDialog)
	.clickExpandRepository(testProjectName)
	.selectRepo(testProjectName)
	.inputSearch(inputText)
	.selectTestSuites(testSuiteName)
	.selectTestSuites(testSuiteCollectionName)

'Verify'
'- Katalon, Git repo, Folder icon are displayed'
'- Available Test Suite, Selected Test Suite sections are displayed'
'- X, Cancel, Save buttons are clickable'
Page.nav(SelectTestSuitesDialog)
	.verifySelectTestSuitesDialogDisplayed()
	.verifyAvailableTestSuitesDisplayed()
	.verifySelectedTestSuitesDisplayed()
	.verifyXButtonClickable()
	.verifyCancelButtonClickable()
	.verifySaveButtonClickable()

'Click Save'
Page.nav(SelectTestSuitesDialog).clickSaveButton()

'Click Select Configuration -> Select cloud host -> Save'
Page.nav(ScheduleDialog).clickSelectConfigurarion()
Page.nav(SelectConfigurationsDialog).selectCloudHost("Windows Chrome 133")

'Verify'
'- '
Page.nav(SelectConfigurationsDialog)
	.verifySelectConfigurationsDialogDisplayed()
	.verifyEnvDeleteButtonClickable()
	.verifyCancelButtonClickable()

'Click Save button'
Page.nav(SelectConfigurationsDialog).clickSaveButton()

'Select profile'
Page.nav(ExecutionsPage).selectedProfile(profile)
	
'Click Schedule button'
Page.nav(ExecutionsPage).clickScheduleButton()

'Verify'
'- Have startDate, startTime'
'- Have recurring and end area'
'- X, Schedule, Cancel buttons are clickable'
Page.nav(ScheduleDialog)
	.verifyScheduleAutomatedTestRunDisplayed()
	.verifyRecurRadioButtonClickable()
	.verifyEndRadioButtonNotClickable()

'Click Every radio button in Recurring section'
Page.nav(ScheduleDialog)
	.clickRecurRadioButton("Every")
	.clickRecurrence()
	
'Verify'
'- Recurrence list contains: "Hour", "Day", "Week", "Month"'
def recurrenceLst = [
	"Hour", "Day", "Week", "Month"
]
Page.nav(DropdownList).verifyItemsInList(recurrenceLst)

'Select Week'
Page.nav(DropdownList).clickItem("Week")

'Verify'
'- Day of week contains: "MON","TUE","WED","THU","FRI","SAT","SUN"'
Page.nav(ScheduleDialog).verifyDayOfWeekClickable()

'Verify'
'- Radio buttons in End section are clickable'
Page.nav(ScheduleDialog).verifyEndRadioButtonClickable()

'Click On option of End section'
Page.nav(ScheduleDialog).clickEndRadioButton("On")

'Input start date'
Page.nav(ScheduleDialog)
	.inputStartDate(nextDate)

'Verify'
'- Helper text is displayed'
Page.nav(HelperText).verifyHelperTextContains(Message.INVALID_SCHEDULE_STARTDATE)

'Click canncel button'
Page.nav(ScheduleDialog).clickCancelButton()

'Click switch to CML toggle'
Page.nav(ExecutionsPage).clickSwitchCMLToggle()

'Verify'
'- '
Page.nav(Dialog)
	.verifyDialogContainsTitle(switchTitle)
	.verifyDialogContainsContent(switchContent)
	.clickButton("Switch")
	
'Verify'
'- Command line mode element displayed'
Page.nav(ExecutionsPage).verifyCommandLineModeDisplayed()

'Click Advanced Settings button'
Page.nav(CreateTestRunPage).clickAdvanceSettingsButton()

'Verify'
'- Visual Testing toggle is clickable'
'- KRE select is clickable'
Page.nav(AdvancedSettingsDialog)
	//.verifyVisualToggleClickable() //support later
	.verifyKREClickable()

@SetUp
def setUp() {
	testRunName = "AC-FA054747 Automated Test Run"
	testProjectName = "Demo-Bulk-Operation"
	testSuiteName = "healthcare-tests - TS_RegressionTest"
	testSuiteCollectionName = "Test Suites/healthcare-tests - TS_RegressionTestCollection"
	inputText = "healthcare-tests"
	profile = "default"
	nextDate = DateTimeUtility.getDateTimeFromCurrent(1, "ddMMyyyy")
	
	switchTitle = "Switch to Command Line Mode"
	switchContent = "Switching to Command Line Mode will clear your current test suite and configuration selections and you'll need to provide command line parameters instead. Are you sure want to switch?"
}