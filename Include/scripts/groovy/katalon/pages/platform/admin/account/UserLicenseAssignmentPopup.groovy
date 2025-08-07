package katalon.pages.platform.admin.account

import org.openqa.selenium.WebElement

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class UserLicenseAssignmentPopup extends BasePage<UserLicenseAssignmentPopup> {
	private def title = css("div.MuiDialogTitle-root")
	private def searchField = css("input[placeholder='Search']")
	private def closeButton = id("licenseManagement.dialog.licenseSource.assignedUser.close.button")
	
	public UserLicenseAssignmentPopup clickClose() {
		click(closeButton)
		return this
	}
	
	public UserLicenseAssignmentPopup verifyTitle(String tabName){
		WebUI.verifyElementText(title, "$tabName - User License Assignment")
		return this
	}
	
	public UserLicenseAssignmentPopup verifySearchFieldPresent(){
		verifyElementVisible(searchField, 5)
		return this
	}
	
	public UserLicenseAssignmentPopup verifyUserTablePresent() {
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='user']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='status']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='organization']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='assignedDate']"))
		WebUI.verifyElementVisible(css("div[role='columnheader'][data-field='assignedBy']"))
		return this
	}
}
