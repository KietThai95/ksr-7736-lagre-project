package katalon.pages.platform.manualtest
import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class ManualTestCaseDetail extends BasePage<ManualTestCaseDetail>{
	TestObject rowGroup = xpath("//div[@role='rowgroup']")
	TestObject newStepButton = xpath("//button[@data-testid='manual-editor-add-new-row']")
	TestObject newStepTooltip = xpath("//span[@aria-label=\"You don't have permission to do this action\"]")
	TestObject moveToButton = xpath("//div[@aria-label='Move to']//button")
	TestObject duplicateButton = xpath("//div[@aria-label='Duplicate']//button")
	TestObject deleteButton = xpath("//div[@aria-label='Delete']//button")
	TestObject row = xpath("//div[@data-testid='manual-editor-row']")
	TestObject saveButton = xpath("//button[@data-testid='test-case-detail-drawer-accept-button']")
	private def repositoryFolder = {String testCaseFolder -> xpath("//div[@role='tooltip' and @id='repository-selector']//div//div//div[text()='$testCaseFolder']")}
	private def errorBanner = {String msgContent -> xpath("//div[@data-testid='inline-error-banner']//span[text()='$msgContent']")}
	TestObject repositorySelector = xpath("//div[@data-testid='test-case-detail-drawer']//div[@data-testid='repository-selector-input']")
	private def folderExpandIcon = {String index -> xpath("//ul[@id='mui-tree-view-${index}']//*[name()='svg' and @data-testid='repository-tree-view-expand-icon']")}

	public ManualTestCaseDetail doubleClickOnCell(String rowID,String fieldName) {
		WebUI.doubleClick(cell(rowID, fieldName))
		return this
	}

	public ManualTestCaseDetail sendText(String text) {
		TestObject textAreaObject = textarea("manual-editor-edit-cell")
		WebUI.setText(textAreaObject, text)
		return this
	}

	public ManualTestCaseDetail copyRow(String rowID1, String fieldName1, String rowID2, String fieldName2) {
		WebUI.sendKeys(cell(rowID1, fieldName1), getCopyShortcut())
		WebUI.sendKeys(cell(rowID2, fieldName2), getPasteShortcut())
		return this
	}

	public ManualTestCaseDetail cutRow(String rowID1, String fieldName1, String rowID2, String fieldName2) {
		WebUI.sendKeys(cell(rowID1, fieldName1), getCutShortcut())
		WebUI.sendKeys(cell(rowID2, fieldName2), getPasteShortcut())
		return this
	}

	public ManualTestCaseDetail pressTabOnCell(String rowID, String fieldName) {
		WebUI.sendKeys(cell(rowID, fieldName), Keys.chord(Keys.TAB))
		return this
	}

	public ManualTestCaseDetail pressShiftTabOnCell(String rowID, String fieldName) {
		WebUI.sendKeys(cell(rowID, fieldName), Keys.chord(Keys.SHIFT, Keys.TAB))
		return this
	}

	public ManualTestCaseDetail deleteRows(int number) {
		WebUI.click(cell("0", "__reorder__"))

		if (number > 1) {
			String arrowDownKeys = Keys.chord((1..(number-1)).collect { Keys.ARROW_DOWN }.join(''))
			WebUI.sendKeys(cell("0", "__reorder__"), Keys.chord(Keys.SHIFT, arrowDownKeys))
		}

		WebUI.click(actionMenu("manual-editor-floating-delete"))
		WebUI.delay(1)
		return this
	}

	public ManualTestCaseDetail undo() {
		WebUI.sendKeys(cell("0", "testData"), getUndoShortcut())
		return this
	}

	public ManualTestCaseDetail redo() {
		WebUI.sendKeys(cell("0", "testData"), getRedoShortcut())
		return this
	}

	public ManualTestCaseDetail deleteTextInOneCell(String rowID, String fieldName) {
		WebUI.sendKeys(cell(rowID, fieldName), Keys.chord(Keys.DELETE))
		return this
	}

	public ManualTestCaseDetail copyMultiRowsByKeyShortcut(String rowID1, String rowID2, int row) {
		String arrowDownKeys = Keys.chord((1..(row-1)).collect { Keys.ARROW_DOWN }.join(''))
		WebUI.click(cell(rowID1, "__reorder__"))
		WebUI.sendKeys(cell(rowID1, "__reorder__"), Keys.chord(Keys.SHIFT, arrowDownKeys))
		WebUI.sendKeys(cell(rowID1, "__reorder__"), getCopyShortcut())
		WebUI.click(cell(rowID2, "__reorder__"))
		WebUI.sendKeys(cell(rowID2, "__reorder__"), getPasteShortcut())
		return this
	}

	public ManualTestCaseDetail cutMultiRowsByKeyShortcut(String rowID1, String rowID2, int row) {
		String arrowDownKeys = Keys.chord((1..(row-1)).collect { Keys.ARROW_DOWN }.join(''))
		WebUI.click(cell(rowID1, "__reorder__"))
		WebUI.sendKeys(cell(rowID1, "__reorder__"), Keys.chord(Keys.SHIFT, arrowDownKeys))
		WebUI.sendKeys(cell(rowID1, "__reorder__"), getCutShortcut())
		WebUI.click(cell(rowID2, "__reorder__"))
		WebUI.sendKeys(cell(rowID2, "__reorder__"), getPasteShortcut())

		return this
	}

	public ManualTestCaseDetail copyPasteOneCell(String rowID1, String fieldName1, String rowID2, String fieldName2) {
		WebUI.sendKeys(cell(rowID1, fieldName1), getCopyShortcut())
		WebUI.sendKeys(cell(rowID2, fieldName2), getPasteShortcut())
		return this
	}

	public ManualTestCaseDetail cutPasteOneCell(String rowID1, String fieldName1, String rowID2, String fieldName2) {
		WebUI.sendKeys(cell(rowID1, fieldName1), getCutShortcut())
		WebUI.sendKeys(cell(rowID2, fieldName2), getPasteShortcut())
		return this
	}

	public ManualTestCaseDetail duplicateRows(String rowID, int row) {
		String arrowDownKeys = Keys.chord((1..(row-1)).collect { Keys.ARROW_DOWN }.join(''))
		WebUI.click(cell(rowID, "__reorder__"))
		WebUI.sendKeys(cell(rowID, "__reorder__"), Keys.chord(Keys.SHIFT, arrowDownKeys))
		WebUI.click(actionMenu("manual-editor-floating-duplicate"))
		return this
	}

	public ManualTestCaseDetail clickGenerateStepsButton() {
		WebUI.click(btn("Generate Steps"))
		return this
	}

	public ManualTestCaseDetail clickRegenerateStepsButton() {
		WebUI.click(btn("Regenerate Steps"))
		return this
	}


	public ManualTestCaseDetail waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(30)
		return this
	}

	public boolean verifyElementContainsLink(String rowID, String fieldName, String expectedLink) {
		TestObject cell = cell(rowID, fieldName)
		TestObject anchor = new TestObject().addProperty("xpath", ConditionType.EQUALS, "${cell.findPropertyValue('xpath')}//a[@data-testid='manual-editor-anchors']")

		// Get the href attribute from the anchor element
		String actualLink = WebUI.getAttribute(anchor, 'href')

		// Print the actual link for debugging purposes
		println "Actual link----------------: ${actualLink}"

		actualLink = actualLink?.replaceAll(/\/$/, '')
		expectedLink = expectedLink?.replaceAll(/\/$/, '')
		return actualLink == expectedLink
	}

	public ManualTestCaseDetail verifyLink(String rowID, String fieldName, String expectedLink) {
		boolean isVerified = verifyElementContainsLink(rowID, fieldName, expectedLink)
		assert isVerified : "Verification failed for link in cell with row ID: ${rowID} and field name: ${fieldName}"
		return this
	}

	public ManualTestCaseDetail verifyTextNotInCell(String label) {
		WebUI.verifyElementNotPresent(text(label), 5)
		return this
	}

	public boolean verifyContentInCells(String label, int visibleCount) {
		List<WebElement> elements = WebUI.findWebElements(text(label), 10)
		return elements.size() == visibleCount
	}

	public ManualTestCaseDetail verifyText(String label, int visibleCount) {
		boolean isVerified = verifyContentInCells(label, visibleCount)
		assert isVerified : "Verification failed for text: ${label}"
		return this
	}

	public ManualTestCaseDetail verifyElementContainsText(String rowID, String fieldName, String expectedText) {
		doubleClickOnCell(rowID, fieldName)

		String actualText = WebUI.getText(textarea("manual-editor-edit-cell"))
		WebUI.verifyEqual(actualText, expectedText)
		return this
	}

	public ManualTestCaseDetail verifyStepContent(String rowID, String fieldName, String expectedText) {
		String actualText = WebUI.getText(cell(rowID, fieldName))
		WebUI.verifyEqual(actualText, expectedText)
		return this
	}

	public ManualTestCaseDetail verifyCellFocused(String row_index, String fieldName) {
		verifyTrue(isElementFocusedByJS(cell(row_index, fieldName)))
		return this
	}

	public ManualTestCaseDetail verifyCellUnFocused(String row_index, String fieldName) {
		verifyFalse(isElementFocusedByJS(cell(row_index, fieldName)))
		return this
	}

	public ManualTestCaseDetail verifyRowNotVisible() {
		WebUI.verifyElementNotVisible(rowGroup)
		return this
	}

	public ManualTestCaseDetail verifyRowNotVisibleOnDrawer() {
		WebUI.verifyElementNotPresent(row, 10)
		return this
	}

	public ManualTestCaseDetail verifyNewStepButonDisabled() {
		WebUI.verifyElementPresent(newStepButton, 10)
		WebUI.verifyElementNotClickable(newStepButton)
		WebUI.verifyElementPresent(newStepTooltip, 10)
		return this
	}

	public ManualTestCaseDetail verifyButtonGroupNotVisible() {
		WebUI.verifyElementNotPresent(deleteButton, 10)
		WebUI.verifyElementNotPresent(duplicateButton, 10)
		return this
	}

	public ManualTestCaseDetail clickSaveButtonOnDrawer() {
		WebUI.click(saveButton)
		return this
	}

	//Action to verify the Select location
	public ManualTestCaseDetail verifyTheDropdownSelectLocationDisplaysOnTheFooter() {
		WebUI.verifyElementVisible(repositorySelector)
		return this
	}

	public ManualTestCaseDetail clickOnDropdownSelectLocation() {
		WebUI.waitForElementVisible(repositorySelector, currentWindowIndex)
		WebUI.click(repositorySelector)
		return this
	}

	public ManualTestCaseDetail expandFolderOfSelectLocationAtIndex(String index) {
		WebUI.click(folderExpandIcon(index))
		return this
	}

	public ManualTestCaseDetail verifySystemDisplaysTestCaseFolder(String testCaseFolderName) {
		WebUI.waitForElementVisible(repositoryFolder(testCaseFolderName), currentWindowIndex)
		WebUI.verifyElementVisible(repositoryFolder(testCaseFolderName))
		return this
	}
	public ManualTestCaseDetail selectTheTestCaseFolder(String testCaseFolder) {
		WebUI.click(repositoryFolder(testCaseFolder))
		return this
	}

	public ManualTestCaseDetail verifySystemDisplaysInlineMessage(String msgContent) {
		WebUI.verifyElementVisible(errorBanner(msgContent))
		return this
	}
}