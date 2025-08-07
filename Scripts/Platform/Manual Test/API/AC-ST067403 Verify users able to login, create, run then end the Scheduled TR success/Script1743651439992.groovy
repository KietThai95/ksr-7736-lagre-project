import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginManualTestService

'Create format date'
def date = new Date()
date += 1
def formattedDate = date.format('yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'')

'Create format test run name and set global variable'
def randomTestRunName = 'Scheduled TR ' + formattedDate
GlobalVariable.testRunName = randomTestRunName

'Create a variable for Start Date of Recurring'
GlobalVariable.nextDayTimestamp = formattedDate

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.withRole('Owner')
					.inProject('Quality Engineers')
					.getFirst()

'Login'
Page.nav(LoginManualTestService).loginWithOpenId(user.grantType, user.email, user.clientId, user.scope, user.pwd).getToken()

'Create Scheduled TR'
createScheduledTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Create Scheduled TR'))
APIHelper.verifyStatusCode(createScheduledTR, 200)
APIHelper.verifyResponseContainsKeyword(createScheduledTR, 'id')
APIHelper.verifyResponseContainsKeyword(createScheduledTR, 'startTime')
APIHelper.verifyResponseContainsValue(createScheduledTR, 'status', 'NOT_RUN')
def extractedTestRunId = APIHelper.getValueFromResponseByKey(createScheduledTR, 'id')
def extractedStartTime = APIHelper.getValueFromResponseByKey(createScheduledTR, 'startTime')

'Run Scheduled TR with TestPak'
runScheduledTRWithTestPak = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Run Scheduled TR', 
															[('testRunId') : extractedTestRunId,
															('startTime') :	extractedStartTime]))
APIHelper.verifyStatusCode(runScheduledTRWithTestPak, 200)
APIHelper.verifyResponseContainsKeyword(runScheduledTRWithTestPak, 'order')
APIHelper.verifyResponseContainsValue(runScheduledTRWithTestPak, 'stage', 'RUNNING')
def extractedOrderId = APIHelper.getValueFromResponseByKey(runScheduledTRWithTestPak, 'order')

'Open TestPak then get Scheduled TR (to get execution Id and environment Id)'
openTestPakThenGetScheduledTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Get Detail of Run Now, Scheduled TR', 
																[('orderId') : extractedOrderId]))
APIHelper.verifyStatusCode(openTestPakThenGetScheduledTR, 200)
APIHelper.verifyResponseContainsKeywordByJsonPath(openTestPakThenGetScheduledTR, 'items[0]', 'executionId')
APIHelper.verifyResponseContainsKeywordByJsonPath(openTestPakThenGetScheduledTR, 'items[0].environments[0]', 'id')
APIHelper.verifyResponseContainsValueByJsonPath(openTestPakThenGetScheduledTR, 'items[0].status', 'INCOMPLETE')
def extractedExecutionId = APIHelper.getValueByJsonPath(openTestPakThenGetScheduledTR, 'items[0].executionId')
def extractedEnvironmentId = APIHelper.getValueByJsonPath(openTestPakThenGetScheduledTR, 'items[0].environments[0].id')
//
'Start the Scheduled TR'
startTheScheduledTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Start the Run Now, Scheduled TR', 
													[('executionId') : extractedExecutionId, 
													('environmentId') : extractedEnvironmentId]))
APIHelper.verifyStatusCode(startTheScheduledTR, 201)
APIHelper.verifyResponseContainsKeyword(startTheScheduledTR, 'mtResultId')
APIHelper.verifyResponseContainsValue(startTheScheduledTR, 'timerStatus', 'RUNNING')
def extractedResourceId = APIHelper.getValueFromResponseByKey(startTheScheduledTR, 'mtResultId')

'Update Test Case Result of Scheduled TR'
updateTestCaseResultOfScheduledTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Update Test Case Result of Run Now, Scheduled TR',
													[('executionId') : extractedExecutionId, 
													('environmentId') : extractedEnvironmentId]))
APIHelper.verifyStatusCode(updateTestCaseResultOfScheduledTR, 201)
APIHelper.verifyResponseContainsValue(updateTestCaseResultOfScheduledTR, 'testCaseResult', 'PASSED')
APIHelper.verifyResponseContainsValue(updateTestCaseResultOfScheduledTR, 'timerStatus', 'END')

'End Scheduled TR'
endScheduledTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/End Run Now, Scheduled TR', 
												[('executionId') : extractedExecutionId]))
APIHelper.verifyStatusCode(endScheduledTR, 200)
APIHelper.verifyResponseContainsKeyword(endScheduledTR, 'endTime')

