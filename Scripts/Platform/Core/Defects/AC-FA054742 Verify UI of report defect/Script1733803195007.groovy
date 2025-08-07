import com.kms.katalon.core.annotation.SetUp

import external.models.AdoCredential
import external.models.JiraCredential
import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportDefectDialog
import katalon.pages.platform.reports.TestRunDetailPage
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService as UserService

Credential user = Page.nav(Credential).getCredentials().withRole(role).inProject(project).getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)

'Users go to the Test Run Report - Test Results'
String url = "${GlobalVariable.platformUrl}project/${user.projectId}/ra/test-runs/${testRunId}/test-runs"

Page.nav(HomePage).navigateToUrl(url)

'Verify'

'- Role member: Bug icon button is not clickable'

'- Role Test lead, tester: Bug icon button is clickable'
switch (role) {
    case 'Member':
    case 'User':
        Page.nav(TestRunDetailPage).verifyBugBtnNotPresent()

        return null
}

Page.nav(TestRunDetailPage).verifyBugBtnClickable()

'Click bug button'
Page.nav(TestRunDetailPage).clickBugBtn()

'Verify'

'- Report defect dialog is displayed'
Page.nav(ReportDefectDialog).verifyDialogDisplayed()

// Jira
'Select Jira project'
Page.nav(ReportDefectDialog).selectProject(new JiraCredential().projectName)

'Verify'

'- Link to existing Jira defect is displayed'
Page.nav(ReportDefectDialog).verifyListIssueOptionIsDisplayed()

'Click Link existing input'
Page.nav(ReportDefectDialog).clickLinkExistingInput()

'Verify'

'- "No option" is displayed'

'- "+ Create new issue" button is displayed'
Page.nav(ReportDefectDialog).verifyListIssueOptionIsDisplayed().pressEsc()

'Click Create Defect tab'
Page.nav(ReportDefectDialog).clickCreateDefectTab()

'Verify'

'- Create jira defect is displayed'
Page.nav(ReportDefectDialog).verifyCreateJiraDefectDisplayed()

// ADO
'Select Ado project'
Page.nav(ReportDefectDialog).selectProject((new AdoCredential()).projectName)

'Click link existing tab'
Page.nav(ReportDefectDialog).clickLinkExistingTab()

'Verify'

'- Link to existing Ado defect is displayed'
Page.nav(ReportDefectDialog).verifyLinkToExistingAdoDefectDisplayed()

'Click Link existing input'
Page.nav(ReportDefectDialog).clickLinkExistingInput()

'Click Create Defect tab'
Page.nav(ReportDefectDialog).clickCreateDefectTab()

'Verify'

'- Create ADO defect is displayed'
Page.nav(ReportDefectDialog).verifyCreateAdoDefectDisplayed()

Page.nav(ReportDefectDialog).selectProject(prjAdoWithoutBugItem)

'Verify'

'- No option message is displayed'
'- "+ Create new work item" button is displayed'
'Click Link existing input'

Page.nav(ReportDefectDialog).clickLinkExistingTab().clickLinkExistingInput()

Page.nav(ReportDefectDialog).verifyLinkToExistingAdoOptionDisplayed().pressEsc()

@SetUp
def setUp() {
    Credential user = Page.nav(Credential).getCredentials().withRole(role).inProject(project).getFirst()

    Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd, user.accountId).getAccessToken()

    Page.nav(UserService).getRequestHeader(user.projectId)

    def executionTestResult = Page.nav(SearchService).searchExecutionTestResult(Long.parseLong(user.projectId)).parseResponseBodyToJsonObject().content[
    0]

    testRunId = executionTestResult.execution.order

    testResultId = executionTestResult.id
}

