import internal.GlobalVariable
import katalon.enums.platform.manualtest.Environment
import katalon.enums.platform.manualtest.TestRunStatus
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ManualExecutionPage
import katalon.pages.platform.manualtest.TestPak
import katalon.pages.platform.manualtest.TestRunDialog
import katalon.constants.platform.manualtest.Message

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("Verify Execution Order In URL")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Manual Execution tab'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/types/manual"
Page.nav(ManualExecutionPage).navigateToUrl(url)

'Get executionOrder from the href of View Report button'
String executionOrder = Page.nav(ManualExecutionPage).getExecutionOrder(0)

'Click the first test run'
Page.nav(ManualExecutionPage).clickonTestRunRow(0)

'Verify the url of Testpak contains the executionOrder'
Page.nav(TestPak).verifyExecutionOrderInURL(executionOrder)

