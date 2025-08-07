import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.admin.OrganizationManagementService
import katalon.utilities.CommonUtility

'Pre-condition: Find a user to log in'
Credential user = Page.nav(Credential)
					.getCredentials()
					.inAccount("G3 Admin")
					.inOrg("Update Organization")
					.withRole("Owner")
					.getFirst()
					
String newProjectName = "Auto project "+ CommonUtility.generateFormattedString().substring(0, 3)

'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

'Verify update project name'
Page.nav(OrganizationManagementService).initRequestObject()
										.setUrl("${GlobalVariable.apiUrl}/v2/projects/${user.projectId}")
										.setBearerAuthorizationHeader()
										.setHeader("x-account-id", user.accountId)
										.setJsonContentTypeHeader()
										.setPayLoad("""{
															"name": "${newProjectName}",
															"description": "new auto description"
															}
											""")
										.sendPutRequest()
										.verifyStatusCode(200)
										.verifyPropertyValue("data.id", user.projectId)
										.verifyPropertyValue("data.name", newProjectName)
										.verifyPropertyValue("data.archived", false)
										.verifyPropertyValue("data.status", "ACTIVE")
										.verifyPropertyValue("data.description", "new auto description")
										
'Reset to old name'										
Page.nav(OrganizationManagementService).initRequestObject()
										.setUrl("${GlobalVariable.apiUrl}/v2/projects/${user.projectId}")
										.setBearerAuthorizationHeader()
										.setHeader("x-account-id", user.accountId)
										.setJsonContentTypeHeader()
										.setPayLoad("""{
															"name": "${user.projectName}",
															"description": ""
															}
											""")
										.sendPutRequest()
										.verifyStatusCode(200)
										.verifyPropertyValue("data.id", user.projectId)
										.verifyPropertyValue("data.name", user.projectName)
										.verifyPropertyValue("data.description", "")