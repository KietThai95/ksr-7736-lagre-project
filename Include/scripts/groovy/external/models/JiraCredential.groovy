package external.models

import com.kms.katalon.util.CryptoUtil

import katalon.fw.lib.Page
import katalon.fw.lib.TestDataReader

public class JiraCredential {
	private String TEST_DATA_PATH = "Common/Plans/Jira"
	private String email
	private String apiKey
	public String url
	public String basicToken
	public int boardId
	public String boardName
	public String projectKey
	public String projectName

	public JiraCredential(String email, String apiKey, String url, int boardId, String boardName, String projectKey, String projectName, boolean isEncrypted = true) {
		if(isEncrypted) {
			this.email = CryptoUtil.decode(CryptoUtil.getDefault(email))
			this.apiKey = CryptoUtil.decode(CryptoUtil.getDefault(apiKey))
		}else {
			this.email = email
			this.apiKey = apiKey
		}
		this.basicToken = "${this.email}:${this.apiKey}".bytes.encodeBase64().toString()
		this.url = url
		this.boardId = boardId
		this.boardName = boardName
		this.projectKey = projectKey
		this.projectName = projectName
	}

	public JiraCredential() {
		TestDataReader data = Page.nav(TestDataReader).getTestDataReader(TEST_DATA_PATH)
		this.url = data.getPropertyValue("url")[0]
		this.email = CryptoUtil.decode(CryptoUtil.getDefault(data.getPropertyValue("email")[0]))
		this.apiKey = CryptoUtil.decode(CryptoUtil.getDefault(data.getPropertyValue("pwd")[0]))
		this.basicToken = "${this.email}:${this.apiKey}".bytes.encodeBase64().toString()
		this.projectKey = data.getPropertyValue("projectKey")[0]
		this.projectName = data.getPropertyValue("project")[0]
		this.boardId = Integer.parseInt(data.getPropertyValue("boardId")[0])
		this.boardName = data.getPropertyValue("boardName")[0]
	}
}
