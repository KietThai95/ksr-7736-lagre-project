import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.admin.RoleService

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.withRole("Owner")
					.getFirst()
	
'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

def body = [
	"filters":[
		[ "operator": "OR", 
			"value": [
				["field": "accountId","operator": "EQ", "value": 1  ], 
				["field": "accountId","operator": "EQ", "value": null ]
				]
		]],
	"sort": [ "field": "id", "desc": false],
	"fetches": [],
	"offset": 0,
	"limit": 50 ]

Page.nav(RoleService).initRequestObject()
					.setUrl("$GlobalVariable.apiUrl/v1/roles")
					.setBearerAuthorizationHeader()
					.setParamQuery(body)
					.setJsonContentTypeHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyBuiltInRole()
					
					