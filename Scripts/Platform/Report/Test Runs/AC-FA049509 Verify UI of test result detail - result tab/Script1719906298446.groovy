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
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRun.testRunId}/test-result/${testRun.testResultId}"
Page.nav(HomePage).navigateToUrl(url)

'Verify general components are displayed correctly'
Page.nav(TestResultDetailPage).verifyTabVisible("Result", "Requests", "Test Objects", "Re-runs")
							   .verifyTabSelected("Result")
							   .verifyTestResultStatus(".*")
							   .verifyTestResultDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
							   .verifySectionsVisible("Defects","Error message","Failed Assertions","Logs")
							   .verifyTestResultProfile(".*")
							   .verifyErrorMessage(".*")
							   .verifyAttachmentVisible("")
							   .verifyFailedAssertionVisible("")
							   .verifyErrorLogVisible()
							   .verifyFullLogVisible()

'Verify defect table is displayed correctly'
Page.nav(PlatformTable).verifyTableContainsHeaders("ID", "Summary", "Status", "Severity", "priority", "Created at")
					   .verifyNoDataDisplay()