package katalon.pages.platform.manualtest
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BasePage


public class ManualExecutionPage extends BasePage<ManualExecutionPage>{
	private def tesRunName = {String name -> xpath("//div[@data-field='TestRunName']//p[text()='${name}']")}
	private def testRunStatus = {int rowId, String status -> xpath("//div[@data-rowindex=${rowId}]//*[@data-icon=${status}]")}
	private def testRunRow  = {int rowId -> xpath("//div[@data-rowindex=${rowId}]")}
	private def viewReportBtn  = {int rowId -> xpath("//div[@data-rowindex=${rowId}]//div[@data-field='actions']//a")}

	public ManualExecutionPage clickEnterTestResultButton() {
		WebUI.click(btn("Enter Test Result"))
		return this
	}
		
	public ManualExecutionPage clickCreateButton() {
		WebUI.click(btn("Create"))
		return this
	}
	
	public ManualExecutionPage clickonTestRunRow(int rowId) {
		WebUI.click(testRunRow(rowId))
		return this
	}
	
	public String getExecutionOrder(int rowId) {
		String href = WebUI.getAttribute(viewReportBtn(rowId), 'href')
		
		// Define the pattern to extract the test run ID
		def pattern = ~/\/project\/\d+\/ra\/test-runs\/(\d+)/
		def matcher = pattern.matcher(href)
		
		// Check if the pattern matches and extract the test run ID from the href of View Report button
		if (matcher.find()) {
			return matcher.group(1)
		} else {
			throw new IllegalArgumentException("Invalid href format: " + href)
		}
	}

	public ManualExecutionPage clickGotItButton() {
		WebUI.executeJavaScript("document.querySelector('us-bubble').shadowRoot.querySelector('#appRoot button').click()", [])
		return this
	}

	public ManualExecutionPage waitUntilPageIsDisplayed() {
		WebUI.waitForPageLoad(30)
		return this
	}

	public ManualExecutionPage verifyTestRunNotPresent(String name) {
		WebUI.verifyElementNotPresent(tesRunName(name), 30)
		return this
	}

	public ManualExecutionPage verifyTestRunPresent(String name) {
		WebUI.verifyElementPresent(tesRunName(name), 30)
		return this
	}

	public ManualExecutionPage verifyTestRunStatus(int rowId, String status) {
		WebUI.verifyElementPresent(testRunStatus(rowId, status), 120)
		return this
	}
	
}