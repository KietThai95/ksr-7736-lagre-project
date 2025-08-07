import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage
import katalon.pages.platform.manualtest.TestPak
import katalon.pages.platform.manualtest.TestRunDialog
import katalon.pages.platform.manualtest.ViewTestCaseResultsDialog
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.SelectTestSuitesDialog
import katalon.pages.platform.manualtest.SelectConfigurationsDialog

def environments = [
	[
		"1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0]]
	]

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

'Verify Run Now button is disable as default'
'Verify when users Run Now with enough information -> Navigate users to TestPak'
String testRunName = "Test Run " + UUID.randomUUID().toString()
Page.nav(NewCreateManualTestRun).verifyTestRunNameIsAbleToInputFreeTextValue(testRunName)
								.clickSelectTestSuites()
Page.nav(SelectTestSuitesDialog).searchTestSuiteOrTestCaseToAddIntoTestRun("Test Suite is having 1 test case")
								.clickPlusIconToSelectTestSuite()
								.clickSaveBtnOnSelectTestSuitesDialog()
Page.nav(NewCreateManualTestRun).clickSelectConfigurations()
Page.nav(SelectConfigurationsDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
									.clickSaveBtnOnSelectConfigurationsDialog()
Page.nav(NewCreateManualTestRun).clickRunNowButton()

'Enter Test Result for 1st test case'
Page.nav(TestPak).clickEnterResultButton()

'Click View Test Case Results'
Page.nav(TestPak).clickViewTestCaseResultsButton()

Page.nav(NewCreateManualTestRun).checkAccessibility()