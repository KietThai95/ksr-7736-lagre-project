import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown

import external.enums.IssueTypeStrings
import external.models.AdoCredential
import external.models.JiraCredential
import external.services.AdoService
import external.services.JiraService
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.pages.platform.reports.ReportDefectDialog
import katalon.pages.platform.reports.TestRunDetailPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.reports.DefectService

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

'Users go to the Test Run Report - Test Results'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRunId}/test-runs"
Page.nav(HomePage).navigateToUrl(url)

'Click bug button'
Page.nav(TestRunDetailPage).clickBugBtn()

'Select ALM project'
switch(almType) {
	case "Jira":
		Page.nav(ReportDefectDialog).selectProject((new JiraCredential()).projectName)
		break
	case "Ado":
		Page.nav(ReportDefectDialog).selectProject((new AdoCredential()).projectName)
		break
}

'Click Link existing input'
Page.nav(ReportDefectDialog).clickLinkExistingInput()

'Input issue id'
Page.nav(ReportDefectDialog)
	.inputLinkExisting(issueKey)
	.clickFirstLinkExistingOption()

'Click link button'
Page.nav(ReportDefectDialog).clickLinkBtn()

'Verify'
'- Successfully link message'
Page.nav(ToastMessage)
	.verifyMessage("Successfully linked to defect ${existingIssue}")
	.clickViewDefectButton()
	.switchTab(1)
	.closeTab(1)
	.switchTab(0)
	.refreshPage()

'Verify'
'- The defect id is linked and displayed'
Page.nav(TestRunDetailPage).verifyDefectOfTestResult(testResultId.toString(), issueKey)

@SetUp
def setUp() {
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
	
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
		
	Page.nav(UserService).getRequestHeader(user.projectId)
	
	def executionTestResult = Page.nav(SearchService).searchExecutionTestResult(Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0]
		
	testRunId = executionTestResult.execution.order
	testResultId = executionTestResult.id
	
	switch(almType) {
		case "Ado":
			issueKey = Page.nav(AdoService).searchWorkItemsByQuery()[0].id.toString()

			existingIssue = "ID-$issueKey"
			break
			
		case "Jira":
			issueKey = Page.nav(JiraService).searchIssueByJQL([IssueTypeStrings.BUG.getValue()])[0].key
			
			existingIssue = issueKey
			break
	}
}

@TearDown
def tearDown() {
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
	
	def externalIssueId = Page.nav(SearchService).searchExecutionTestResultById(testResultId, Long.parseLong(user.projectId))
		.parseResponseBodyToJsonObject()
		.content[0].externalIssues[0].id
	
	Page.nav(DefectService).removeDefectLink(externalIssueId, testResultId)
}