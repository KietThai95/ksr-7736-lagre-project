import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.UserService
import katalon.services.platform.reports.DashboardService

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Report Analytics")
	.getFirst()
	
'User login to Platform'
Page.nav(LoginService)
	.loginWithEncryptedPwd(user.email, user.pwd)
	.getToken()

if(!projectID) {
	projectID = user.projectId
}
	
if(!accountUUID) {
	def projects = Page.nav(UserService).getMe().parseResponseBodyToJsonObject().projects;
	accountUUID = projects.find { it.id == user.projectId.toInteger() }.team.organization.accountUUID
}

if(!token) {
	token = GlobalVariable.encodedToken
}

Page.nav(DashboardService).initRequestObject()
				.setUrl("$GlobalVariable.katalonApiUrl/v2/ra/web/chart/project-dashboard")
				.setBearerAuthorizationHeader(token)
				.setAcceptHeader("application/json, text/plain, */*")
				.setJsonContentTypeHeader()
				.setHeader("x-account-id", accountUUID)
				.setHeader("x-project-id", projectID)
				.sendGetRequest()
				.verifyStatusCode(status.toInteger())


if(status.toInteger() == 200) {
	Page.nav(DashboardService).verifyPropertyValue("name", "Project Dashboard")
							  .verifyPropertyValue("slug", "project-dashboard")
							  .verifyResponseBodyContentContainsProperties(["id","biDomain","detailViewEmbeddedId"])
} else {
	//Temp block as not yet handle error case
//	Page.nav(DashboardService).verifyPropertyValue("message", errorMessage)
}