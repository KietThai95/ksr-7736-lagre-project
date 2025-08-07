import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.admin.RoleService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("Admin")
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

'Verify get users role'
Page.nav(RoleService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/user-roles")
					.setBearerAuthorizationHeader()
					.setParamQuery(body)
					.setHeader("x-account-id", user.accountId)
					.setJsonContentTypeHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["total", "accountId", "userId", "roleId", "projectId", "archived"])
