import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestDataFactory
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage

Credential user = Page.nav(Credential)
	.getCredentials()
	.inProject("RA Solid Project")
	.getFirst()
	
'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab("Reports").clickNavItemTab("All Reports")

'Verify the UI of Metric tab'
Page.nav(ReportLibraryPage).verifySearchIsDisplayed()
						   .verifyGridViewEnabled()
						   .clickListViewButton()
						   .verifyListViewEnabled()

'Verify list of reports'
def tableList = TestDataFactory.findTestData('Data Files/Platform/Reports/Test Cases/AC-FA049521')
for (row = 1; row <= tableList.getRowNumbers(); row++) {
	Page.nav(PlatformTable).verifyTableContainsHeaders("REPORT NAME", "CATEGORY", "DESCRIPTION")
						   .targetRow(row)
						   .verifyCellContent("REPORT NAME", tableList.getObjectValue(1, row))
	                       .verifyCellContent("CATEGORY", tableList.getObjectValue(3, row))
						   .verifyCellContent("DESCRIPTION", tableList.getObjectValue(4, row))
}