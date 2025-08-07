import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.AdvancedFilter
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage
import katalon.utilities.DateTimeUtility


Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Solid Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab("Reports").clickNavItemTab("All Reports")
Page.nav(ReportLibraryPage).clickMetric("Test Case Activity During Period By Status").waitUntilPageIsDisplayed()

'Verify the default filter'
String dateRange = DateTimeUtility.nextNDays(-28,"yyyy-MM-dd") +" to "+  DateTimeUtility.currentDay("yyyy-MM-dd")
Page.nav(Filter).switchEmbeddedSupersetIFrame()
				.verifyFilterValue('Date range', dateRange)
				.verifyMultipleChooseFilterValue('Test case type')
				.verifyFilterValue('Interval', 'Daily')

'Verify that user is albe to apply date range filter without any error'		
Page.nav(AdvancedFilter).clickFilter('Date range')
					.selectDate(DateTimeUtility.nextNDays(-90, "yyyy-MM-dd"))
					.selectDate(DateTimeUtility.nextNDays(-1, "yyyy-MM-dd"))
					.clickApplyButton()
													
Page.nav(ReportPage).clickApplyFilters()
					.waitForChartLoadingCompletely()
					.verifyNoErrorHappen()

'Verify that user is albe to apply all single filter without any error'
TestData filters = TestDataFactory.findTestData('Data Files/Platform/Reports/Test Cases/AC-FA049525')
for (row = 1; row <= filters.getRowNumbers(); row++) {

String filterName = filters.getValue("Filter", row)
if(filters.getValue("Type", row) == "Multichoose") {
	Page.nav(Filter).clickMultipleChooseFilter(filterName)
} else Page.nav(Filter).clickFilter(filterName)

Page.nav(Filter).selectFilterOptions(filters.getValue("Option", row))
Page.nav(ReportPage).clickApplyFilters()
					.waitForChartLoadingCompletely()
					.verifyNoErrorHappen()
}
