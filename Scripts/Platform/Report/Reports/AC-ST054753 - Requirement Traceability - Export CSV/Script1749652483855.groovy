import com.kms.katalon.core.annotation.SetUp

import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.reports.ReportLibraryPage
import katalon.pages.platform.reports.ReportPage
import katalon.utilities.FileUtility
import katalon.utilities.ZipUtility as ZipUtility

'Get user credential'
Credential user = Page.nav(Credential).getCredentials().inProject('RA Sample ADO Project').getFirst()

'User login to Platform'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId).verifySignInSuccessfully()

Page.nav(HomePage).navigateTo(user.projectId)

'Go to All Reports page > Requirement Traceability'
Page.nav(NavBar).hoverNavItemTab('Reports').clickNavItemTab('All Reports')

Page.nav(ReportLibraryPage).clickMetric(reportName).waitUntilPageIsDisplayed().switchEmbeddedSupersetIFrame()

'Verify export button'
Page.nav(ReportPage).clickExportButton().waitForProgressBarLoadingCompletely()
String downloadDir = FileUtility.getDownloadLocationPath()
File[] files = new File(downloadDir).listFiles()

'- Get latest file and compare'
File latestFile = Arrays.stream(files).max({ def f1, def f2 ->
        Long.compare(f1.lastModified(), f2.lastModified())
    }).orElse(null)

assert latestFile.getName().matches(fileNameRegex.zip)

'Unzip file zip'
ZipUtility.unzip(latestFile)
files = new File(downloadDir).listFiles()

dataFile = files.findAll({ 
    it.getName().matches(fileNameRegex.dataCsv)
})

summaryFile = files.findAll({ 
    it.getName().matches(fileNameRegex.summaryCsv)
})

'Verify files in zip have correct format'
'Verify column headers of each file have correct name'
assert dataFile.size() == 1 : 'Data File csv name is incorrect'
assert summaryFile.size() == 1 : 'Summary File csv name is incorrect'
assert FileUtility.readCSVFile(downloadDir + File.separator + dataFile[0].getName(), ",").keySet() == dataColumnHeader.toSet()
assert FileUtility.readCSVFile(downloadDir + File.separator + summaryFile[0].getName(), ",").keySet() == summaryColumnHeader.toSet()

@SetUp
def setUp() {
    reportName = 'Requirement Traceability'
	
	fileNameRegex = [
		"zip": "Requirement_Traceability_Report_(\\d+)_\\.zip",
		"dataCsv": "Requirement_Traceability_Report_(\\d+)_\\_Data.csv",
		"summaryCsv": "Requirement_Traceability_Report_(\\d+)_\\_Summary.csv"
	]
	
	'Currently when running in linux, there is no timezone'
	'This line will be removed after the bug is fixed'
//	fileNameRegex = [
//		"zip": "Requirement_Traceability_Report_(\\d+)_UTC(\\+\\d|)\\.zip",
//		"dataCsv": "Requirement_Traceability_Report_(\\d+)_UTC(\\+\\d|)\\_Data.csv",
//		"summaryCsv": "Requirement_Traceability_Report_(\\d+)_UTC(\\+\\d|)\\_Summary.csv"
//	]

    dataColumnHeader = ['Requirement ID', 'Requirement Name', 'Requirement Coverage Status', 'Test Case ID', 'Test Case Name'
        , 'Test Case Publishing Status', 'Test Case Latest Status', 'Test Execution Result ID', 'Test Execution Result Status'
        , 'Test Execution Result Date', 'Test Executor', 'Test Execution Configuration', 'Defect ID', 'Defect Summary', 'Defect Status']

    summaryColumnHeader = ['Total Requirements Exported', 'Report Name', 'Project Name', 'Export Timestamp (Project Timezone)'
        , 'Exported By User', 'Filters Applied']
}