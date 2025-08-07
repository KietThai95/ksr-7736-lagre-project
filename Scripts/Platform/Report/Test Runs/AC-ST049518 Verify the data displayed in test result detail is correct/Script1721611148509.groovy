import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestResult
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.TestResultDetailPage
import katalon.pages.platform.reports.TestRunDetailPage
import katalon.pages.platform.reports.TestRunsListPage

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

TestResult testResult = Page.nav(TestResult)
							.getTestResults()
							.withName(testResultName)
							.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Users go to the Test Run Report - Summary'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs"
Page.nav(HomePage).navigateToUrl(url)
Page.nav(TestRunsListPage).openTestRun(testRun.testRunName)

'Open Test Result'						  
Page.nav(TestRunDetailPage).selectTab("Test Results")
							.openTestResult(testResultName)
							.switchTab(1)
						   
'Verify defect table is displayed correctly'
'Verify general components are displayed correctly'
Page.nav(TestResultDetailPage).verifyTabVisible("Result", "Requests", "Test Objects", "Re-runs")
							   .verifyTabSelected("Result")
//							   .verifyTestResultStatus(testResult.status)
							   .verifyTestResultDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
							   .verifySectionsVisible("Defects","Error message","Failed Assertions","Logs")
							   .verifyTestResultProfile(testRun.profile)
							   .verifyFailedAssertionVisible(testResult.failedAssertions)
							   .verifyErrorLogVisible()
							   .verifyFullLogVisible()
							   
'Verify defect table is displayed correctly'
Page.nav(PlatformTable).targetTable("Defects")
					   .verifyTableContainsHeaders("ID", "Summary", "Status", "Severity", "priority", "Created at", "assignee")
					   .verifyNoDataDisplay()