import internal.GlobalVariable
import katalon.enums.platform.manualtest.TestRunStatus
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

String testRunName = "Test Run " + UUID.randomUUID().toString()

'Select Test Suite on Test Run Dialog - Step 1'
Page.nav(TestRunDialog).selectTestSuite('0')

'Input Test Run Name on Test Run Dialog - Step 1'
Page.nav(TestRunDialog).inputTestRunName(testRunName)
						.clickNextButton()

'Input environment on Test Run Dialog - Step 2'
Page.nav(TestRunDialog).inputEnv("1", Environment.WIN.value, Environment.WIN.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])

'Click Add new environment button on Test Run Dialog - Step 2'
Page.nav(TestRunDialog).clickAddNewEnvButton()

'Input environment on Test Run Dialog - Step 2'
Page.nav(TestRunDialog).inputEnv("2", Environment.MAC.value, Environment.MAC.versions[0], Environment.CHROME.value, Environment.CHROME.versions[0])

'Click Next Button on Test Run Dialog - Step 2'
Page.nav(TestRunDialog).clickNextButton()

'Input Test case status on Test Run Dialog - Step 3'
Page.nav(TestRunDialog).inputTestCaseResult("1", "1", TestCaseStatus.PASSED.value)
					.inputTestCaseResult("1", "2", TestCaseStatus.SKIPPED.value)
					
'Click Save button on Test Run Dialog - Step 3'
Page.nav(TestRunDialog).clickSaveButton()


'Verify successfull message appears'
Page.nav(TestRunDialog).verifyTextPresent("Step results were recorded successfully.")
					
'Verify created test run displays on manual execution page'					
Page.nav(ManualExecutionPage).verifyTestRunPresent(testRunName)

'Verify status of created test run displays on manual execution page'
Page.nav(ManualExecutionPage).verifyTestRunStatus(0, TestRunStatus.INCOMPLETE.value)



