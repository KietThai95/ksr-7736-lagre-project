package katalon.services.common

import com.kms.katalon.util.CryptoUtil

import internal.GlobalVariable
import katalon.fw.lib.BaseService
import katalon.models.platform.manualtest.Account

public class LoginService extends BaseService<LoginService> {
	static String loginUrl = GlobalVariable.apiUrl + "/v1/auth/login";
	private String to3Url = "https://to3-devtools.vercel.app/api/login"

	public LoginService loginWithEncryptedPwd(String email, String encrypedPwd) {
		initRequestObject().create(new Account(email: email, password: CryptoUtil.decode(CryptoUtil.getDefault(encrypedPwd))), loginUrl)
		return this
	}

	public LoginService loginWithEncryptedPwd(String email, String encrypedPwd, String accountId) {
		def body = [
			"url": GlobalVariable.publicDomainUrl,
			"email": email,
			"password": CryptoUtil.decode(CryptoUtil.getDefault(encrypedPwd)),
			"account": "${accountId}_true"
		]
		initRequestObject().create(body, to3Url)
		return this
	}

	public LoginService getToken () {
		String token = parseResponseBodyToJsonObject().data.jwt
		GlobalVariable.encodedToken = token
		return this
	}

	public LoginService getAccessToken() {
		String token = parseResponseBodyToJsonObject().token.access_token
		GlobalVariable.encodedToken = token
		return this
	}

	public String getUserId () {
		return parseResponseBodyToJsonObject().data.user.id
	}
}
