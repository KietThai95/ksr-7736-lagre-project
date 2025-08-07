
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.DatePicker
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.FailureRatePage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.utilities.DateTimeUtility

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inOrg("Katalon on Katalon")
	.inProject("RA Sample Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
'Click Report menu and then click Metric '
Page.nav(NavBar).expand().clickReportsTab().clickSubReportTab("All Reports").collapse()

'Go to the Failure Rate page'
Page.nav(FailureRatePage).clickFailureRateMetric().waitUntilPageIsDisplayed()

'Verify the title table of Test run list'
Page.nav(ReportLibraryPage).switchIFrame()

Page.nav(Filter).verifyDefaultFilterIsVisible()

'Verify The header of test case list'
Page.nav(FailureRatePage).verifyPageTitle()
	.verifyHeaderTable().verifyChartTitle()
