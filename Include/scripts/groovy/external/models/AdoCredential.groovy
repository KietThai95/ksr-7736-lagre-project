package external.models

import com.kms.katalon.util.CryptoUtil

import katalon.fw.lib.Page
import katalon.fw.lib.TestDataReader

public class AdoCredential {
	private String TEST_DATA_PATH = "Common/Plans/Ado"
	public String email
	public String apiKey
	public String url
	public String project
	public String teamName
	public String apiVersion
	public String projectName

	public AdoCredential(String email, String apiKey, String url, String projectName, String teamName, String apiVersion) {
		this.email = email
		this.apiKey = apiKey
		this.url = url
		this.projectName = projectName
		this.teamName = teamName
		this.apiVersion = apiVersion
	}

	public AdoCredential() {
		TestDataReader data = Page.nav(TestDataReader).getTestDataReader(TEST_DATA_PATH)
		this.url = data.getPropertyValue("url")[0]
		this.email = CryptoUtil.decode(CryptoUtil.getDefault(data.getPropertyValue("email")[0]))
		this.apiKey = CryptoUtil.decode(CryptoUtil.getDefault(data.getPropertyValue("pwd")[0]))
		this.project = data.getPropertyValue("project")[0]
		this.projectName = this.project.replaceAll("%20", " ")
		this.teamName = data.getPropertyValue("team")[0]
		this.apiVersion = data.getPropertyValue("apiVersion")[0]
	}
}
