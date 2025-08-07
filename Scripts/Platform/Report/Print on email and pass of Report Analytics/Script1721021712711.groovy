import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.Filter
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.Pagination
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.FailureRatePage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.TestRunDurationPage
import katalon.pages.platform.reports.TestRunReportPage
import katalon.pages.platform.reports.TestRunTrendPage
import katalon.pages.platform.reports.TestRunsListPage
import internal.GlobalVariable
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Report Analytics")
	.getFirst()

'Email - pass - role'
System.out.println(user.email)
System.out.println(user.pwd)
System.out.println(user.projectRole)
System.out.println(user.projectId)