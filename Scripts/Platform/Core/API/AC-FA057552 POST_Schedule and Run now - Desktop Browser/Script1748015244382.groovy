import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import internal.GlobalVariable as GlobalVariable
import katalon.api.APIHelper as APIHelper
import katalon.fw.lib.Credential as Credential
import katalon.fw.lib.Page as Page
import katalon.services.common.LoginService as LoginService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().withRole('Owner').inProject('Platform General').getFirst()

'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

'Get test test suite id and test project id'
getTestSuiteResponce = APIHelper.callAPI(findTestObject('Platform/Core - Execution/Get TestSuite by Name', [('katalonApiUrl') : GlobalVariable.testOpsApiUrl
            , ('token') : GlobalVariable.encodedToken, ('accountUuid') : user.accountUUID, ('projectId') : user.projectId
            , ('testProjectName') : testProjectName, ('testSuiteName') : testSuiteName]))

def testSuiteId = APIHelper.getValueByJsonPath(getTestSuiteResponce, 'content.id[0]')
def testProjectId = APIHelper.getValueByJsonPath(getTestSuiteResponce, 'content[0].testProject.id')

def getTestProjectResponce = APIHelper.callAPI(findTestObject('Platform/Core - Execution/Get Project Infor', [('katalonApiUrl') : GlobalVariable.testOpsApiUrl
            , ('token') : GlobalVariable.encodedToken, ('accountUuid') : user.accountUUID, ('projectId') : user.projectId
            , ('testProjectId') : testProjectId]))

'Get execution Profile Id'
def executionProfileId = APIHelper.getValueByJsonPath(getTestProjectResponce, 'latestJob.runConfiguration.executionProfileId')

def scheduleAndRunResponce = APIHelper.callAPI(findTestObject('Platform/Core - Execution/Post Schedule and Run now - Desktop Browser', 
        [('publicDomainUrl') : GlobalVariable.publicDomainUrl, ('token') : GlobalVariable.encodedToken, ('accountUuid') : user.accountUUID
            , ('projectId') : user.projectId, ('testProjectId') : testProjectId, ('executionProfileId') : executionProfileId, ('testSuiteId') : testSuiteId]))

APIHelper.verifyStatusCode(scheduleAndRunResponce, 200)

