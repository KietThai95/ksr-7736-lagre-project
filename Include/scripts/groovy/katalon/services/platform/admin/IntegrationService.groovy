package katalon.services.platform.admin

import internal.GlobalVariable
import katalon.fw.lib.BaseService

	
public class IntegrationService extends BaseService<AccountService> {
	String almHost = GlobalVariable.katalonApiUrl + "/v2/alm"
	String connectionUrl = almHost + "/connections"
	
	public updateADOConnection(String connectionId, String accountId, String name, String description = "", String PAT = "") {
		String url = connectionUrl + "/$connectionId"
		def payload = """{
							"name": "$name",
							"password": "$PAT",
							"description": "$description"
							}
						"""
		initRequestObject()
					.setBearerAuthorizationHeader()
					.setHeader("x-account-id", accountId)
					.update(payload, url)
		return this		
	}
	
	public disconnectADO(String connectionId, String accountId) {
		String url = connectionUrl + "/$connectionId/disconnect"
		initRequestObject()
						.setBearerAuthorizationHeader()
						.setHeader("x-account-id", accountId)
						.create(null, url)
		return this
	}
}
