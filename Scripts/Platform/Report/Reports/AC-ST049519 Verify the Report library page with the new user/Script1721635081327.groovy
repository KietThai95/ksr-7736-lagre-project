import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.AdvancedFilter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.utilities.DateTimeUtility

TestRun testRun = Page.nav(TestRun)
	.getTestRuns()
	.withName("API Daily Run")
	.getFirst()

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inOrg("Katalon on Katalon")
	.inProject(testRun.projectName)
	.getFirst()
	
'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Users go to the Test Run Report - Summary'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs"
Page.nav(HomePage).navigateToUrl(url)

'Users go to the Report Library Page'
Page.nav(NavBar).expand().clickReportsTab().clickSubReportTab("All Reports").collapse()

'Verify the UI of Metric tab'
Page.nav(ReportLibraryPage).verifySearchIsDisplayed()
						   .verifyFilterIsDisplayed()

Page.nav(PlatformTable).verifyTableContainsHeaders("NAME", "CREATOR", "CREATED AT", "LAST MODIFIED")
					   .targetRow(1)
					   .verifyCellContent("NAME", "Test Run Report")		
					   .verifyCellContent("CREATOR", "Katalon")
					   .targetRow(2)
					   .verifyCellContent("NAME", "Test Run Trend")
					   .verifyCellContent("CREATOR", "Katalon")
					   .targetRow(3)
					   .verifyCellContent("NAME", "Test Run Duration")
					   .verifyCellContent("CREATOR", "Katalon")
					   .targetRow(4)
					   .verifyCellContent("NAME", "Failure Rate")
					   .verifyCellContent("CREATOR", "Katalon")

'Verify searching metrics by name'
Page.nav(ReportLibraryPage).inputSearch("Failure Rate")

Page.nav(PlatformTable).sleep(5)
					   .targetRow(1)
					   .verifyCellContent("NAME", "Failure Rate")
					   .verifyCellContent("CREATOR", "Katalon")
					   
Page.nav(ReportLibraryPage).clearSearch()
						   
Page.nav(PlatformTable).verifyTableContainsHeaders("NAME", "CREATOR", "CREATED AT", "LAST MODIFIED")
						.targetRow(1)
						.verifyCellContent("NAME", "Test Run Report")
						.verifyCellContent("CREATOR", "Katalon")
						.targetRow(2)
						.verifyCellContent("NAME", "Test Run Trend")
						.verifyCellContent("CREATOR", "Katalon")
						.targetRow(3)
						.verifyCellContent("NAME", "Test Run Duration")
						.verifyCellContent("CREATOR", "Katalon")
						.targetRow(4)
						.verifyCellContent("NAME", "Failure Rate")
						.verifyCellContent("CREATOR", "Katalon")

'Verify filter metrics by date'
Page.nav(AdvancedFilter).clickFilter("Created at: All")
					.selectDate(Page.nav(DateTimeUtility).nextNDays(-7, "yyyy-MM-dd"))
					.selectDate(Page.nav(DateTimeUtility).nextNDays(-1, "yyyy-MM-dd"))
					.clickApplyButton()
					
Page.nav(PlatformTable).verifyNoDataDisplay()