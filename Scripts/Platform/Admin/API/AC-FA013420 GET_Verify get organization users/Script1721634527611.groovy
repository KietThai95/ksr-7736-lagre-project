import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.admin.UserManagementService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.withRole("Owner")
					.getFirst()
	
'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

def body = [
	"filters":[
		["field": "accountId","operator": "EQ", "value": user.accountId  ]],
	"sort": [ "field": "id", "desc": false],
	"fetches": [],
	"offset": 0,
	"limit": 50 ]

'Verify get all users of all main organizations in account'
Page.nav(UserManagementService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/organization-users")
					.setBearerAuthorizationHeader()
					.setParamQuery(body)
					.setHeader("x-account-id", user.accountId)
					.setJsonContentTypeHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["total", "accountId", "organizationId", "userId"])