import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.constants.platform.core.Message
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.pages.platform.assests.BaselineCollectionDetailPage
import katalon.pages.platform.assests.BaselineCollectionListPage
import katalon.pages.platform.assests.CreateBaselineCollectionDialog
import katalon.pages.platform.common.HomePage
import katalon.pages.platform.common.NavBar
import katalon.pages.platform.common.SignInPage
import katalon.pages.platform.executions.AdvancedSettingsDialog
import katalon.pages.platform.executions.CreateTestRunPage
import katalon.pages.platform.executions.ExecutionsPage
import katalon.pages.platform.executions.ScheduleDetail
import katalon.pages.platform.executions.ScheduleDialog
import katalon.pages.platform.executions.SelectConfigurationsDialog
import katalon.pages.platform.executions.SelectTestSuitesDialog
import katalon.utilities.DateTimeUtility
import katalon.utilities.FileUtility
import org.openqa.selenium.WebElement


'Pre-condition: Find a user to log in'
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
	
'Click Create BLC'
Page.nav(BaselineCollectionListPage).clickCreateBtn()

List<String> allImages = [
	FileUtility.getAbsolutePath('Data Files/Platform/Assests/Visual Baseline Collection/16mb_image.png'),
	FileUtility.getAbsolutePath('Data Files/Platform/Assests/Visual Baseline Collection/elementCheckpoint.png'),
	FileUtility.getAbsolutePath('Data Files/Platform/Assests/Visual Baseline Collection/areaCheckpoint.png')	
	]
	
List<String> fileNames = allImages.collect {
	fullPath -> new File(fullPath).getName()
}

'Upload image and validation'
Page.nav(CreateBaselineCollectionDialog).uploadMultipleImages(allImages)
	.verifyBLCNameRequire()
	.verifyImageList(fileNames)
	.verifyUnquatifiedImages()
	.verifyNumberOfImage(fileNames.size())
	.verifyNumberOfUnquatifiedImage()
	.removeUnquatifiedImage()
	
'Input BLC Name'
String BLCName = 'Baseline Collection ' + unique

Page.nav(CreateBaselineCollectionDialog).inputBLCName(BLCName)
	.clickCreateBtn()

List<String> fileQuatified = allImages
    .findAll { !it.contains("16mb") }
    .collect { fullPath ->       
        def name = new File(fullPath).getName()
        name.replace(".png", "") }
	
'Verify BLC is displayed'
Page.nav(BaselineCollectionDetailPage).verifyNewBLC(BLCName)
	.verifyImageList(fileQuatified)

@com.kms.katalon.core.annotation.SetUp
def setUp() {
	unique = new DateTimeUtility().getCurrentDateTime()
}

