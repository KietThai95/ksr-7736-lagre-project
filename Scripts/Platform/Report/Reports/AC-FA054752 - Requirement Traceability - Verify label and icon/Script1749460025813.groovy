import com.kms.katalon.core.annotation.SetUp

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.AdvancedFilter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.PlatformTable
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage

'Get user credential'
Credential user = Page.nav(Credential).getCredentials().inProject('RA Sample ADO Project').getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()
Page.nav(HomePage).navigateTo(user.projectId)

'Go to All Reports page > Requirement Traceability'
Page.nav(NavBar).hoverNavItemTab('Reports').clickNavItemTab('All Reports')
Page.nav(ReportLibraryPage).clickMetric(reportName).waitUntilPageIsDisplayed().switchEmbeddedSupersetIFrame()

'Filter by Sprint'
Page.nav(AdvancedFilter).clickFilter(sprintFilter).selectFilterOption(sprintFilter, 'Post-GA3')
Page.nav(ReportPage).clickApplyFilters().waitForChartLoadingCompletely()

'Target the first row only'
Page.nav(PlatformTable).targetRow(1)

'Verify'
'- Requirement should have: icon, id, name, coverage status, detail information'
for(String element : requirement.keySet()) {
	Page.nav(PlatformTable).verifyCellSubItem(requirementsHeader, requirement.get(element))
}

'- Test case should have: id, publishing status, latest run status, name'
for(String element : testCase.keySet()) {
	Page.nav(PlatformTable).verifyCellSubItem(testCasesHeader, testCase.get(element))
}

'- Test execution results should have: id, run status, executor, configuration'
for(String element: testExecutionResult.keySet()) {
	Page.nav(PlatformTable).verifyCellSubItem(testExecutionResultsHeader, testExecutionResult.get(element))
}

'- Defect should have: icon, id, alm status, name'
for(String element: defect.keySet()) {
	Page.nav(PlatformTable).verifyCellSubItem(defectsHeader, defect.get(element))
}

@SetUp
def setUp() {
	reportName = "Requirement Traceability"
	sprintFilter = 'Sprint'
	
    requirementsHeader = "REQUIREMENTS"
	testCasesHeader = "TEST CASES"
	testExecutionResultsHeader = "TEST EXECUTION RESULTS"
	defectsHeader = "DEFECTS"
	
	requirement = [
		"icon": "img[@aria-label]",
		"infoIcon": "img[@alt='Info icon']",
		"coverageStatus": "*[contains(@class,'MuiChip-root')]",
		"reqLink": "a",
		"reqSummary": "*[contains(@class,'MuiBox-root')]/span"
	]
	
	testCase = [
		"tcLink": "a",
		"publishingStatus": "*[contains(@class,'MuiChip-root')]",
		"latestRunStatus": "*[contains(@class,'MuiBox-root') and text()]",
		"tcTitle": "*[contains(@class,'MuiBox-root')]/span"
	]
	
	testExecutionResult = [
		"terLink": "a//following-sibling::*[contains(@class,'MuiBox-root') and text()]",
		"configuration": "*[contains(@class,'MuiSvgIcon-root')]/following-sibling::*[text()]"
	]
	
	defect = [
		"link": "a",
		"icon": "*[@xmlns]",
		"status": "*[contains(@class,'MuiChip') and text()]",
		"summary": "*[contains(@class,'MuiBox-root')]/span"
	]
}