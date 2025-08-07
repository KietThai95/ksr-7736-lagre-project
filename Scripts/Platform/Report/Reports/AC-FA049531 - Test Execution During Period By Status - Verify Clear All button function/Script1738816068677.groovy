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
Page.nav(ReportLibraryPage).clickMetric("Test Execution During Period By Status").waitUntilPageIsDisplayed()

'Verify the default filter'
String dateRange = DateTimeUtility.nextNDays(-28,"yyyy-MM-dd") +" to "+  DateTimeUtility.currentDay("yyyy-MM-dd")
Page.nav(Filter).switchEmbeddedSupersetIFrame()
				.verifyFilterValue('Date range', dateRange)
				.verifyMultipleChooseFilterValue('Execution type')
				.verifyFilterValue('Interval', 'Daily')

'Setup other filters'		
Page.nav(AdvancedFilter).clickFilter('Date range')
					.selectDate(DateTimeUtility.nextNDays(-90, "yyyy-MM-dd"))
					.selectDate(DateTimeUtility.nextNDays(-1, "yyyy-MM-dd"))
					.clickApplyButton()
Page.nav(Filter).clickMultipleChooseFilter('Execution type')
				.selectFilterOptions('Automated')
				.selectFilterOptions('Manual')
				.clickFilter('Interval')
				.selectFilterOptions('Weekly')
				
Page.nav(ReportPage).clickApplyFilters()
					.waitForChartLoadingCompletely()
					.verifyNoErrorHappen()

'Verify that user is albe to apply all single filter without any error'
Page.nav(ReportPage).clickResetFilters()
					.waitForChartLoadingCompletely()
					.verifyNoErrorHappen()

'Verify the default filter'
Page.nav(Filter).verifyFilterValue('Date range', dateRange)
				.verifyMultipleChooseFilterValue('Execution type')
				.verifyFilterValue('Interval', 'Daily')
