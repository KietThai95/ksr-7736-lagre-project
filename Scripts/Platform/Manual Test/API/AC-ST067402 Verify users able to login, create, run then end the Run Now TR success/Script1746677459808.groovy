import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import internal.GlobalVariable
import katalon.api.APIHelper
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginManualTestService

'Create format date'
def date = new Date()
def formattedDate = date.format("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")

'Create format test run name'
def randomeTestRunName = "Run Now TR" + formattedDate
GlobalVariable.testRunName = randomeTestRunName

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
						.getCredentials()
						.withRole("Owner")
						.inProject("Quality Engineers")
						.getFirst()

'Login'
Page.nav(LoginManualTestService).loginWithOpenId(user.grantType, user.email, user.clientId, user.scope, user.pwd).getToken()		

'Create Run Now TR'
createRunNowTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Create Run Now TR'))
APIHelper.verifyStatusCode(createRunNowTR, 200)
APIHelper.verifyResponseContainsKeyword(createRunNowTR, 'order')
APIHelper.verifyResponseContainsValue(createRunNowTR, 'stage', 'RUNNING')
def extractedOrderId = APIHelper.getValueFromResponseByKey(createRunNowTR, 'order')

'Open TestPak (to get execution Id and environment Id)'
openTestPak = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Get Detail of Run Now, Scheduled TR', 
													[('orderId') : extractedOrderId]))
APIHelper.verifyStatusCode(openTestPak, 200)
APIHelper.verifyResponseContainsKeywordByJsonPath(openTestPak, 'items[0]', 'executionId')
APIHelper.verifyResponseContainsKeywordByJsonPath(openTestPak, 'items[0].environments[0]', 'id')
APIHelper.verifyResponseContainsValueByJsonPath(openTestPak, 'items[0].stage', 'READY')
def extractedExecutionId = APIHelper.getValueByJsonPath(openTestPak, 'items[0].executionId')
def extractedEnvironmentId = APIHelper.getValueByJsonPath(openTestPak, 'items[0].environments[0].id')

'Start the Run Now TR'
startTheRunNowTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Start the Run Now, Scheduled TR', 
													[('executionId') : extractedExecutionId, 
													('environmentId') : extractedEnvironmentId]))
APIHelper.verifyStatusCode(startTheRunNowTR, 201)
APIHelper.verifyResponseContainsKeyword(startTheRunNowTR, 'mtResultId')
APIHelper.verifyResponseContainsValue(startTheRunNowTR, 'timerStatus', 'RUNNING')
def extractedResourceId = APIHelper.getValueFromResponseByKey(startTheRunNowTR, 'mtResultId')

'Add comment to TC'
addCommentToTC = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Add Comment to Run Now, Scheduled TR', 
												[('sourceId') : extractedResourceId]))
APIHelper.verifyStatusCode(addCommentToTC, 201)
APIHelper.verifyResponseContainsKeyword(addCommentToTC, 'id')
APIHelper.verifyResponseContainsValue(addCommentToTC, 'activityType', 'COMMENT')
def extractedActivityId = APIHelper.getValueFromResponseByKey(addCommentToTC, 'id')

'Create an attachment'
createAnAttachment = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Create attachments', 
												[('activityId') : extractedActivityId]))
APIHelper.verifyStatusCode(createAnAttachment, 201)
APIHelper.verifyResponseContainsKeyword(createAnAttachment, 'uploadSignedUrl')
def extractedUploadUrl = APIHelper.getValueFromResponseByKey(createAnAttachment, 'uploadSignedUrl')

'Upload Attachment'
uploadAttachment = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Upload Attachment', 
										[('UploadUrl') : extractedUploadUrl]))
APIHelper.verifyStatusCode(uploadAttachment, 200)

'Submit comment and attachment'
submitCommentAndAttachment = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Submit comment and attachment', 
															[('activityId') : extractedActivityId]))
APIHelper.verifyStatusCode(submitCommentAndAttachment, 200)
APIHelper.verifyResponseContainsKeywordByJsonPath(submitCommentAndAttachment, 'data.comment', 'id')
APIHelper.verifyResponseContainsKeywordByJsonPath(submitCommentAndAttachment, 'data.attachments[0]', 'id')

'Update TC Result of Run Now TR'
updateTCResultOfRunNowTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/Update Test Case Result of Run Now, Scheduled TR',
															[('executionId') : extractedExecutionId, 
															('environmentId') : extractedEnvironmentId]))
APIHelper.verifyStatusCode(updateTCResultOfRunNowTR, 201)
APIHelper.verifyResponseContainsValue(updateTCResultOfRunNowTR, 'testCaseResult', 'PASSED')
APIHelper.verifyResponseContainsValue(updateTCResultOfRunNowTR, 'timerStatus', 'END')

'End Run Now TR'
endRunNowTR = APIHelper.callAPI(findTestObject('Platform/Manual Test/Schedule Test Run/End Run Now, Scheduled TR', 
												[('executionId') : extractedExecutionId]))
APIHelper.verifyStatusCode(endRunNowTR, 200)
APIHelper.verifyResponseContainsKeyword(endRunNowTR, 'endTime')
