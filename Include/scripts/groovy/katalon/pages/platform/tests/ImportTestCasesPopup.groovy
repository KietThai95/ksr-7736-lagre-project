package katalon.pages.platform.tests
import org.openqa.selenium.WebElement

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable
import katalon.enums.platform.tests.ImportTestCasesStep
import katalon.enums.platform.tests.TestCaseStatus
import katalon.fw.lib.BasePage
import katalon.utilities.FileUtility

public class ImportTestCasesPopup extends BasePage<ImportTestCasesPopup>{
	def stepLabel = { label -> xpath("//*[text()='$label']") }
	def uploadContent = { content -> xpath("//*[text()='$content']") }
	def checkedStep = { label -> xpath("//span[.//*[@data-testid='CheckCircleIcon']]//following-sibling::*//*[text()='$label']") }
	def fieldInput = { name -> xpath("//div[./div[text()='$name']]/following-sibling::*[2]//input") }
	def statusSelect = { name -> xpath("//div[./div[text()='$name']]/following-sibling::*[2]//div[contains(@class,'input')]") }
	def errorMessage = { message -> xpath("//*[@role='alert' and contains(@class,'Error')]//*[text()=\"$message\"]") }
	def infoMessage = { message -> xpath("//*[@role='alert' and contains(@class,'Info')]//*[text()=\"$message\"]") }
	def listOptionByIndex = { index -> xpath("(//*[@role='listbox']//*[text()])[$index]") }
	def listOptionByName = { name -> xpath("//*[@role='listbox']//*[text()='$name']") }
	def testOpsHeader = { name -> xpath("//*[@data-icon='memo']//following-sibling::*[text()='TestOps $name']") }
	def csvHeader = { name -> xpath("//*[@data-icon='file-csv']//following-sibling::*[text()='$name in CSV']") }
	def previewTab = {tab -> xpath("//*[@role='button' and text()='$tab']")}
	def radioLabel = { label -> xpath("//*[@role='radiogroup']//*[text()='$label']") }
	TestObject title = text('Import Test Cases')
	TestObject uploadIcon = xpath("//*[@data-icon='cloud-arrow-up']")
	TestObject xBtn = xpath("//*[text()='Import Test Cases']//*[@data-icon='xmark']")
	TestObject nextBtn = btn('Next')
	TestObject previousBtn = btn('Previous')
	TestObject importBtn = btn('Import')
	TestObject viewBtn = btn('View')
	TestObject uploadArea = byType('file')
	TestObject csvFileName = text('test-cases.csv')
	TestObject delimiterDropdown = id('delimiter')
	TestObject fileEncodingDropdown = id('file-enconding')
	TestObject testCaseNameInput = fieldInput("Test Case Name")
	TestObject statusInput = fieldInput("Status")
	TestObject preconditionInput = fieldInput("Precondition")
	TestObject descriptionInput = fieldInput("Description")
	TestObject stepDescriptionInput = fieldInput("Step Description")
	TestObject expectedResultInput = fieldInput("Expected Result")
	TestObject testDataInput = fieldInput("Test Data")
	TestObject defaultStatusInput = xpath("//div[./*/*[text()='Default status']]//*[@role='combobox']")

	public ImportTestCasesPopup clickDelimiter() {
		WebUI.click(delimiterDropdown)
		return this
	}

	public ImportTestCasesPopup clickFileEnconding() {
		WebUI.click(fileEncodingDropdown)
		return this
	}

	public ImportTestCasesPopup clickNextButton() {
		WebUI.click(nextBtn)
		return this
	}
	
	public ImportTestCasesPopup clickImportButton() {
		WebUI.click(importBtn)
		return this
	}
	
	public ImportTestCasesPopup clickViewButton() {
		WebUI.click(viewBtn)
		return this
	}

	public ImportTestCasesPopup clickPreviousButton() {
		WebUI.click(previousBtn)
		return this
	}

	public ImportTestCasesPopup clearStatusInput() {
		clearTextByActions(statusInput)
		return this
	}

	public ImportTestCasesPopup hoverStatusInput() {
		WebUI.mouseOver(statusInput)
		return this
	}

	public ImportTestCasesPopup clickStatusInput(String status = "") {
		WebUI.click(status.compareTo("") == 0 ? statusInput : statusSelect(status.replace("_", " ")))
		return this
	}
	
	public ImportTestCasesPopup clickTestCaseNameInput() {
		WebUI.click(testCaseNameInput)
		return this
	}

	public ImportTestCasesPopup clickPreconditionInput() {
		WebUI.click(preconditionInput)
		return this
	}

	public ImportTestCasesPopup clickDescriptionInput() {
		WebUI.click(descriptionInput)
		return this
	}

	public ImportTestCasesPopup clickStepDescriptionInput() {
		WebUI.click(stepDescriptionInput)
		return this
	}

	public ImportTestCasesPopup clickExpectedResultInput() {
		WebUI.click(expectedResultInput)
		return this
	}

	public ImportTestCasesPopup clickTestDataInput() {
		WebUI.click(testDataInput)
		return this
	}

	public ImportTestCasesPopup clickDontMapThisField() {
		WebUI.click(listOptionByIndex(1))
		return this
	}

	public ImportTestCasesPopup clickPreviewSubTab(String tab) {
		WebUI.click(previewTab(tab))
		return this
	}

	public ImportTestCasesPopup clickRadioButton(String label) {
		WebUI.click(radioLabel(label))
		return this
	}

	public ImportTestCasesPopup selectOption(String name) {
		WebUI.click(listOptionByName(name))
		return this
	}
	
	public ImportTestCasesPopup selectRadioOption(String option) {
		WebUI.click(radioLabel(option))
		return this
	}

	public ImportTestCasesPopup uploadCSV() {
		def filePath = FileUtility.getAbsolutePath('Data Files/Platform/Tests/Test Cases/test-cases.csv')
		WebUI.uploadFile(uploadArea, filePath)
		return this
	}

	public ImportTestCasesPopup verifyImportTestCasesPopUpDisplayed() {
		WebUI.verifyElementVisible(title)
		WebUI.verifyElementVisible(stepLabel('Upload CSV'))
		WebUI.verifyElementVisible(stepLabel('Field Mapping'))
		WebUI.verifyElementVisible(stepLabel('Value Mapping'))
		WebUI.verifyElementVisible(stepLabel('Preview'))
		WebUI.verifyElementVisible(uploadIcon)
		WebUI.verifyElementVisible(uploadContent('Drag and drop your file or'))
		WebUI.verifyElementVisible(uploadContent('You can also '))
		String hrefLink = WebUI.getAttribute(uploadContent('download sample CSV file'), "href")
		String expectedLink = "https://download.katalon.com/testops/test-management/test-cases.csv"
		WebUI.verifyMatch(hrefLink, expectedLink, true)
		WebUI.verifyElementVisible(uploadContent('Advanced Configuration'))
		WebUI.verifyElementVisible(uploadContent('Delimiter'))
		WebUI.verifyElementVisible(uploadContent('File Encoding'))
		return this
	}

	public ImportTestCasesPopup verifyXBtnClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public ImportTestCasesPopup verifyNextBtnClickable() {
		WebUI.verifyElementClickable(nextBtn)
		return this
	}

	public ImportTestCasesPopup verifyImportBtnClickable() {
		WebUI.verifyElementClickable(importBtn)
		return this
	}

	public ImportTestCasesPopup verifyNextBtnNotClickable() {
		WebUI.verifyElementNotClickable(nextBtn)
		return this
	}

	public ImportTestCasesPopup verifyPreviousBtnClickable() {
		WebUI.verifyElementClickable(previousBtn)
		return this
	}

	public ImportTestCasesPopup verifyBrowserClickable() {
		WebUI.verifyElementClickable(uploadContent(' Browse'))
		return this
	}

	public ImportTestCasesPopup verifyCSVFileIsDisplayed() {
		WebUI.verifyElementVisible(csvFileName)
		return this
	}

	public ImportTestCasesPopup verifyCommaOptionIsDefaultSelected() {
		WebUI.verifyElementText(delimiterDropdown, ',')
		return this
	}

	public ImportTestCasesPopup verifyUTF8OptionIsDefaultSelected() {
		WebUI.verifyElementText(fileEncodingDropdown, 'UTF-8')
		return this
	}

	public ImportTestCasesPopup verifyListOfDelimiterIsCorrect(List<String> expectedListDelimiter) {
		List<String> actualListDelimiter = getListOfString()
		WebUI.verifyEqual(actualListDelimiter, expectedListDelimiter)
		return this
	}

	public ImportTestCasesPopup verifyListOfFileEncodingIsCorrect(List<String> expectedListFileEncoding) {
		List<String> actualListFileEncoding = getListOfString()
		WebUI.verifyEqual(actualListFileEncoding, expectedListFileEncoding)
		return this
	}

	public List<String> getListOfString() {
		List<WebElement> elements = WebUI.findWebElements(xpath("//*[@role='option']"), GlobalVariable.sleepSomeTime)
		List<String> result = elements.collect{ it -> it.getText()}
		return result
	}

	public ImportTestCasesPopup verifyStepChecked(String label) {
		WebUI.verifyElementVisible(checkedStep(label))
		return this
	}

	public ImportTestCasesPopup verifyFieldMappingDisplayed() {
		verifyStepChecked(ImportTestCasesStep.UPLOAD_CSV.getValue())
		WebUI.verifyElementVisible(testCaseNameInput)
		WebUI.verifyElementVisible(statusInput)
		WebUI.verifyElementVisible(preconditionInput)
		WebUI.verifyElementVisible(descriptionInput)
		WebUI.verifyElementVisible(stepDescriptionInput)
		WebUI.verifyElementVisible(expectedResultInput)
		WebUI.verifyElementVisible(testDataInput)
		WebUI.verifyElementVisible(testOpsHeader("Field"))
		WebUI.verifyElementVisible(csvHeader("Column"))
		return this
	}

	public ImportTestCasesPopup verifyErrorMessage(String message) {
		WebUI.verifyElementVisible(errorMessage(message))
		return this
	}

	public ImportTestCasesPopup verifyInstructionMessage(String message) {
		WebUI.verifyElementVisible(infoMessage(message))
		return this
	}

	public ImportTestCasesPopup verifyWaringMessage(String expectedMessage) {
		String actualMessage = WebUI.getText(xpath("//*[contains(@class,'Alert-message')]"))
		println "Message = " + actualMessage
		WebUI.verifyMatch(actualMessage, expectedMessage, true)
		return this
	}

	public ImportTestCasesPopup verifyListFirstOption(String name) {
		WebUI.verifyMatch(WebUI.getText(listOptionByIndex(1)), name, false)
		return this
	}

	public ImportTestCasesPopup verifyValueMappingWithoutStatusDisplayed() {
		verifyStepChecked(ImportTestCasesStep.UPLOAD_CSV.getValue())
		verifyStepChecked(ImportTestCasesStep.FIELD_MAPPING.getValue())
		WebUI.verifyElementVisible(text("Default status"))
		WebUI.verifyElementVisible(defaultStatusInput)
		return this
	}

	public ImportTestCasesPopup verifyValueMappingWithStatusDisplayed() {
		verifyStepChecked(ImportTestCasesStep.UPLOAD_CSV.getValue())
		verifyStepChecked(ImportTestCasesStep.FIELD_MAPPING.getValue())
		WebUI.verifyElementVisible(statusSelect(TestCaseStatus.DRAFT.toString()))
		WebUI.verifyElementVisible(statusSelect(TestCaseStatus.IN_REVIEW.toString().replace("_", " ")))
		WebUI.verifyElementVisible(statusSelect(TestCaseStatus.INACTIVE.toString()))
		WebUI.verifyElementVisible(statusSelect(TestCaseStatus.PUBLISHED.toString()))
		WebUI.verifyElementVisible(statusSelect(TestCaseStatus.READY_TO_REVIEW.toString().replace("_", " ")))
		WebUI.verifyElementVisible(testOpsHeader("Status"))
		WebUI.verifyElementVisible(csvHeader("Status"))
		return this
	}

	public ImportTestCasesPopup verifyPreviewWithoutStatusDisplayed() {
		verifyStepChecked(ImportTestCasesStep.UPLOAD_CSV.getValue())
		verifyStepChecked(ImportTestCasesStep.FIELD_MAPPING.getValue())
		verifyStepChecked(ImportTestCasesStep.VALUE_MAPPING.getValue())
		WebUI.verifyElementVisible(previewTab('Duplicated test cases'))
		WebUI.verifyElementVisible(previewTab('Special characters'))
		WebUI.verifyElementVisible(previewTab('First test case preview'))
		return this
	}

	public ImportTestCasesPopup verifyPreviewWithStatusDisplayed() {
		verifyStepChecked(ImportTestCasesStep.UPLOAD_CSV.getValue())
		verifyStepChecked(ImportTestCasesStep.FIELD_MAPPING.getValue())
		verifyStepChecked(ImportTestCasesStep.VALUE_MAPPING.getValue())
		WebUI.verifyElementVisible(previewTab('Duplicated test cases'))
		WebUI.verifyElementVisible(previewTab('Special characters'))
		WebUI.verifyElementVisible(previewTab('Invalid status'))
		WebUI.verifyElementVisible(previewTab('First test case preview'))
		return this
	}

	public ImportTestCasesPopup verifyDuplicatedTestCaseDisplayed() {
		WebUI.verifyElementVisible(radioLabel('Keep all and add the suffix.'))
		WebUI.verifyElementVisible(radioLabel('Do not import.'))
		WebUI.verifyElementVisible(text('Verify Home Page'))
		return this
	}

	public ImportTestCasesPopup verifySpecialCharactersDisplayed() {
		WebUI.verifyElementVisible(radioLabel('Replace with underscore (_).'))
		WebUI.verifyElementVisible(radioLabel('Do not import.'))
		WebUI.verifyElementVisible(text('Verify Resources Page !@#'))
		return this
	}

	public ImportTestCasesPopup verifyInvalidStatusDisplayed() {
		WebUI.verifyElementVisible(radioLabel('Select a default status.'))
		WebUI.verifyElementVisible(radioLabel('Do not import.'))
		WebUI.verifyElementVisible(text('Verify Integration Page'))
		WebUI.verifyElementVisible(text("Default status"))
		WebUI.verifyElementVisible(defaultStatusInput)
		return this
	}

	public ImportTestCasesPopup verifyDefaultStatusNotPresent() {
		WebUI.verifyElementNotPresent(text("Default status"), GlobalVariable.sleepSomeTime)
		WebUI.verifyElementNotPresent(defaultStatusInput, GlobalVariable.sleepSomeTime)
		return this
	}

	public ImportTestCasesPopup verifyFirstTestCasePreviewDisplayed() {
		WebUI.verifyElementVisible(text('Verify Login successfully'))
		WebUI.verifyElementVisible(text('Description'))
		WebUI.verifyElementVisible(text('Precondition'))
		WebUI.verifyElementVisible(text('Test Steps'))
		return this
	}

	public ImportTestCasesPopup waitForImportProcessCompleted() {
		WebUI.waitForElementVisible(text("Import process completed!"), GlobalVariable.sleepSomeTime)
		return this
	}

	public ImportTestCasesPopup verifyNumberOfImportedTestCases(int importedTestCases, int failedTestCases = 0) {
		String actualResult = WebUI.getText(xpath("//*[text()='Import process completed!']//following-sibling::*"))
		String expectedResult = "$importedTestCases test cases have been imported." + (failedTestCases == 0 ? "" : " $failedTestCases test cases failed.")
		WebUI.verifyMatch(actualResult, expectedResult, false)
		return this
	}
}