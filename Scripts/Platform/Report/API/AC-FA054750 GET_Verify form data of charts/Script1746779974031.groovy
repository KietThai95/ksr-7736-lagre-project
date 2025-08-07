import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.SetUp

import groovy.json.JsonOutput
import internal.GlobalVariable
import katalon.api.APIHelper
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.UserService
import katalon.utilities.SqlUtility

'These chart causes form data false due to difference in SQL and PostgreSQL'
ignoredChart = ['requirement-coverage-by-status-statistics', 'requirement-coverage-table', 'traceability-table']
if(ignoredChart.contains(chartSlug))
	return
	
'Get guest token'
if(((String)GlobalVariable.reportSlug).compareTo(reportSlug) != 0) {
	'Metric list'
	getChartMetric = APIHelper.callAPI(findTestObject('Platform/Report/Get Metric list'))
	
	def report = APIHelper.getValueByJsonPath(getChartMetric, 'content').find { it -> ((String)it.slug).contains(reportSlug) }
	String resourceId = report.embeddedDashboardId
	
	getGuestToken = APIHelper.callAPI(findTestObject('Object Repository/Platform/Report/Get Guest token', [('resourceId'): resourceId]))
	String guestToken = APIHelper.getValueFromResponseByKey(getGuestToken, "guestToken")
	GlobalVariable.guestToken = guestToken
}

GlobalVariable.reportSlug = reportSlug

'Get list of chart'
getReportChart = APIHelper.callAPI(findTestObject('Object Repository/Platform/Report/Get Report chart', [('reportName'): reportSlug]))
chartResult = APIHelper.getValueByJsonPath(getReportChart, "result").find{ it -> it.slice_name.compareTo(chartSlug) == 0 }

''
String allColumns = JsonOutput.toJson(chartResult.form_data.all_columns ?: chartResult.form_data.groupby)
if(allColumns.compareTo("[]") == 0) {
	def json = [
		[
		  "timeGrain": timeGrain,
		  "columnType": columnType,
		  "sqlExpression": sqlExpression,
		  "label": label,
		  "expressionType": expressionType
		]
	]
	if(chartSlug.compareTo("failure-rate") == 0) {
		json[0].remove("timeGrain")
	}
	allColumns = JsonOutput.toJson(json)
}

'Get form data of chart'
getFormData = APIHelper.callAPI(findTestObject('Object Repository/Platform/Report/Get Form data', [('sliceId'): sliceId, ('reportDashboardId'): reportDashboardId, ('chartDashboardId'): chartDashboardId, ('allColumns'): allColumns]))
sqlQuery = APIHelper.getValueByJsonPath(getFormData, "result[0].query")

SqlUtility.compareSchemas(sqlQuery, query)

@SetUp
def setUp() {
	List<String> consData
	switch(GlobalVariable.environment) {
		case "qa":
			consData = ((String)qa).split(";")
			break
		case "staging":
			consData = ((String)staging).split(";")
			break
		case "prod":
			consData = ((String)prod).split(";")
			break
		default:
			break
	}
	
	reportDashboardId = consData[0]
	sliceId = consData[1]
	chartDashboardId = consData[2]
	
	if(!((String)GlobalVariable.encodedToken).isBlank())
		return
    'Find a user to login'
    Credential user = Page.nav(Credential).getCredentials().withRole(role).inProject(project).getFirst()

    'Login to get the token and headers for api'
    Page.nav(LoginService).loginWithEncryptedPwd(user.email, user.pwd).getToken()

    Page.nav(UserService).getRequestHeader(user.projectId)    
}