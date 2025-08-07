import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage


String spreadsheetId = "1RgVc2VaHLd36D8G1bJoWtJ-lB0KetYtmmXCRIxsy4zw"
String reportName = "Requirement Traceability"
String range = reportName + "!A2:D"

Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Sample ADO Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab("Reports").clickNavItemTab("All Reports").hoverExpand()
Page.nav(ReportLibraryPage).clickMetric(reportName)

'Performance Test'
Page.nav(ReportPage).waitForLoadingSpinDisappearAndRecordLoadingTime(spreadsheetId, range, false)

'Accessibility Test'
