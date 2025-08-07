package katalon.pages.platform.assests

import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable
import katalon.constants.platform.core.Message
import katalon.fw.lib.BasePage

public class CreateBaselineCollectionDialog extends BasePage<CreateBaselineCollectionDialog>{

	//TestObject
	TestObject inputBLCName = xpath("//*[text()='Baseline Collection Name']/following::div//input[@type='text']")
	TestObject uploadImage = xpath("//*[@id='upload-file']")
	TestObject unqualitiedImage = xpath("//div[text() = '${Message.LARGER_FILE}']")
	TestObject createBtn = xpath("//*[@role='dialog']//button[text() = 'Create']")
	TestObject removeUnquatifiedImage = xpath("//*[text() = '${Message.LARGER_FILE}']/ancestor::div/img/parent::div/following-sibling::button")

	def uploadedImage = {String name -> xpath("//*[@aria-label='$name']")}
	def numberOfImages = { String number -> xpath("//div[text() = '$number attachments']")}
	def numberOfUnquatifiedImage = {String number -> xpath("//div[text() = '$number ${Message.UNQUALIFIED_IMAGE}']")}

	//Action
	public CreateBaselineCollectionDialog inputBLCName(String name) {
		WebUI.setText(inputBLCName, name)
		return this
	}

	public CreateBaselineCollectionDialog uploadMultipleImages(List<String> filePaths) {
		WebUI.sendKeys(uploadImage, filePaths.join('\n'))
		return this
	}

	public CreateBaselineCollectionDialog clickCreateBtn() {
		WebUI.click(createBtn)
		WebUI.delay(GlobalVariable.sleepSomeTime)
		return this
	}

	public CreateBaselineCollectionDialog removeUnquatifiedImage() {
		WebUI.click(removeUnquatifiedImage)
		return this
	}

	// Verification
	public CreateBaselineCollectionDialog verifyBLCNameRequire() {
		WebUI.verifyTextPresent(Message.EMPTY_FIELD, false)
		return this
	}

	public CreateBaselineCollectionDialog verifyUnquatifiedImages() {
		WebUI.verifyTextPresent(Message.LARGER_FILE, false)
		return this
	}

	public CreateBaselineCollectionDialog verifyImageList(List<String> listImageName) {
		listImageName.each { imageName ->
			WebUI.verifyElementVisible(uploadedImage(imageName))
		}
		return this
	}

	public CreateBaselineCollectionDialog verifyNumberOfImage(int number) {
		WebUI.verifyElementVisible(numberOfImages(number.toString()))
		return this
	}

	public CreateBaselineCollectionDialog verifyNumberOfUnquatifiedImage() {
		List<WebElement> elements = WebUI.findWebElements(unqualitiedImage, GlobalVariable.sleepSomeTime)
		WebUI.verifyElementVisible(numberOfUnquatifiedImage(elements.size().toString()))
		return this
	}
}
