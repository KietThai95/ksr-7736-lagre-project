import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.platform.admin.OrganizationManagementService
import katalon.utilities.CommonUtility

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
String projectId = Page.nav(OrganizationManagementService).initRequestObject()
										.setUrl("${GlobalVariable.apiUrl}/v2/projects")
										.setBearerAuthorizationHeader()
										.setJsonContentTypeHeader()
										.setHeader("x-account-id", user.accountId)
										.setPayLoad("""{
													"name": "$newProjectName",
													"description": "new auto description",
													"organizationId": "${user.orgId}",
													"defaultAdminEmail": "${user.email}"
															}
											""")
										.sendPostRequest()
										.verifyStatusCode(200)
										.getProjectId()
								
Page.nav(OrganizationManagementService).deleteProject(projectId)