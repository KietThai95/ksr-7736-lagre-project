package katalon.pages.platform.executions

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class SelectTestSuitesDialog extends BasePage<SelectTestSuitesDialog>{
	def repositoryName = {String value -> return xpath("//span[@aria-label='${value}']")}

	def tsOrTscAddBtn = {String value -> return xpath("//*[@aria-label='${value}']/ancestor::div[@role='gridcell']/following-sibling::*")}
	def expandRepoBtn = { name -> xpath("//*[@role='treeitem'][.//*[text()='$name']]//*[./*[@data-icon='chevron-right']]") }

	def selectedRepo = { String name -> xpath("//*[@role='treeitem']//*[contains(@class,'selected')]//*[text()='$name']") }

	// Icon
	String leftSidebarLocator = "//*[@role='dialog']//ul[@role='tree']"
	TestObject katalonCloudIcon = xpath("$leftSidebarLocator//*[.='Katalon Cloud']//*[@data-icon='cloud']")
	TestObject gitRepoIcon = xpath("$leftSidebarLocator//*[@data-icon='folder-bookmark']")
	TestObject folderIcon = xpath("$leftSidebarLocator//*[@data-icon='folder']")
	String availableTSSidebar = "//*[@role='dialog']//*[@role='treegrid'][.//*[text()='Available Test Suites']]"
	String selectedTSSidebar = "//*[@role='dialog']//*[@role='treegrid'][.//*[text()='Selected Test Suites']]"
	TestObject addTSorTSCIcon = xpath("$availableTSSidebar//*[@data-icon='circle-plus']")	
	
	def tsIcon = { String sidebar -> xpath("$sidebar//*[@data-icon='layer-group']") }
	def tscIcon = { String sidebar -> xpath("$sidebar//*[@data-icon='cube']") }
	def removeTSorTSCIcon = { String sidebar -> xpath("$sidebar//*[@data-icon='circle-minus']") }	 

	// Input
	TestObject searchInput = id("search-input")

	// Button
	TestObject saveBtn = xpath("//*[@role='dialog']//button[text()='Save']")
	TestObject cancelBtn = xpath("//*[@role='dialog']//button[text()='Cancel']")
	TestObject xBtn = xpath("//*[@role='dialog']//button[.//*[@data-icon='xmark']]")

	/* Action */
	// Click
	public SelectTestSuitesDialog clickSaveButton() {
		WebUI.click(saveBtn)
		return this
	}

	public SelectTestSuitesDialog clickExpandRepository(String repoName) {
		WebUI.click(expandRepoBtn(repoName))
		return this
	}

	// Input
	public SelectTestSuitesDialog inputSearch(String testSuiteName) {
		WebUI.sendKeys(searchInput, testSuiteName)
		return this
	}

	// Select
	public SelectTestSuitesDialog selectRepo(String name) {
		WebUI.click(repositoryName(name))
		return this
	}

	public SelectTestSuitesDialog selectTestSuites(String name) {
		WebUI.click(tsOrTscAddBtn(name))
		return this
	}

	/* Verification */
	public SelectTestSuitesDialog verifySelectTestSuitesDialogDisplayed() {
		WebUI.verifyElementVisible(text("Select Test Suites"))
		WebUI.verifyElementVisible(searchInput)
		return this
	}

	public SelectTestSuitesDialog verifyAvailableTestSuitesDisplayed() {
		WebUI.verifyElementVisible(text("Available Test Suites"))
		WebUI.verifyElementVisible(katalonCloudIcon)
		WebUI.verifyElementVisible(gitRepoIcon)
		WebUI.verifyElementVisible(folderIcon)
		WebUI.verifyElementVisible(tsIcon(availableTSSidebar))
		WebUI.verifyElementVisible(tscIcon(availableTSSidebar))
		WebUI.verifyElementVisible(addTSorTSCIcon)
		WebUI.verifyElementVisible(removeTSorTSCIcon(availableTSSidebar))
		return this
	}

	public SelectTestSuitesDialog verifySelectedTestSuitesDisplayed() {
		WebUI.verifyElementVisible(text("Selected Test Suites"))
		WebUI.verifyElementVisible(tsIcon(selectedTSSidebar))
		WebUI.verifyElementVisible(tscIcon(selectedTSSidebar))
		WebUI.verifyElementVisible(removeTSorTSCIcon(selectedTSSidebar))
		return this
	}

	public SelectTestSuitesDialog verifyXButtonClickable() {
		WebUI.verifyElementClickable(xBtn)
		return this
	}

	public SelectTestSuitesDialog verifyCancelButtonClickable() {
		WebUI.verifyElementClickable(cancelBtn)
		return this
	}

	public SelectTestSuitesDialog verifySaveButtonClickable() {
		WebUI.verifyElementClickable(saveBtn)
		return this
	}
}
