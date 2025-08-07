package katalon.services.platform.admin

import internal.GlobalVariable
import katalon.fw.lib.BaseService



public class AccountService extends BaseService<AccountService> {
	private String projectUrl = "${GlobalVariable.apiUrl}/v2/accounts"
	
	public AccountService updateAccount(String accountId, String accountName, String billingName, String billingEmail) {
		def payload = """{
							"id": $accountId,
							"name": "$accountName",
							"billingEmail": "$billingEmail",
							"billingName": "$billingName"
							}
						"""
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeader("x-account-id", accountId)
				.updateWithoutStatusCheck(payload, "${projectUrl}/$accountId")
		return this
	}
}
