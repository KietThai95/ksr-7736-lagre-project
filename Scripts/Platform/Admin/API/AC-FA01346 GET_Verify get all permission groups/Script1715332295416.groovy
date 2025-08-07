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

'Verify get all permission group'
Page.nav(RoleService).initRequestObject()
					.setUrl("$GlobalVariable.apiUrl/v1/permission-groups")
					.setBearerAuthorizationHeader()
					.sendGetRequest()
					.verifyStatusCode(200)
					.verifyResponseBodyContentContainsProperties(["name","resource","action","archived","createdAt","updatedAt"])
					