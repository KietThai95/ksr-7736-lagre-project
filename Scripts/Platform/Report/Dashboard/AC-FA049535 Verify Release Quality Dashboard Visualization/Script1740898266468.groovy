
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestDataFactory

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
			   
String baseUrl = "${GlobalVariable.platformUrl}project/${user.projectId}"

'Verify dashboard navigation tabs'
Page.nav(DashboardPage).clickOnTab("Release Quality")
					   .waitUntilPageIsDisplayed()

'Switch IFrame'
Page.nav(DashboardPage).switchEmbeddedSupersetIFrame()
 					  .waitUntilPageIsDisplayed()
					   
'Verify the list chart is displayed'
def widgetList = TestDataFactory.findTestData('Data Files/Platform/Reports/Test Cases/AC-FA049535')
for (row = 1; row <= widgetList.getRowNumbers(); row++) {
	Page.nav(DashboardPage).verifyDashboardWidgetVisible(widgetList.getObjectValue(1, row))
}

'Verify the default filter'
//Temp block waiting for new calendar picker release late this sprint 
//Page.nav(Filter).verifyFilterValue('Interval', 'Weekly')

'Verify list button in Release Quality Dashboard'
Page.nav(DashboardPage).verifyBtnClickable('Configure criteria')
//temp block due to Bug TO-8817 
//						.verifyBtnNotClickable('Reset')
						.verifyBtnClickable('View more')

'Verify list button in Release Quality Dashboard'
Page.nav(DashboardPage).verifyReleaseQualityContextSectionProperty('Start date','-')
					   .verifyReleaseQualityContextSectionProperty('End date','-')
					   .verifyReleaseQualityContextSectionProperty('Description','-')
	