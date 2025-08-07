import org.apache.commons.lang.WordUtils

import com.kms.katalon.core.annotation.SetUp

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.AdvancedFilter
import katalon.pages.platform.common.Breadcrumbs
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.Pagination
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage

Credential user = Page.nav(Credential).getCredentials().inProject('RA Sample ADO Project').getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

Page.nav(HomePage).navigateTo(user.projectId)

'Users go to the Report Library Page'
Page.nav(NavBar).hoverNavItemTab('Reports').clickNavItemTab('All Reports')

Page.nav(ReportLibraryPage).clickMetric(reportName).waitUntilPageIsDisplayed()

'Verify title'
Page.nav(Breadcrumbs).verifyDisplayedBreadcrumbsIsOnPage(reportName)

'Verify the default filter of Scope'
Page.nav(AdvancedFilter)
	.switchEmbeddedSupersetIFrame()
	.verifyFilterValue(sprintFilter, 'Active')
	.clickFilter(sprintFilter)

'Verify all values of Scope'
for(subFilter in subFilters) {
	Page.nav(AdvancedFilter).verifySubFilterVisible(subFilter)
}

'Verify Current content'
Page.nav(AdvancedFilter)
	.clickSubFilter(currentSubFilter)
	.verifyContentTextMatch(currentContent)
	.pressEsc()

'Setup other filters'
Page.nav(AdvancedFilter).clickFilter(sprintFilter).clickSubFilter(iterationSubFilter).selectFilterOption(sprintFilter, 'Post-GA3')

Page.nav(ReportPage).clickApplyFilters().waitForChartLoadingCompletely().verifyNoErrorHappen()

'Verify the default filter'
Page.nav(AdvancedFilter).verifyMultipleChooseFilterValue(coverageStatusFilter, '')

'Verify column title'
Page.nav(PlatformTable).verifyTableContainsHeaders(requirementsHeader, testCasesHeader, testExecutionResultsHeader, defectsHeader)

'Verify cell content -> first row only'
Page.nav(PlatformTable).targetRow(1)

'- Verify requirements'
String previousStatus = ""
for(status in requirementStatuses) {
	Page.nav(AdvancedFilter)
		.clickMultipleChooseFilter(coverageStatusFilter)
		.selectFilterOptions(WordUtils.capitalize(status))
	
	if(previousStatus.compareTo("") != 0) {
		Page.nav(AdvancedFilter).selectFilterOptions(WordUtils.capitalize(previousStatus))
	}
	
	Page.nav(ReportPage).clickApplyFilters().waitForChartLoadingCompletely(10)
	Page.nav(PlatformTable).verifyCellContentMatch(requirementsHeader, "(.*\n)*($status)(\n.*)*")
		
	previousStatus = status
}

'- Verify test cases'
'- Verify test execution results'
'- Verify defects'
'-- Not covered: Should not have execution and bug'
Page.nav(PlatformTable)
	.verifyCellContentNotMatch(testCasesHeader, textExecutionResultsRegex)
	.verifyCellContentNotMatch(testExecutionResultsHeader, textExecutionResultsRegex)
'-- Partially covered: Have failed test result and bug'
'--- Filter by Partially covered'
Page.nav(AdvancedFilter)
	.clickMultipleChooseFilter(coverageStatusFilter)
	.selectFilterOptions(WordUtils.capitalize(requirementStatuses[1]))
	.selectFilterOptions(WordUtils.capitalize(requirementStatuses[2]))
Page.nav(ReportPage).clickApplyFilters().waitForChartLoadingCompletely(10)
'--- Verification'
Page.nav(PlatformTable)
	.verifyCellContentMatch(testCasesHeader, testCaseStatusesRegex)
	.verifyCellContentMatch(testCasesHeader, textExecutionResultsRegex)
	.verifyCellContentMatch(testExecutionResultsHeader, textExecutionResultsRegex)
	.verifyCellContentMatch(testExecutionResultsHeader, textExecutionInfoRegex)
	.verifyCellContentMatch(defectsHeader, defectsRegex)

'Verify that user is able to apply all single filter without any error'
Page.nav(ReportPage).clickResetFilters()
					.waitForChartLoadingCompletely()
					.verifyNoErrorHappen()

'- Verify pagination'
Page.nav(Pagination).verifyPaginationIsDisplayed("Requirements")

@SetUp
def setUp() {
	reportName = "Requirement Traceability"
	sprintFilter = 'Sprint'
	releaseFilter = 'Release'
	iterationSubFilter = 'Iteration'
	currentSubFilter = 'Current'
	coverageStatusFilter = 'Coverage Status'
	
	requirementsHeader = "REQUIREMENTS"
	testCasesHeader = "TEST CASES"
	testExecutionResultsHeader = "TEST EXECUTION RESULTS"
	defectsHeader = "DEFECTS"
	
	currentContent = "Show all existing records in the system with their latest status."
	
	requirementStatuses = ["Fully covered", "Partially covered", "Not covered"]
	List<String> testCaseStatuses = ["Draft","Ready to Review", "Review","Published", "Inactive"]
	List<String> textExecutionResults = ["Passed", "Failed", "Skipped" ,"Blocked", "Error"]
	List<String> textExecutionInfos = ["","Executor", "Configuration"]
	subFilters = ["Current", "Iteration"]
	
	testCaseStatusesRegex = "(.*\n)*(${testCaseStatuses.join("|")})(\n*.)*"
	textExecutionResultsRegex = "(.*\n)*(${textExecutionResults.join("|")})(\n*.)*"
	textExecutionInfoRegex = "${textExecutionInfos.join("(.*\n)*")}(\n*.)*"
	defectsRegex = "(.*)(\\d|\\w)*(.*)"
}