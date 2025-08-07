package katalon.pages.platform.admin.user

import katalon.fw.lib.BasePage

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI



public class UserProfilePage extends BasePage<UserProfilePage>{

	private def editInformationButton = id("userProfile.button.edit.information")
	private def changePassword = id("userProfile.button.edit.password")
	private def tabButton = {String text -> xpath("//div[contains(@class,'MuiTabs-root')]//button[text()='$text']")}
	private def accountInfoText = { label -> xpath("//p[text()='$label']/following-sibling::div//p") }
	private def columnHeader = {label -> css("div[role='columnheader'][data-field='$label']")}
	private def phoneText = xpath("//*[local-name()='svg'][@data-icon='phone']/following-sibling::p")
	private def titleText = xpath("//*[local-name()='svg'][@data-icon='address-card']/following-sibling::p")
	private def lnkGetKatalonLicense = css("a[href*='purchase']")

	public UserProfilePage clickChangePasswordButton() {
		WebUI.click(changePassword)
		return this
	}

	public UserProfilePage clickAccountTab() {
		WebUI.click(tabButton("Account"))
		return this
	}

	public UserProfilePage clickProjectTab() {
		WebUI.click(tabButton("Project"))
		return this
	}

	public UserProfilePage clickEditInformationButton() {
		WebUI.click(editInformationButton)
		return this
	}


	public UserProfilePage verifyTitle() {
		waitUntilElementVisibleWithWebDriverWait(text("User Profile"), 10)
		WebUI.verifyTextPresent("User Profile", false)
		return this
	}

	public UserProfilePage verifyEmail(String email) {
		waitUntilElementVisibleWithWebDriverWait(text(email), 10)
		WebUI.verifyTextPresent(email, false)
		return this
	}

	public UserProfilePage verifyProjectTablePresent() {
		WebUI.verifyElementVisible(columnHeader("project"))
		WebUI.verifyElementVisible(columnHeader("organization"))
		WebUI.verifyElementVisible(columnHeader("roles"))
		WebUI.verifyElementVisible(columnHeader("startDate"))
		return this
	}

	public UserProfilePage verifyAccountInfoSection(String accountName, String orgName) {
		WebUI.verifyElementText(accountInfoText("Account"), accountName)
		WebUI.verifyElementText(accountInfoText("Organization"), orgName)
		WebUI.verifyTextPresent("Account Role", false)
		WebUI.verifyTextPresent("TestOps - License Source", false)
		WebUI.verifyTextPresent("KSE - License Source", false)
		return this
	}

	public UserProfilePage verifyChangePasswordButtonClickable() {
		WebUI.verifyElementClickable(changePassword)
		return this
	}

	public UserProfilePage verifyEditInformationButtonClickable() {
		WebUI.verifyElementClickable(editInformationButton)
		return this
	}

	public UserProfilePage verifyLoggedInAccountPresent(String accountName) {
		WebUI.verifyElementText(xpath("//div[text()='Logged in']/preceding-sibling::p"), accountName)
		return this
	}

	public UserProfilePage verifyPhone(String phone) {
		WebUI.verifyElementText(phoneText, phone)
		return this
	}

	public UserProfilePage verifyTitle(String title) {
		WebUI.verifyElementText(titleText, title)
		return this
	}

	public UserProfilePage verifyGetKatalonLicenseLink() {
		WebUI.verifyElementText(lnkGetKatalonLicense, "Get a Katalon license")
		return this
	}
}
