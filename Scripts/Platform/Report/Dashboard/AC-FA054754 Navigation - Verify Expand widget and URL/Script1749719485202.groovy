import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Dialog
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.pages.platform.reports.ReportPage

'Get user credential'
Credential user = Page.nav(Credential).getCredentials().inProject('RA Sample ADO Project').getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId).waitUntilPageIsDisplayed().switchEmbeddedSupersetIFrame(1)

'Click expand widget'
Page.nav(DashboardPage).clickExpandBtn(chartName).switchToDefaultContent()
Page.nav(Dialog).switchEmbeddedSupersetIFrame(2)
Page.nav(ReportPage).waitForChartLoadingCompletely()

'Filter'
Page.nav(Filter).clickMultipleChooseFilter(filterName).selectFilterOptions(filterValue).waitForProgressBarLoadingCompletely()
String urlAtExpandWidget = WebUI.getUrl()

'Navigation to Report page'
Page.nav(Dialog).switchToDefaultContent().clickButton(reportName)
Page.nav(ReportPage).waitForProgressBarLoadingCompletely().switchEmbeddedSupersetIFrame(1)

'Verify filter'
Page.nav(Filter).verifyMultipleChooseFilterValue(filterName, filterValue)
String urlAtReportPage = WebUI.getUrl()

'Change filter'
'Navigate back'
'Verify the previous report state is kept'

'Navigate back to expanded widget'
'Verify the expanded dialog is opened and all filters are kept'
Page.nav(ReportPage).back().waitForProgressBarLoadingCompletely().switchToDefaultContent()
Page.nav(Dialog).verifyDialogContainsTitle("Widget Details")
Page.nav(Filter).switchEmbeddedSupersetIFrame(2).verifyMultipleChooseFilterValue(filterName, filterValue)

'Open new tab and verify filter'
'- Navigate to Report page with filters'
WebUI.newTab(urlAtReportPage)
Page.nav(ReportPage).waitForProgressBarLoadingCompletely().switchEmbeddedSupersetIFrame(1)
Page.nav(Filter).verifyMultipleChooseFilterValue(filterName, filterValue)
'- Navigate to Expanded Widget page with filters'
WebUI.newTab(urlAtExpandWidget)
Page.nav(ReportPage).waitForChartLoadingCompletely()
Page.nav(Filter).switchEmbeddedSupersetIFrame(2).verifyMultipleChooseFilterValue(filterName, filterValue)

@SetUp
def setUp() {
	chartName = "Test Execution Results Distribution"
	reportName = "Test Results Analysis"
	filterName = "Status"
	filterValue = "Error"
}