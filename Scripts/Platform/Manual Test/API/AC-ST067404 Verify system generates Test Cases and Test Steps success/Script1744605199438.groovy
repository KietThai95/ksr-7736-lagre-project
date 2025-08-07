import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

import internal.GlobalVariable
import katalon.api.APIHelper
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginManualTestService


'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential).getCredentials().withRole('Owner').inProject('Quality Engineers').getFirst()

'User login to Manual Test Service'
Page.nav(LoginManualTestService).loginWithOpenId(user.grantType, user.email, user.clientId, user.scope, user.pwd).getToken()

String uuid = UUID.randomUUID().toString()
GlobalVariable.idempotencyKey = uuid

'Start Session With Question'
startSessionWithQuestion = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Start Session With Question'))
APIHelper.verifyStatusCode(startSessionWithQuestion, 200)
def extractedSessionId = APIHelper.getValueFromResponseByKey(startSessionWithQuestion, 'sessionId')

'Get question list'
getQuestionList = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Get question list', 
													[('sessionId') : extractedSessionId]))
APIHelper.verifyStatusCode(getQuestionList, 200)
def extractedFirstQuestionsId = APIHelper.getValueByJsonPath(getQuestionList, 'questions[0].id')

'Answer the first Question'
answerTheFirstQuestion = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Answer the first Question',
						[('firstQuestionsId') : extractedFirstQuestionsId]))
APIHelper.verifyStatusCode(answerTheFirstQuestion, 200)

'Start Gen TCs'
startGenTCs = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Start Gen TCs',
							[('sessionId') : extractedSessionId]))
APIHelper.verifyStatusCode(startGenTCs, 200)

'Get Test Cases List is generated'
getTCsList = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Get TCs list',
							[('sessionId') : extractedSessionId]))
extractedGenerateStatus = APIHelper.getValueFromResponseByKey(getTCsList, 'generateStatus')
if(extractedGenerateStatus == 'GENERATING_TEST_CASES') {
	WS.delay(GlobalVariable.smallSleepTime)
	if (extractedGenerateStatus == 'GENERATING_TEST_CASES') {
		WS.delay(GlobalVariable.sleepSomeTime)
		getTCsList = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Get TCs list',
			[('sessionId') : extractedSessionId]))
	}
	else
		getTCsList = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Get TCs list',
			[('sessionId') : extractedSessionId]))
}
APIHelper.verifyStatusCode(getTCsList, 200)
GlobalVariable.firstTestCaseId = APIHelper.getValueByJsonPath(getTCsList, 'testCases[0].id')
GlobalVariable.firstTestCaseName = APIHelper.getValueByJsonPath(getTCsList, 'testCases[0].name')
GlobalVariable.firstTestCaseDescription = APIHelper.getValueByJsonPath(getTCsList, 'testCases[0].description')
GlobalVariable.firstTestCasePreCondition = APIHelper.getValueByJsonPath(getTCsList, 'testCases[0].preCondition')

def secondTestCaseId = APIHelper.getValueByJsonPath(getTCsList, 'testCases[1].id')
GlobalVariable.secondTestCaseName = APIHelper.getValueByJsonPath(getTCsList, 'testCases[1].name')
GlobalVariable.secondTestCaseDescription = APIHelper.getValueByJsonPath(getTCsList, 'testCases[1].description')
GlobalVariable.secondTestCasePreCondition = APIHelper.getValueByJsonPath(getTCsList, 'testCases[1].preCondition')

def thirdTestCaseId = APIHelper.getValueByJsonPath(getTCsList, 'testCases[2].id')
GlobalVariable.thirdTestCaseName = APIHelper.getValueByJsonPath(getTCsList, 'testCases[2].name')
GlobalVariable.thirdTestCaseDescription = APIHelper.getValueByJsonPath(getTCsList, 'testCases[2].description')
GlobalVariable.thirdTestCasePreCondition = APIHelper.getValueByJsonPath(getTCsList, 'testCases[2].preCondition')

'Accept AI Test Case'
acceptAITestCase = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Accept AI Test Case'))
APIHelper.verifyStatusCode(acceptAITestCase, 200)
APIHelper.verifyResponseContainsValueByJsonPath(acceptAITestCase, 'testEntities[0].data.status', 'DRAFT')

'Reject AI Test Case'
rejectAITestCase = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Reject AI Test Case',
									[('sessionId') : extractedSessionId,
									('secondTestCaseId'): secondTestCaseId]))
APIHelper.verifyStatusCode(rejectAITestCase, 201)

'Regenerate AI test steps'
regenerateAITestSteps = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Regenerate test steps',
												[('sessionId') : extractedSessionId,
												('thirdTestCaseId'): thirdTestCaseId]))
APIHelper.verifyStatusCode(regenerateAITestSteps, 201)
APIHelper.verifyResponseContainsValue(regenerateAITestSteps, 'type', 'REGENERATE_TEST_STEP')

'Accept AI Test Case is regenerated test steps'
acceptAITestCaseIsGeneratedTestSteps = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Accept AI Test Case is regenerated test steps'))
APIHelper.verifyStatusCode(acceptAITestCaseIsGeneratedTestSteps, 200)
APIHelper.verifyResponseContainsValueByJsonPath(acceptAITestCaseIsGeneratedTestSteps, 'testEntities[0].data.status', 'DRAFT')
