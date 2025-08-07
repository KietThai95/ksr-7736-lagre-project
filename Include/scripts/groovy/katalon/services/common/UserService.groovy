package katalon.services.common

import com.kms.katalon.util.CryptoUtil

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class UserService extends BaseService<UserService> {
	static String MeUrl = GlobalVariable.testOpsApiUrl + "/api/v1/users/me"
	static String changePasswordUrl = GlobalVariable.katalonApiUrl + "/v2/admin/users/password"

	public UserService getMe () {
		initRequestObject().setUrl(MeUrl)
				.setBearerAuthorizationHeader()
				.setHeader("accept-language", "en-US,en;q=0.9")
				.sendGetRequest()
		return this
	}

	public UserService getRequestHeader(String projectId) {
		def projects = getMe().parseResponseBodyToJsonObject().projects
		String accountUUID = projects.find { it.id == projectId.toInteger() }.team.organization.accountUUID
		GlobalVariable.accountUUID = accountUUID
		GlobalVariable.projectId = projectId
		GlobalVariable.requestHeader = ['x-account-id': accountUUID,'x-project-id': projectId]
		return this
	}
	
	public UserService changePasswordWithEncryptedPwd(String currentPassword, String newPassword) {
		def body = [
			"currentPassword": CryptoUtil.decode(CryptoUtil.getDefault(currentPassword)),
			"newPassword": CryptoUtil.decode(CryptoUtil.getDefault(newPassword))
				]
		initRequestObject().setBearerAuthorizationHeader().update(body, changePasswordUrl)
		return this
	}
}
