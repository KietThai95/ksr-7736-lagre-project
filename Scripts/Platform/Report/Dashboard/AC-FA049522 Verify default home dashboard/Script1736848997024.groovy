
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestDataFactory

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.DashboardPage
import katalon.utilities.DateTimeUtility


Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Solid Project")
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)
Page.nav(DashboardPage).waitUntilPageIsDisplayed()
					   .verifyWindownTitleMatch("Analytics & Trends Dashboard - Katalon TestOps")

'Switch IFrame'
Page.nav(DashboardPage).switchEmbeddedSupersetIFrame()
					   .waitUntilPageIsDisplayed()

'Verify the list chart is displayed'
def widgetList = TestDataFactory.findTestData('Data Files/Platform/Reports/Test Cases/AC-FA049522')
for (row = 1; row <= widgetList.getRowNumbers(); row++) {
	Page.nav(DashboardPage).verifyDashboardWidgetVisible(widgetList.getObjectValue(1, row))
}

String dateRange ="From"+ DateTimeUtility.nextNDays(-28,"dd MMM yyyy") +" to"+  DateTimeUtility.currentDay("dd MMM yyyy")

'Verify the default filter'
Page.nav(Filter).verifyFilterValue('Interval', 'Weekly')
				.verifyFilterValue('From', dateRange)
				
'Verify list button in Dashboard'
Page.nav(DashboardPage).verifyBtnNotClickable('Reset')
					   .verifyOptionBtnClickable()
					   .clickOptionBtn()
					   .verifyMenuItemVisable("Edit dashboard")
					   .verifyMenuItemVisable("Use Katalon's template")