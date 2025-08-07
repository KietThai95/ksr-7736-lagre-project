import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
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

'User login to Platform'
Page.nav(SignInPage).enterCredential(user.email, user.pwd).clickLogIn()

'Users go to the Test Run Report - Summary'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs"
Page.nav(HomePage).navigateToUrl(url)

'Open New Test Run'
Page.nav(TestRunsListPage).openTestRun(testRun.testRunName)

'Verify general components are displayed correctly'
Page.nav(TestRunDetailPage).verifyTabVisible("Summary", "Test Results", "Files", "Defects")
						   .verifyTabSelected("Summary")
						   .verifyTestRunType(testRun.type)
						   .verifyTestRunStatus(testRun.status)
						   .verifyTestRunDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
						   .verifyTestRunProfile(testRun.profile)
						   .verifyLinkToAReleaseButtonDisplay()
						   .verifyEllipsisBtnButtonDisplay()
						   .verifyTotalNumberOfTestResults(testRun.total)
						   .verifyNumberOfPassedResult(testRun.passed)
						   .verifyFailedResultNumber(testRun.failed)
						   .verifyErrorResultNumber(testRun.error)
						   .verifySkippedResultNumber(testRun.skipped) 
						   .verifyIncompleteResultNumber(testRun.incomplete)
						   .verifySessionsTableHeader()

'Verify Sessions table is displayed correctly'
Page.nav(PlatformTable).targetTable("Sessions")
					   .verifyTableContainsHeaders("Status","ID", "Script Repository", "Test Environments", "Started", "Duration")
					   .targetRow(1)
					   .verifyCellContent("ID", "\\d+")
					   .verifyCellContent("Script Repository", testRun.repository)
					   
'Verify Failed Test Results table is displayed correctly'
Page.nav(PlatformTable).targetTable("Failed Test Results")
					   .verifyTableContainsHeaders("Summary","Assertions", "Defects")
					   .targetRow(1)
					   .verifyCellContent("Assertions", testRun.assertions)

'Verify Test Suites table is displayed correctly'
Page.nav(PlatformTable).targetTable("Test Suites")
					   .verifyTableContainsHeaders("Status","Name", "Profile", "Platform", "Started", "Duration", "Total")
					   .verifyTableContainsBadgeHeaders("P","F","E","I","S")
					   .targetRow(1)
					   .verifyCellContent("Name", testRun.testRunName)
					   .verifyCellContent("Profile", testRun.profile)
					   .verifyCellContent("Started", "\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}")
					   .verifyCellContent("Duration", "(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
					   .verifyCellContent("Total", testRun.total)
					   .verifyCellContent("P", testRun.passed)
					   .verifyCellContent("F", testRun.failed)
					   .verifyCellContent("E", testRun.error)
					   .verifyCellContent("I", testRun.incomplete)
					   .verifyCellContent("S", testRun.skipped)
					   
'Verify API performance anomalies table is displayed correctly'
Page.nav(PlatformTable).targetTable("API performance anomalies")
					   .verifyTableContainsHeaders("Name","Time", "Average Duration")
					   .verifyNoDataDisplay()