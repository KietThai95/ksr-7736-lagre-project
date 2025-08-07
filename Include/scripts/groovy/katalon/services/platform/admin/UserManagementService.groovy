package katalon.services.platform.admin

import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.testdata.TestData

import internal.GlobalVariable
import katalon.fw.lib.BaseService



public class UserManagementService extends BaseService<UserManagementService> {

	private String orgUserUrl = "${GlobalVariable.apiUrl}/v2/organization-users"

	public List<String> getInvalidEmails(){
		TestData testData = findTestData("Platform/Admin/Invalid Emails")
		int rowNumbers = testData.getRowNumbers()
		List<String> invalidEmails = []
		(1..rowNumbers).each({ rowNumber -> invalidEmails.add(testData.getValue('Invalid Emails', rowNumber))})
		return invalidEmails
	}
	
	public UserManagementService changeOrg(String accountId, String orgId, String userId) {
		def payload = """{
							"accountId": $accountId,
							"organizationId": $orgId,
							"userId": $userId
							}
						"""
		
		initRequestObject().setBearerAuthorizationHeader()
							.setHeader("x-account-id", accountId)
							.setHeader("x-organization-id", orgId)
							.updateWithoutStatusCheck(payload, orgUserUrl)
		return this
	}
}
