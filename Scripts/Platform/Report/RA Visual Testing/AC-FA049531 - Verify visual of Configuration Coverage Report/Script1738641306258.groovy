import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage


Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Solid Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(DashboardPage).waitUntilPageIsDisplayed()

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab("Reports").clickNavItemTab("All Reports")
Page.nav(ReportLibraryPage).clickMetric("Configuration Coverage")
						   .waitUntilPageIsDisplayed()

'Switch IFrame'
Page.nav(ReportPage).switchEmbeddedSupersetIFrame()
					.waitUntilPageIsDisplayed()
					.waitForChartLoadingCompletely()

'Check visual of Home Dashboard'
WebUI.takeScreenshotAsCheckpoint("Configuration Coverage Page")