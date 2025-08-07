import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.fw.lib.TestRun
import katalon.services.common.LoginService
import katalon.services.common.UserService
import katalon.services.platform.reports.DashboardService

@SetUp
def setUp() {
	TestRun testRun = Page.nav(TestRun)
		.getTestRuns()
		.withName("API Daily Run")
		.getFirst()
	
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inOrg("Katalon on Katalon")
		.inProject(testRun.projectName)
		.getFirst()
		
	'User login to Platform'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd)
		.getToken()
	
	def projects = Page.nav(UserService).getMe().parseResponseBodyToJsonObject().projects;
	accountUUID = projects.find { it.id == user.projectId.toInteger() }.team.organization.accountUUID
	
	def dashboards =  Page.nav(DashboardService).initRequestObject()
												.setUrl("${GlobalVariable.apiUrl}v2/ra/web/dashboards")
												.setBearerAuthorizationHeader(GlobalVariable.encodedToken)
												.setAcceptHeader("application/json, text/plain, */*")
												.setJsonContentTypeHeader()
												.setHeader("x-account-id", accountUUID)
												.setHeader("x-project-id", user.projectId)
												.sendGetRequest()
												.parseResponseBodyToJsonObject()[0]

	if(!embeddedDashboardId) {
		embeddedDashboardId = dashboards.embeddedDashboardId
	}
}

TestRun testRun = Page.nav(TestRun)
		.getTestRuns()
		.withName("API Daily Run")
		.getFirst()
	
Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inOrg("Katalon on Katalon")
		.inProject(testRun.projectName)
		.getFirst()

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
				.setUrl("${GlobalVariable.apiUrl}v2/ra/web/guest-token")
				.setBearerAuthorizationHeader(token)
				.setAcceptHeader("application/json, text/plain, */*")
				.setJsonContentTypeHeader()
				.setHeader("x-account-id", accountUUID)
				.setHeader("x-project-id", projectID)
				.setParam([new TestObjectProperty('resourceType', ConditionType.EQUALS, "dashboard")])
				.setParam([new TestObjectProperty('resourceId', ConditionType.EQUALS, embeddedDashboardId)])
				.sendGetRequest()
				.verifyStatusCode(status.toInteger())
				

if(status.toInteger() == 200) {
	Page.nav(DashboardService).verifyResponseBodyContentContainsProperties(["guestToken"])
} else {
	Page.nav(DashboardService).verifyPropertyValue("message", errorMessage)
}