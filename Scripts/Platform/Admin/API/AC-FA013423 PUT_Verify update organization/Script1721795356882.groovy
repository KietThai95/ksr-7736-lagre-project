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
					
String newOrgName = "Auto org "+ CommonUtility.generateFormattedString().substring(0, 3)

'User login to Platform'
Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

'Verify api update org name'
Page.nav(OrganizationManagementService).initRequestObject()
										.setUrl("${GlobalVariable.apiUrl}/v2/organizations/${user.orgId}")
										.setBearerAuthorizationHeader()
										.setHeader("x-account-id", user.accountId)
										.setJsonContentTypeHeader()
										.setPayLoad("""{
															"name": "${newOrgName}",
															"logo": "new logo path"
															}
											""")
										.sendPutRequest()
										.verifyStatusCode(200)
										.verifyPropertyValue("data.id", user.orgId)
										.verifyPropertyValue("data.name", newOrgName)
										.verifyPropertyValue("data.accountId", user.accountId)
										.verifyPropertyValue("data.logo", "new logo path")

'Reset to old name'																					
Page.nav(OrganizationManagementService).initRequestObject()
										.setUrl("${GlobalVariable.apiUrl}/v2/organizations/${user.orgId}")
										.setBearerAuthorizationHeader()
										.setHeader("x-account-id", user.accountId)
										.setJsonContentTypeHeader()
										.setPayLoad("""{
														"name": "${user.orgName}",
														"logo": ""
														}
										""")
										.sendPutRequest()
										.verifyStatusCode(200)
										.verifyPropertyValue("data.id", user.orgId)
										.verifyPropertyValue("data.name", user.orgName)
										.verifyPropertyValue("data.accountId", user.accountId)
										.verifyPropertyValue("data.logo", "")