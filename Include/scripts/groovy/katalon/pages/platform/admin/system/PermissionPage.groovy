package katalon.pages.platform.admin.system


import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import java.util.stream.Collectors

import org.openqa.selenium.WebElement

import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.enums.platform.admin.FeatureEnum
import katalon.pages.platform.admin.PermissionTable

public class PermissionPage extends PermissionTable {
	private TestObject addRoleButton = id("admin.system.permission.add_role.button")
	private TestObject viewGuideButton = id("admin.system.permission.view_permission_guide.button")
	private TestObject resetButton = id("admin.system.permission.reset_to_default.button")
	private TestObject saveButton = id("admin.system.permission.editing.save.button")
	private TestObject cancelButton = id("admin.system.permission.editing.cancel.button")

	private def mainColumnHeader = { name -> xpath("//div[@role='columnheader']//div[text()='$name']")}
	private def subColumnHeader = { name -> css("div[role='columnheader'][data-field='$name']")}
	private def permissionCell = { role,subFeature -> xpath("//*[.='$role']/following-sibling::div[@role='gridcell'][@data-field='$subFeature']") }
	private def cellInEditMode = { subFeature -> xpath("//button[@data-testid='clear-input']/ancestor::div[@role='gridcell']/following-sibling::div[@role='gridcell'][@data-field='$subFeature']")}
	private def subRoleLabel = { role -> xpath("//div[@data-field='roleName']//p[text()='$role']")}

	private List<String> subFeatureList = []
	private List<String> mainFeatureList = []
	private String filePath = "Platform/Admin/AC-ST01347"
	private TestData testData

	/* ACTION FUNCTIONS*/

	public PermissionPage clickSave() {
		WebUI.waitForElementClickable(saveButton, 10)
		WebUI.click(saveButton)
		return this
	}

	public PermissionPage clickReset() {
		WebUI.waitForElementClickable(resetButton, 10)
		WebUI.click(resetButton)
		return this
	}

	public PermissionPage clickCancel() {
		WebUI.waitForElementClickable(cancelButton, 10)
		WebUI.click(cancelButton)
		return this
	}

	public PermissionPage clickAddRole() {
		WebUI.waitForElementClickable(addRoleButton, 10)
		WebUI.click(addRoleButton)
		return this
	}

	public PermissionPage hoverAndClickActionRoleButton(String role) {
		WebUI.mouseOver(xpath("//p[.='$role']"))
		click(xpath("//p[.='$role']/following-sibling::div/button"))
		return this
	}

	public PermissionPage clickPermissionCell(String role, String subFeature) {
		TestObject element = permissionCell(role, subFeature)
		scrollToAndVerifyElementVisible(element)
		click(element)
		return this
	}



	public PermissionPage scrollToFeature(String subFeature, boolean isForward = true) {
		String targetMainFeature = getMainFeatureFromSubFeature(subFeature)
		List<FeatureEnum> mainFeatures = FeatureEnum.values()

		if(!isForward) {
			mainFeatures = mainFeatures.reverse()
		}

		for(FeatureEnum item : mainFeatures) {
			String itemFeature = item.toString()
			scrollToAndVerifyElementVisible(css("div[aria-label='$itemFeature']"))
			if(itemFeature.equals(targetMainFeature)) break
		}
		return this
	}


	public String getMainFeatureFromSubFeature(String subFeature) {
		for(FeatureEnum item : FeatureEnum.values()) {
			if(item.getValue().contains(subFeature)) {
				return item.toString()
			}
		}
	}

	public PermissionPage clickCellInEditMode(String subFeature) {
		TestObject element = cellInEditMode(subFeature)
		scrollToAndVerifyElementVisible(element)
		click(element)
		return this
	}

	public PermissionPage selectAction(String action) {
		//get active action
		String activeAction = WebUI.getText(css("li[id*='admin.system.permission.edit'].Mui-selected>div>p"))

		if(!activeAction.equalsIgnoreCase(action)) {
			click(xpath("//li[contains(@id,'admin.system.permission.edit')][.='$action']"))
		}
		pressEsc()
		return this
	}

	public PermissionPage clickEditItem() {
		click(xpath("//li[.='Edit']"))
		return this
	}

	public PermissionPage clickDeleteItem() {
		click(xpath("//li[.='Delete']"))
		return this
	}

	public PermissionPage clickDuplicateItem() {
		click(xpath("//li[.='Duplicate']"))
		return this
	}

	public PermissionPage enterRoleName(String name) {
		clearTextAndSendKeysByActions(css("input[type=text]"), name)
		return this
	}

	public PermissionPage getPermissionData() {
		testData = findTestData(filePath)
		subFeatureList = testData.getColumnNames()

		//Remove first 2 columns in list
		subFeatureList.remove(0)
		subFeatureList.remove(0)
		return this
	}

	public String getRoleId(String roleName) {
		return WebUI.getAttribute(xpath("//p[.='$roleName']/ancestor::div[@data-id]"), "data-id")
	}

	/* VERIFY FUNCTIONS*/

	public PermissionPage verifyPermissionTablePresent() {
		// Role Column
		WebUI.verifyElementVisible(xpath("//div[@data-field='roleName']//span[text()='ACCOUNT ROLE']"))
		WebUI.verifyElementVisible(subRoleLabel("Account Admin"))
		WebUI.verifyElementVisible(subRoleLabel("System Admin"))
		WebUI.verifyElementVisible(subRoleLabel("User"))


		WebUI.verifyElementVisible(xpath("//div[@data-field='roleName']//span[text()='PROJECT ROLE']"))
		WebUI.verifyElementVisible(subRoleLabel("Project Admin"))
		WebUI.verifyElementVisible(subRoleLabel("Test Lead"))
		WebUI.verifyElementVisible(subRoleLabel("Tester"))
		WebUI.verifyElementVisible(subRoleLabel("Member"))

		// Features Column Header
		WebUI.verifyElementVisible(mainColumnHeader('HOME'))
		WebUI.verifyElementText(subColumnHeader('Dashboard'), "DshB")
		WebUI.verifyElementText(subColumnHeader('InformationBoard'), "InfoB")
		WebUI.verifyElementText(subColumnHeader('Messages'), "Msgs")
		WebUI.verifyElementText(subColumnHeader('UserActivities'), "UsrAct")

		scrollToAndVerifyElementVisible(mainColumnHeader('PLANNING'))
		WebUI.verifyElementText(subColumnHeader('Milestone'), "Mstn")
		WebUI.verifyElementText(subColumnHeader('Requirements'), "Reqs")

		scrollToAndVerifyElementVisible(mainColumnHeader('TESTS'))
		WebUI.verifyElementText(subColumnHeader('TestCases'), "TstCs")
		WebUI.verifyElementText(subColumnHeader('TestSuites'), "TstSuits")
		WebUI.verifyElementText(subColumnHeader('JourneyMaps'), "JrnMaps")

		scrollToAndVerifyElementVisible(mainColumnHeader('EXECUTIONS'))
		WebUI.verifyElementText(subColumnHeader('Executions'), "Exe")

		scrollToAndVerifyElementVisible(mainColumnHeader('REPORTS'))
		WebUI.verifyElementText(subColumnHeader('AllReports'), "AllRpts")
		WebUI.verifyElementText(subColumnHeader('TestRun'), "TstRn")
		
		scrollToAndVerifyElementVisible(mainColumnHeader('TESTCLOUD'))
		WebUI.verifyElementText(subColumnHeader('LiveTesting'), "LvTst")
		WebUI.verifyElementText(subColumnHeader('Application'), "App")
		
		scrollToAndVerifyElementVisible(mainColumnHeader('SETTINGS'))
		WebUI.verifyElementText(subColumnHeader('ProjectGeneral'), "Gen")
		WebUI.verifyElementText(subColumnHeader('ProjectMember'), "Mem")
		WebUI.verifyElementText(subColumnHeader('ProjectConfig'), "Cfgs")
		WebUI.verifyElementText(subColumnHeader('ProjectIntegration'), "Ints")

		scrollToAndVerifyElementVisible(mainColumnHeader('ACCOUNT'))
		WebUI.verifyElementText(subColumnHeader('AccountGeneral'), "Gen")
		WebUI.verifyElementText(subColumnHeader('Subscription'), "Subs")
		WebUI.verifyElementText(subColumnHeader('LicenseUtilization'), "LicUtil")

		scrollToAndVerifyElementVisible(mainColumnHeader('ORGANIZATION'))
		WebUI.verifyElementText(subColumnHeader('OrgManagement'), "OrgM")
		WebUI.verifyElementText(subColumnHeader('PortfolioManagement'), "PortM")
		WebUI.verifyElementText(subColumnHeader('UserManagement'), "UserM")

		scrollToAndVerifyElementVisible(mainColumnHeader('SYSTEM'))
		WebUI.verifyElementText(subColumnHeader('SystemGeneral'), "Gen")
		WebUI.verifyElementText(subColumnHeader('Permission'), "Perms")
		WebUI.verifyElementText(subColumnHeader('SystemTags'), "Tgs")
		WebUI.verifyElementText(subColumnHeader('SystemConfig'), "Cfgs")
		WebUI.verifyElementText(subColumnHeader('SystemIntegration'), "Ints")

		return this
	}

	public PermissionPage verifyAddRoleBtnClickable() {
		WebUI.verifyElementClickable(addRoleButton)
		WebUI.verifyElementText(addRoleButton, "Add Role")
		return this
	}

	public PermissionPage verifyViewGuideBtnClickable() {
		WebUI.verifyElementClickable(viewGuideButton)
		WebUI.verifyElementText(viewGuideButton, "View Permission Guide")
		return this
	}

	public PermissionPage verifyRoleNameInputValue(String name) {
		WebUI.verifyElementVisible(xpath("//input[@type='text'][@value='$name']"))
		return this
	}


	public PermissionPage verifyResetBtnClickable() {
		WebUI.verifyElementClickable(resetButton)
		WebUI.verifyElementText(resetButton, "Reset To Default")
		return this
	}

	public PermissionPage verifyRoleNamePresent(String name) {
		WebUI.verifyElementVisible(xpath("//div[@data-field='roleName']//p[text()='$name']"))
		return this
	}

	public PermissionPage verifyCellText(String role, String subFeature, String expectedText) {
		TestObject element = permissionCell(role, subFeature)
		scrollToAndVerifyElementVisible(element)
		WebUI.verifyEqual(expectedText, WebUI.getText(element))
		return this
	}

	public PermissionPage verifyPermsionData(String role, int rowIdx) {
		int columnNumber = subFeatureList.size();
		if(columnNumber == 0) return this

		for( int i = 0; i < columnNumber; i++){
			String subFeature = subFeatureList.get(i)
			String dataText = testData.getValue(subFeatureList.get(i), rowIdx)

			TestObject element = permissionCell(role, subFeature)
			scrollToAndVerifyElementVisible(element)
			String uiText = WebUI.getText(element).replace(' ', '').replace('-', '')

			WebUI.verifyEqual(uiText, dataText)
		}
		return this
	}

	public PermissionPage verifyOptionsInPermsionDropdown(String role) {
		int columnNumber = subFeatureList.size();
		if(columnNumber == 0) return this

		for( int i = 0; i < columnNumber; i++){
			String subFeature = subFeatureList.get(i)
			String optionsData = testData.getValue(subFeature, 11)

			TestObject element = permissionCell(role, subFeature)
			scrollToAndVerifyElementVisible(element)
			click(element)
			String optionsUI = getOptionsUI()

			WebUI.verifyEqual(optionsData, optionsUI)
			pressEsc()
		}
		return this
	}

	public PermissionPage verifyMessagePresent(String expectedMsg) {
		String actualMsg = getToastMessage()
		WebUI.verifyEqual(actualMsg, expectedMsg)
		waitUntilElementInvisibleWithWebDriverWait(css("div.notistack-Snackbar"), 10)
		return this
	}

	public PermissionPage verifyWarningMessageInEditMode(String expectedMsg){
		WebUI.verifyElementText(css("div[role='tooltip']>div>div>p"), expectedMsg)
		return this
	}

	public PermissionPage verifyPermissionsMatchBetween(String role1, String role2) {
		List<FeatureEnum> mainFeatures = FeatureEnum.values()

		for(FeatureEnum item : mainFeatures) {
			List<String> subFeatures = item.getValue().split('-')

			for(String subItem : subFeatures ) {
				WebUI.verifyEqual(WebUI.getText(permissionCell(role1,subItem)), WebUI.getText(permissionCell(role2,subItem)))
				scrollToAndVerifyElementVisible(permissionCell(role1,subItem))
			}
		}
		return this
	}

	private String getToastMessage() {
		WebUI.waitForElementVisible(css("div.notistack-Snackbar>div>div"), 10)
		return WebUI.getText(css("div.notistack-Snackbar>div>div"))
	}

	private String getOptionsUI() {
		List<WebElement> options = WebUI.findWebElements(css("li[role='menuitem'][id*='admin.system.permission.edit']"), 10)
		String result = options.stream().map{e -> e.getText().toString().replace(' ', '');}.collect(Collectors.toList()).join(';')
		return result
	}
}
