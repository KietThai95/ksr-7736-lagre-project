import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.TestResultDetailPage

TestRun testRun = Page.nav(TestRun)
	.getTestRuns()
	.withName("API Daily Run")
	.getFirst()

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inOrg("Katalon on Katalon")
	.inProject(testRun.projectName)
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Users go to the Test Run Report - Defect'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRun.testRunId}/test-result/${testRun.testResultId}/test-objects"
Page.nav(HomePage).navigateToUrl(url)

'Verify general components are displayed correctly'
Page.nav(TestResultDetailPage).verifyTabVisible("Result", "Requests", "Test Objects", "Similar Failures","Re-runs")
							   .verifyTabSelected("Test Objects")
							   .verifyTestResultStatus(".*")
							   .verifyTestResultDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
							   .verifyTestResultProfile(".*")

'Verify defect table is displayed correctly'
Page.nav(PlatformTable).targetTable("main")
					   .verifyTableContainsHeaders("ID","Name","Timestamp")
					   .verifyNoDataDisplay()
						
