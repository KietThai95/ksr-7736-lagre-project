import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.pages.platform.common.AdvancedFilter
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SearchTextbox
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
Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the All Reports and select the Metric'
Page.nav(NavBar).expand().clickReportsTab().clickSubReportTab("Test Runs").collapse()
Page.nav(ReportLibraryPage).waitUntilPageIsDisplayed()

'Verify the filter of Test run list'
Page.nav(ReportLibraryPage).waitUntilPageIsDisplayed()

Page.nav(Filter).verifyTestRunListFilter()

String defaultDateFilter = 	"Daily - " + Page.nav(DateTimeUtility).nextNDays(-6, "yyyy-MM-dd") +" to "+ Page.nav(DateTimeUtility).nextNDays(0, "yyyy-MM-dd")
'Verify filter metrics by date'
Page.nav(AdvancedFilter).clickFilter(defaultDateFilter)
					.selectDate("2024-08-01")
					.selectDate("2024-08-31")
					.clickApplyButton()

'Verify the header table of Test run list'
Page.nav(SearchTextbox).inputSearchWithBebounce("124")
					
Page.nav(PlatformTable).targetRow(1)
					   .verifyCellContent("name", "Test With Safari By Suite #124")