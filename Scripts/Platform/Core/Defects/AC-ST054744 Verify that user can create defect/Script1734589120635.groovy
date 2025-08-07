import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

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

'Click Create Defect tab'
Page.nav(ReportDefectDialog).clickCreateDefectTab()

''
switch(almType) {
	case "Ado":
		Page.nav(ReportDefectDialog)
			.selectProject((new AdoCredential()).projectName)
			.inputTitle(title)
		break
	case "Jira":
		Page.nav(ReportDefectDialog)
			.selectProject((new JiraCredential()).projectName)
			.inputSummary(title)
		break
}

'Click Create button'
Page.nav(ReportDefectDialog).clickCreateBtn()

'Verify'
'- Successfully link message'
Page.nav(ToastMessage)
	.verifyMessage("Successfully created new defect")
	.clickViewDefectButton()
	.switchTab(1)
	.closeTab(1)
	.switchTab(0)
	.refreshPage()

'Verify'
'- The defect id is linked and displayed'
Page.nav(TestRunDetailPage).verifyDefectVisible(testResultId.toString())
issueId = Page.nav(TestRunDetailPage).getDefectId(testResultId.toString())

Page.nav(TestRunDetailPage).clickTestResultDetailBtn().switchTab(1)
String expectedDescription = "- Katalon Test Result Link: ${WebUI.getUrl()}\n- Error Message:(.+)\n- Expected result:(.+)\n- Root cause:(.+)\n"

''
switch(almType) {
	case "Ado":
		String description = Page.nav(AdoService).getWorkItem(issueId)
			.parseResponseBodyToJsonObject()
			.fields.getAt("System.Description")
			
		WebUI.verifyMatch(description, expectedDescription, true)
		break
	case "Jira":
		String description = Page.nav(JiraService).getIssue(issueId)
			.parseResponseBodyToJsonObject()
			.fields.description
			
		WebUI.verifyMatch(description, expectedDescription, true)
		break
}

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
	title = "AC-ST054744 " + System.currentTimeMillis()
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