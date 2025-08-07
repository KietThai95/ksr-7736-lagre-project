import com.kms.katalon.util.CryptoUtil

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.getFirst()

'Verify the API response with status code 200 and contains enough param'
Page.nav(LoginService)
	.initRequestObject()
	.setUrl("${GlobalVariable.apiUrl}/v1/auth/login")
	.setBearerAuthorizationHeader()
	.setJsonContentTypeHeader()
	.setPayLoad("""
			{
		    	"email": "${user.email}",
				"password": "${CryptoUtil.decode(CryptoUtil.getDefault(user.pwd))}"
			}
		""")
	.sendPostRequest()
	.verifyStatusCode(200)
	.verifyResponseBodyContentContainsProperties(["id", "createdAt", "updatedAt", "archived", "email", "roles", "firstName", "lastName", "jobTitle", "avatar", "lastLogin", "uuid", "defaultAccountId", "defaultOrgId", "emailVerified", "status", "allowSetPassword"])
