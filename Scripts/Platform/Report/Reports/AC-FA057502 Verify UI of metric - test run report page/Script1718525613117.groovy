
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage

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

'Navigate to Home Page'
Page.nav(HomePage).navigateTo(user.projectId)

'Click Report menu and then click Metric'
Page.nav(NavBar).expand().clickReportsTab().clickSubReportTab("All Reports").collapse()
Page.nav(ReportLibraryPage).clickMetric("Test Run Report").waitUntilPageIsDisplayed()

'Switch IFrame'
Page.nav(ReportLibraryPage).switchIFrame()

'Verify the title table of Test run list'
Page.nav(ReportLibraryPage).waitUntilPageIsDisplayed()
Page.nav(Filter).verifyDefaultFilterIsVisible()

Page.nav(PlatformTable).targetTable("main")
					   .verifyTableContainsHeaders("STATUS", "ID", "NAME", "PROFILE", "DURATION", "ENVIRONMENT", "TIME STARTED","TEST RESULT STATUS", "CONFIGURATION")


