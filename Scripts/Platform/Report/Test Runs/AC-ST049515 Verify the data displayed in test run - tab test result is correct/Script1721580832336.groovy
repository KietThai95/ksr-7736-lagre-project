import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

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
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Users go to the Test Run Report - Summary'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs"
Page.nav(HomePage).navigateToUrl(url)

'Open New Test Run'
Page.nav(TestRunsListPage).openTestRun(testRun.testRunName)

'Verify general components are displayed correctly'
Page.nav(TestRunDetailPage).verifyTabVisible("Summary", "Test Results", "Files", "Defects")
						   .selectTab("Test Results")
						   .verifyTabSelected("Test Results")

'Verify general components are displayed correctly'
Page.nav(TestRunDetailPage).verifyTestRunDuration("(?:(\\d+h\\s*)?)?(?:(\\d+m\\s*)?)?\\d+s")
						   .verifyTestRunProfile(testRun.profile)
						   .verifyLinkToAReleaseButtonDisplay()
						   .verifyEllipsisBtnButtonDisplay()
						   
'Verify Result table is displayed correctly'
Page.nav(PlatformTable).targetTable("main")
					   .verifyTableContainsHeaders("Summary","Assertions", "Defects")
					   .targetRow(3)
					   .verifyCellContent("Assertions",testRun.assertions)