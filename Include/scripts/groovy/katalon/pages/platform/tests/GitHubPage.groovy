package katalon.pages.platform.tests

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import katalon.fw.lib.BasePage

public class GitHubPage extends BasePage<GitHubPage>{
	def commitMsgTxt = { String msg -> xpath("//*[@data-testid='commit-row-item']//a[text()= '$msg']")}
	TestObject firstCommitTxt = xpath("(//*[@data-testid='commit-row-item']//a)[1]")

	//Action part

	public GitHubPage navigateToGit(String url) {
		WebUI.navigateToUrl(url)
		return this
	}

	public String getLatestCommitMsg() {
		String latestCommitTxt = WebUI.getText(firstCommitTxt)
		return latestCommitTxt
	}
	// Verification part

	public GitHubPage verifyCRUDTestCaseCommit(String msg) {
		WebUI.verifyEqual(getLatestCommitMsg(),msg)
		return this
	}

	public GitHubPage verifyRenameFolderCommit(String msg) {
		WebUI.verifyEqual(getLatestCommitMsg(),msg)
		return this
	}
	
	public GitHubPage verifyRenameTestCaseCommit(String msg) {
		WebUI.verifyElementVisible(commitMsgTxt(msg))
		return this
	}
	
	public GitHubPage verifyDeleteFolderCommit(String msg) {
		WebUI.verifyElementVisible(commitMsgTxt(msg))
		return this
	}
	public GitHubPage verifyDeleteTestCaseCommit(String msg) {
		WebUI.verifyElementVisible(commitMsgTxt(msg))
		return this
	}
}
