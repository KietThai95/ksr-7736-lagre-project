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
		["field": "accountId","operator": "EQ", "value": user.accountId ]],
	"sort": [ "field": "id", "desc": false],
	"fetches": [],
	"offset": 0,
	"limit": 50 ]

'Verify get organizations in account'
Page.nav(UserManagementService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/organizations")
					.setBearerAuthorizationHeader()
					.setParamQuery(body)
					.setHeader("x-account-id", user.accountId)
					.setJsonContentTypeHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["total", "name", "id", "ownerId", "parentId", "accountId", "accountUUID"])
					
body = [
	"filters":[
		[ "operator": "AND", 
			"value": [
				["field": "team.organization.accountId","operator": "EQ", "value": user.accountId  ], 
				["field": "team.organizationId","operator": "EQ", "value": user.orgId ]
				]]],
	"sort": [ "field": "id", "desc": false],
	"fetches": [],
	"offset": 0,
	"limit": 50 ]
					
'Verify get projects in account'
Page.nav(UserManagementService).initRequestObject()
					.setUrl("${GlobalVariable.apiUrl}/v2/projects")
					.setBearerAuthorizationHeader()
					.setParamQuery(body)
					.setHeader("x-account-id", user.accountId)
					.setJsonContentTypeHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["total", "name", "status", "team", "organizationId", "accountId", "accountUUID", "archived"])
					
