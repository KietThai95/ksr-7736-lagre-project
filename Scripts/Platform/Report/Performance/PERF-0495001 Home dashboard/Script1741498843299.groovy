
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportPage


String spreadsheetId = "1RgVc2VaHLd36D8G1bJoWtJ-lB0KetYtmmXCRIxsy4zw"
String reportName = "Dashboard"
String range = reportName + "!A2:D"

Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Sample Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(ReportPage).waitForLoadingSpinDisappearAndRecordLoadingTime(spreadsheetId, range)