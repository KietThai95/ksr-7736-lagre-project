package katalon.services.common
import com.kms.katalon.core.testobject.UrlEncodedBodyParameter
import katalon.fw.lib.Credential
import com.kms.katalon.util.CryptoUtil
import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class LoginManualTestService extends BaseService<LoginManualTestService> {
	static String loginUrl = GlobalVariable.loginUrl + "/realms/katalon/protocol/openid-connect/token";

	public LoginManualTestService loginWithOpenId(String grantType, String email, String clientId, String scope, String encrypedPwd) {
		def payload = [
			new UrlEncodedBodyParameter("grant_type", grantType),
			new UrlEncodedBodyParameter("username", email),
			new UrlEncodedBodyParameter("client_id", clientId),
			new UrlEncodedBodyParameter("scope", scope),
			new UrlEncodedBodyParameter("password", CryptoUtil.decode(CryptoUtil.getDefault(encrypedPwd))),
		]
		initRequestObject().createFormUrlEncoded(payload, loginUrl)
	}

	public LoginManualTestService getToken () {
		String token = parseResponseBodyToJsonObject().access_token
		GlobalVariable.encodedToken = token
		return this
	}
}
