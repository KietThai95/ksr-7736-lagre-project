package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class DuplicateTestCasePopUp extends BasePage<DuplicateTestCasePopUp>{
	def descriptionMessage = { message -> xpath("//*[@role='dialog']//*[contains(@class,'DialogContent')]//*[text()='$message']") }
	TestObject addToTestSuiteBtn = btn("Add To Test Suite")
	TestObject cancelBtn = btn("Cancel")
	TestObject title = xpath("//*[@role='dialog']//*[contains(@class,'Title') and text()='Duplicate Test Case']")
	TestObject xBtn = xpath("//*[text()='Duplicate Test Case']//*[@data-icon='xmark']")
	TestObject duplicateBtn = btn("Duplicate")

	public DuplicateTestCasePopUp clickAddToTestSuiteButton() {
		WebUI.click(addToTestSuiteBtn)
		return this
	}

	public DuplicateTestCasePopUp clickCancelButton() {
		WebUI.click(cancelBtn)
		return this
	}
	
	public DuplicateTestCasePopUp clickDuplicateBtn() {
		WebUI.click(duplicateBtn)
		return this
	}

	public DuplicateTestCasePopUp verifyPopUpDisplayed(String testCaseId, String testCaseName) {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(descriptionMessage("The following Test Case already existed in this Test Suite:"))
		WebUI.verifyElementVisible(descriptionMessage("Are you sure you want to add the selected test case to the Test Suite?"))
		WebUI.verifyElementVisible(descriptionMessage(testCaseId))
		WebUI.verifyElementVisible(descriptionMessage(testCaseName))
		return this
	}

	public DuplicateTestCasePopUp verifyAddToTestSuiteBtnClickable() {
		WebUI.verifyElementClickable(addToTestSuiteBtn)
		return this
	}

	public DuplicateTestCasePopUp verifyCancelBtnClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public DuplicateTestCasePopUp verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}
}
