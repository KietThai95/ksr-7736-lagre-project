import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.pages.platform.reports.ReportLibraryPage

Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Sample Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab("Reports").clickNavItemTab("All Reports")
Page.nav(ReportLibraryPage).clickMetric(report)
						   .waitUntilPageIsDisplayed()
						   .switchEmbeddedSupersetIFrame()
						   .waitUntilPageIsDisplayed()

String[] listWidgets = widgets.toString().split(",")
for(String widget : listWidgets) {
	Page.nav(DashboardPage).verifyDashboardWidgetVisible(widget)
}						   

String[] listTableColumns = tableColumns.toString().split(",")
Page.nav(PlatformTable).targetTable("main")
		    		   .verifyTableContainsHeaders(listTableColumns)