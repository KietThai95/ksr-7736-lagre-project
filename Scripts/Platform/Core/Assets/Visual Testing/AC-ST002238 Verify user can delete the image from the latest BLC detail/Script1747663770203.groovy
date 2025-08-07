import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.configuration.RunConfiguration
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.assests.BaselineCollectionDetailPage
import katalon.pages.platform.assests.BaselineCollectionListPage
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.common.ToastMessage
import katalon.services.common.LoginService
import katalon.services.common.UserService
import katalon.services.platform.assets.BaseLineCollectionService
import katalon.services.platform.assets.FileService
import katalon.utilities.DateTimeUtility

'Find a user to login'
Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject(project)
	.getFirst()
	
'User navigate to TO G3'
Page.nav(SignInPage).signIn(user.email, user.pwd, user.customDomain, user.accountId)
Page.nav(HomePage).navigateTo(user.projectId)
	
'Hover Assests and select Visual Baseline Collection'
Page.nav(NavBar).hoverNavItemTab('Assets')
	.clickNavItemTab("Visual Baseline Collections")
	
'Click on BLC name'
Page.nav(BaselineCollectionListPage).clickBLCName(BLCName)

'Click on Delete icon'
Page.nav(BaselineCollectionDetailPage).clickDeleteIcon().clickDeleteBtn()

'Verify success message and image is deleted'
Page.nav(ToastMessage).verifyMessage("Image is successfully deleted.")
Page.nav(BaselineCollectionDetailPage).verifyImageIsNotPresent("elementCheckpoint")


@SetUp
def setUp() {
	'Find a user to login'
	Credential user = Page.nav(Credential)
		.getCredentials()
		.withRole(role)
		.inProject(project)
		.getFirst()
		
	'Login to get the token'
	Page.nav(LoginService)
		.loginWithEncryptedPwd(user.email, user.pwd, user.accountId)
		.getAccessToken()
	
	Page.nav(UserService).getRequestHeader(user.projectId)
	BLCName = 'Baseline Collection ' + new DateTimeUtility().getCurrentDateTime()
	
	def uploadBtach = UUID.randomUUID().toString()
						
	def fileServiceResponseObject = Page.nav(FileService)
		.getFilePath(user.projectId)
		.parseResponseBodyToJsonObject()
	
	uploadedPath = fileServiceResponseObject.path
	
	def filePath = RunConfiguration.getProjectDir() + '/Data Files/Platform/Assests/Visual Baseline Collection/elementCheckpoint.png'
	Page.nav(FileService).uploadFileFromUrl(fileServiceResponseObject.uploadUrl, filePath)
	
	def body = [
		baselineCollectionName: BLCName,
		projectId: user.projectId,
		uploadBatch: uploadBtach,
		baselineFiles: [
			[
				fileName: "elementCheckpoint.png",
				uploadedPath: uploadedPath
			]
		]
	]
	Page.nav(BaseLineCollectionService).create(body)
}