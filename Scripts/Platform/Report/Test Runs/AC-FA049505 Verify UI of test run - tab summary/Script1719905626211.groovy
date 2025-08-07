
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

'Users go to the Test Run Report - Summary'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRun.testRunId}"
Page.nav(HomePage).navigateToUrl(url)

'Verify general components are displayed correctly'
Page.nav(TestRunDetailPage).verifyTabVisible("Summary", "Test Results", "Files", "Defects")
						   .verifyTabSelected("Summary")
						   .verifyTestRunStatus(".*")
//							Temp block as bug waiting for make decision on Data format 
//						   .verifyTestRunDate("^[A-Za-z]{3} \\d{2}, \\d{2}:\\d{2}\$")
						   .verifyTestRunDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
						   .verifyTestRunProfile(".*")
						   .verifyLinkToAReleaseButtonDisplay()
						   .verifyEllipsisBtnButtonDisplay()
						   .verifyTotalNumberOfTestResults("\\d+")
						   .verifyNumberOfPassedResult("\\d+")
						   .verifyFailedResultNumber("\\d+")
						   .verifyErrorResultNumber("\\d+")
						   .verifySkippedResultNumber("\\d+") 
						   .verifyIncompleteResultNumber("\\d+")
						   .verifySessionsTableHeader()

'Verify Sessions table is displayed correctly'
Page.nav(PlatformTable).targetTable("Sessions")
					   .verifyTableContainsHeaders("Status","ID", "Script Repository", "Test Environments", "Started", "Duration")

'Verify Failed Test Results table is displayed correctly'
Page.nav(PlatformTable).targetTable("Failed Test Results")
					   .verifyTableContainsHeaders("Summary","Assertions", "Defects")
					   .targetRow(1)
					   .verifyCellContent("Assertions", "\\d+/\\d+|^\$")

'Verify Test Suites table is displayed correctly'
Page.nav(PlatformTable).targetTable("Test Suites")
					   .verifyTableContainsHeaders("Status","Name", "Profile", "Platform", "Started", "Duration", "TOTAL", "PASSED", "FAILED", "ERROR", "INCOMPLETE", "SKIPPED")
					   .targetRow(1)
					   .verifyCellContent("Name", ".*")
					   .verifyCellContent("Profile", ".*")
					   .verifyCellContent("Started", "\\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4} \\d{2}:\\d{2}")
					   .verifyCellContent("Duration", "(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
					   .verifyCellContent("TOTAL", "\\d+")
					   .verifyCellContent("PASSED", "\\d+")
					   .verifyCellContent("FAILED", "\\d+")
					   .verifyCellContent("ERROR", "\\d+")
					   .verifyCellContent("INCOMPLETE", "\\d+")
					   .verifyCellContent("SKIPPED", "\\d+")
					   
'Verify API performance anomalies table is displayed correctly'
Page.nav(PlatformTable).targetTable("API performance anomalies")
					   .verifyTableContainsHeaders("Name","Time", "Average Duration")
					   .verifyNoDataDisplay()