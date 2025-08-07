import external.models.JiraCredential
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.manualtest.ExecutionPage
import katalon.pages.platform.manualtest.TestPak
import katalon.pages.platform.reports.ReportDefectDialog

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
	.getCredentials()
	.inAccount("G3 Manual Test account")
	.withRole(role)
	.inProject("Jira Integration")
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Navigate to Testpak'
String urlTestPak = "${GlobalVariable.platformUrl}project/${user.projectId}/executions/1/testpak?"
Page.nav(ExecutionPage).navigateToUrl(urlTestPak)

'Click on Defect button'
Page.nav(TestPak).clickDefectButton()

'Click Create Defect tab'
Page.nav(ReportDefectDialog).clickCreateDefectTab()

'Input summary for bug'
Page.nav(ReportDefectDialog).inputSummary(title)

'Click Create button'
Page.nav(ReportDefectDialog).clickCreateBtn()

'Click on Defects tab'
Page.nav(TestPak).clickDefectsTab()

'Verify new defect linked successfully'
Page.nav(TestPak).verifyDefectLinked()

'Unlink defect'
Page.nav(TestPak).clickUnlinkDefectButton()

'Verify existing defect unlinked successfully'
Page.nav(TestPak).verifyDefectUnlinked()