package katalon.pages.platform.manualtest
import org.openqa.selenium.Keys
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.constants.platform.manualtest.Message
import katalon.fw.lib.BasePage

public class ViewTestCaseResultsDialog extends BasePage<ViewTestCaseResultsDialog>{
	private def totalExecutedTestCases = {String text -> xpath("//div[@aria-label='Total marked test results'][./span[text()='$text']]") }
	private def totalTestCasesInTestRun = xpath("//span[@data-testid='total-number-test-id']")

	private def totalTestCasesLocator = {String status -> xpath("//div[@aria-label='Total ${status} results']//span[@data-testid='result-number-test-id']")}
	private def totalTestCasesInUniqueEnvironmentLocator = {String status -> xpath("//div[@aria-label='Total ${status} results in environment']")}

	private def progressBarColor = {String text -> xpath("//div[@data-testid='bar-segment-id'][@color='$text']") }

	private def environmentCollapsible = xpath("//span[contains(@class,'MuiButton-icon')]//*[name()='svg' and @data-icon='chevron-right']")
	private def testCasesIcon = xpath("//div[@data-testid='view-results-data-table-row']//*[name()='svg' and @data-icon='file-lines']")
	private def closeDialogButton = xpath("//button[text()='Close']")

	private String actualTotalTestCasesInTestRun
	private String actualTotalTestCases

	// verify Total Executed Test Cases
	public ViewTestCaseResultsDialog verifyTotalExecutedTestCasesEqual(String ActualTotalExecutedTestCases) {
		WebUI.verifyElementVisible(totalExecutedTestCases(ActualTotalExecutedTestCases))
		return this
	}

	// verify Total Test Cases
	public ViewTestCaseResultsDialog verifyTotalTestCasesEqual() {
		WebUI.verifyElementVisible(totalTestCasesInTestRun)
		String originalTextTotalTestCases = WebUI.getText(totalTestCasesInTestRun)
		actualTotalTestCasesInTestRun = originalTextTotalTestCases.replace("/", "")
		return this
	}

	//	verify No Of TODO Test Cases Result when users have not started testing yet
	public ViewTestCaseResultsDialog verifyNoOfToDoTestCasesEqualTotalTestCasesBeforeExecution(String status) {
		verifyNoOfTestCasesWithStatusEqual(status, actualTotalTestCasesInTestRun)
	}

	public ViewTestCaseResultsDialog verifyNoOfToDoTestCasesResultInUniqueEnvironmentEqualTotalTestCasesBeforeExecution(String status) {
		verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual(status, actualTotalTestCasesInTestRun)
	}

	//	verify No Of Test Cases Result with status when users have started testing
	public ViewTestCaseResultsDialog verifyNoOfTestCasesWithStatusEqual(String status, expectedTotalTestCases) {
		WebUI.verifyElementVisible(totalTestCasesLocator(status))
		actualTotalTestCases = WebUI.getText(totalTestCasesLocator(status))
		assert expectedTotalTestCases == actualTotalTestCases : "Expected ${expectedTotalTestCases} executed TCs, but got Actual ${actualTotalTestCases} ${status} executed TC"
		return this
	}

	public ViewTestCaseResultsDialog verifyNoOfTestCasesWithStatusInUniqueEnvironmentEqual(String status, String expectedTotalTestCases) {
		WebUI.verifyElementVisible(totalTestCasesInUniqueEnvironmentLocator(status))
		actualTotalTestCases = WebUI.getText(totalTestCasesInUniqueEnvironmentLocator(status))
		assert expectedTotalTestCases == actualTotalTestCases : "Expected ${expectedTotalTestCases} executed TCs in environment, but got Actual ${actualTotalTestCases} ${status} executed TC"
		return this
	}

	public ViewTestCaseResultsDialog verifyProgressBarIsDiplayedWithColorCode(String colorCode) {
		WebUI.verifyElementVisible(progressBarColor(colorCode))
		return this
	}

	public ViewTestCaseResultsDialog verifyAlllEnvironmentIsCollapsedByDefault() {
		WebUI.verifyElementVisible(environmentCollapsible)
		return this
	}

	public ViewTestCaseResultsDialog clickEnvironmentCollapseIcon() {
		WebUI.click(environmentCollapsible)
		return this
	}

	public ViewTestCaseResultsDialog verifyAllTestCasesAreExpanded() {
		WebUI.verifyElementVisible(testCasesIcon)
		return this
	}

	public ViewTestCaseResultsDialog clickCloseDialogButton() {
		WebUI.click(closeDialogButton)
		return this
	}
}