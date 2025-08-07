import internal.GlobalVariable
import katalon.constants.platform.manualtest.Message
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.ScheduleTestRunDialog
import katalon.pages.platform.manualtest.SelectConfigurationsDialog
import katalon.pages.platform.manualtest.SelectTestSuitesDialog

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("Katalon - Quality Engineering")
	.withRole(role)
	.inProject("Manual Test Automation 1")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to New Create Manual Test Run page'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual/schedules/create"
Page.nav(NewCreateManualTestRun).navigateToUrl(url)

'Verify when users Schedule without selecting Test Suites and Configurations -> system display error message'
'Verify Schedule Dialog is displayed after users have inputted information for all required fields and click on Schedule button'
String testRunName = "Test Run " + UUID.randomUUID().toString()
Page.nav(NewCreateManualTestRun).clickScheduleButton()				
								.verifyRequiredToSelectTestSuitesAndConfigurationsIsDisplayed(Message.REQUIRE_TO_SELECT_TEST_SUITES_MSG)
								.verifyRequiredToSelectTestSuitesAndConfigurationsIsDisplayed(Message.REQUIRE_TO_SELECT_CONFIGURATIONS_MSG)
								.inputTestRunName(testRunName)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickScheduleButton()
Page.nav(ScheduleTestRunDialog).verifyScheduleTestRunDialogIsDisplayed()
