
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage


Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Solid Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(DashboardPage).waitUntilPageIsDisplayed()

'Switch IFrame'
Page.nav(DashboardPage).switchEmbeddedSupersetIFrame()
					   .waitUntilPageIsDisplayed()

					   
String baseUrl = "${GlobalVariable.platformUrl}project/${user.projectId}"

'Verify dashboard navigation tabs'
Page.nav(DashboardPage).switchToDefaultContent()
					   .verifyTabIsSelected("Analytics & Trends")
					   .verifyTabIsNotSelected("Live Monitor")
					   .verifyTabIsNotSelected("Release Health")
					   .verifyCurrentURLContains("${baseUrl}/home/analytics-trends?")
					   .switchEmbeddedSupersetIFrame()
					   .verifySubHeaderText("Analyze performance, identify patterns, and review quality trends over specific date ranges.")
					   .switchToDefaultContent()
					   .clickOnTab("Live Monitor")
					   .verifyTabIsSelected("Live Monitor")
					   .verifyCurrentURLContains("${baseUrl}/home/live-monitor")
					   .switchEmbeddedSupersetIFrame()
					   .verifySubHeaderText("Monitor real-time test operations, quality metrics, and critical alerts as they happen.")
					   .verifyOptionBtnNotPresent()
					   .switchToDefaultContent()
					   .clickOnTab("Release Health")
					   .verifyTabIsSelected("Release Health")
					   .verifyCurrentURLContains("${baseUrl}/home/release-health")
					   .verifyOptionBtnNotPresent()
					   .switchEmbeddedSupersetIFrame()
					   .verifySubHeaderText("Track progress and assess the quality of specific releases or sprints against defined criteria.")