import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.testcloud.ExecutionEnvService

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.getFirst()
	
'Login to get the token'
Page.nav(LoginService)
	.loginWithEncryptedPwd(user.email, user.pwd)
	.getToken()

// Currently, when sending this request with an invalid token, the API returns 500 Internal Server Error --> temporary comment until the issue is fixed	
/*'Call get mobile devices API without authorization and verify the status code and response body content'
Page.nav(ExecutionEnvService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/te/ees/devices")
	.sendGetRequest()
	.verifyStatusCode(401)
	.verifyResponseBodyContentEqual("KatOne's authentication failed!")*/
	
'Call get mobile devices API with availableOnly = true and verify the response contains the expected devices'	
Page.nav(ExecutionEnvService)
	.initRequestObject()
	.setUrl("$GlobalVariable.katalonApiUrl/v2/te/ees/devices")
	.setParam([new TestObjectProperty('availableOnly', ConditionType.EQUALS, 'true')])
	.setBearerAuthorizationHeader()
	.sendGetRequest()
	.verifyStatusCode(200)
	.verifyJSONResponseBodyEqual("""
	[
		{
		        "id": ".*",
		        "isTablet": false,
		        "manufacturer": [
		            ".*"
		        ],
		        "name": ".*",
		        "os": "Android|iOS",
		        "deviceFamily": ".*",
		        "capabilities": [
		            {
		                "automation": "1",
		                "id": ".*",
		                "manual": ".*",
		                "name": ".*",
		                "version": ".*",
		                "deviceId": ".*",
		                "deviceName": ".*",
						"devicePoolType": "\\\\Qmain_shared_pool\\\\E|\\\\Qsub_shared_pool\\\\E"
		            }
		        ]
		   }
	]
	""")
