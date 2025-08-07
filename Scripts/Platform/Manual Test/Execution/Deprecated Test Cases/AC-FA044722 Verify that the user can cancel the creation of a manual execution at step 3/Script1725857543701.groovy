import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.enums.platform.manualtest.TestCaseStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage
import katalon.pages.platform.manualtest.TestRunDialog


'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("Katalon - Quality Engineering")
	.withRole(role)
	.inProject("Manual Test Automation 1")
	.getFirst()

'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Manual Execution tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual"
Page.nav(ManualExecutionPage).navigateToUrl(url)

'Click on Enter Test Result button to create Manual Test Run'
Page.nav(ManualExecutionPage).clickEnterTestResultButton()		

'Step 1 - Select Test Suite'
'Step 1 - Input Test Run Name'
'Step 2 - Input environment'
'Step 2 - Click Add new environment button'
'Step 2 - Click Next Button'
'Step 3 - Input Test case status'
'Step 3 - Input Test case status'
'Click Cancel button'
'Verify discard test result dialog appears'
'Click Back to Edit button on message'
'Click Cancel button'
'Click Discard button on message'
String testRunName = "Test Run " + UUID.randomUUID().toString()
Page.nav(TestRunDialog).selectTestSuite('0')
					.inputTestRunName(testRunName)
					.clickNextButton()
					.inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])
					.clickAddNewEnvButton()
					.inputEnv("2", Environment.MAC.value, Environment.MAC.versions[1], Environment.SAFARI.value, Environment.SAFARI.versions[0])
					.clickNextButton()
					.inputTestCaseResult("1", "1", TestCaseStatus.FAILED.value)
					.inputTestCaseResult("1", "2", TestCaseStatus.FAILED.value)
					.clickCancelButton()
					.verifyDiscardTestResultPresent()
					.clickBackToEditButton()
					.clickCancelButton()
					.clickDiscardButton()
					
'Verify no new test run created'
'Verify navigation back to the Manual Execution Page.'
Page.nav(ManualExecutionPage).verifyTestRunNotPresent(testRunName)
					.verifyTextPresent("Executions")

'Click on Enter Test Result button to create Manual Test Run'
Page.nav(ManualExecutionPage).clickEnterTestResultButton()
					
'Step 1 - Select Test Suite'
'Step 1 - Input Test Run Name'
'Step 2 - Input environment'
'Step 2 - Click Add new environment button'
'Step 2 - Click Next Button'
'Step 3 - Input Test case status'
'Step 3 - Input Test case status'
'Click x button'
'Verify discard test result dialog appears'
'Click Back to Edit button on message'
'Click x button'
'Click Discard button on message'
Page.nav(TestRunDialog).selectTestSuite('0')
					.inputTestRunName(testRunName)
					.clickNextButton()
					.inputEnv("1", Environment.WIN.value, Environment.WIN.versions[2], Environment.CHROME.value, Environment.CHROME.versions[1])
					.clickAddNewEnvButton()
					.inputEnv("2", Environment.MAC.value, Environment.MAC.versions[3], Environment.FIREFOX.value, Environment.FIREFOX.versions[0])
					.clickNextButton()
					.inputTestCaseResult("1", "1", TestCaseStatus.FAILED.value)
					.inputTestCaseResult("1", "2", TestCaseStatus.PASSED.value)
					.clickXButton()
					.verifyDiscardTestResultPresent()
					.clickBackToEditButton()
					.clickCancelButton()
					.clickDiscardButton()
					
'Verify no new test run created'
'Verify navigation back to the Manual Execution Page.'
Page.nav(ManualExecutionPage).verifyTestRunNotPresent(testRunName)
					.verifyTextPresent("Executions")


