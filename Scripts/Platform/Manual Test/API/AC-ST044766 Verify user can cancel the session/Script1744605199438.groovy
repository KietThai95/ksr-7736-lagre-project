import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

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

'Cancel the session'
cancelSession = APIHelper.callAPI(findTestObject('Object Repository/Platform/Manual Test/AI Generation/Cancel', 
													[('sessionId') : extractedSessionId]))

APIHelper.verifyStatusCode(cancelSession, 200)
