
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.TestRunDetailPage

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
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRun.testRunId}/defect"
Page.nav(HomePage).navigateToUrl(url)

'Verify general components are displayed correctly'
Page.nav(TestRunDetailPage).verifyTabVisible("Summary", "Test Results", "Files", "Defects")
						   .verifyTabSelected("Defects")
						   .verifyTestRunStatus(".*")
						   .verifyTestRunDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
						   .verifyTestRunProfile(".*")
						   .verifyLinkToAReleaseButtonDisplay()
						   .verifyEllipsisBtnButtonDisplay()

'Verify defect table is displayed correctly'
Page.nav(PlatformTable).verifyTableContainsHeaders("ID", "Summary", "Status", "Severity", "priority", "Created at", "Test Result")
					   .verifyNoDataDisplay()