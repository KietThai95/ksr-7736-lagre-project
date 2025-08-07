import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ExecutionPage
import katalon.pages.platform.manualtest.NewCreateManualTestRun
import katalon.pages.platform.manualtest.TestPak

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("Permission Testing")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Completed test run'
'Navigate to Execution tab including completed test run'
String urlWithCompletedTestRun = "${GlobalVariable.platformUrl}project/${user.projectId}/executions?status=PASSED&startDate=2025-05-18T17%3A00%3A00.000Z&endDate=2025-05-19T16%3A59%3A59.999Z"
Page.nav(ExecutionPage).navigateToUrl(urlWithCompletedTestRun)

'Verify Create button not present on the page'
Page.nav(ExecutionPage).verifyCreateButtonNotPresent()

'Click the first test run'
Page.nav(ExecutionPage).clickOnTestRunRow(0)

'Click on Open TestPak button'
Page.nav(NewCreateManualTestRun).clickOnOpenTestPakButton()

'Verify attachments button disabled'
Page.nav(TestPak).verifyAttachmentButtonDisabled()

'Verify defect button disabled'
Page.nav(TestPak).verifyDefectButtonDisabled()

'Verify View Results button enabled'
Page.nav(TestPak).verifyViewResultsButtonEnabled()

'Running test run'
'Navigate to Execution tab including Running test run'
String urlWithIncompletedTestRun = "${GlobalVariable.platformUrl}project/${user.projectId}/executions?name=Running+Test+Run&&startDate=2025-06-17T17%3A00%3A00.000Z&endDate=2025-06-18T16%3A59%3A59.999Z"
Page.nav(ExecutionPage).navigateToUrl(urlWithIncompletedTestRun)

'Verify Create button not present on the page'
Page.nav(ExecutionPage).verifyCreateButtonNotPresent()

'Click the first test run'
Page.nav(ExecutionPage).clickOnTestRunRow(0)

'Click on Open TestPak button'
Page.nav(NewCreateManualTestRun).clickOnContinueWithTestPakButton()

'Verify Start button disabled'
Page.nav(TestPak).verifyStartButtonDisabled()

'Verify End Test Run button disabled'
Page.nav(TestPak).verifyEndTestRunButtonDisabled()

'Verify View Results button enabled'
Page.nav(TestPak).verifyViewResultsButtonEnabled()
