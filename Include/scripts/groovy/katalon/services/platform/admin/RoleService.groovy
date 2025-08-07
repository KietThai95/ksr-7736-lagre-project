
package katalon.services.platform.admin

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BaseService
import internal.GlobalVariable


public class RoleService extends BaseService<RoleService> {

	private String roleUrl = "${GlobalVariable.apiUrl}/v1/roles";
	private String userRolesUrl = "${GlobalVariable.platformUrl}v2/admin/user-roles"

	public RoleService verifyBuiltInRole() {

		List<String> scopeList = ["ACCOUNT", "PROJECT"]
		List<Object> roles = parseResponseBodyToJsonObject().data;
		for(Object item : roles) {
			if(item.type.equals("BUILTIN")) {
				WebUI.verifyEqual(scopeList.contains(item.scope), true)
			}
		}
		return this
	}

	public RoleService addNewRole(String payload) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.create(payload, roleUrl, null, 201)
		return this
	}

	public RoleService deleteRole(String roleId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.delete("${roleUrl}/${roleId}")
		return this
	}

	public RoleService getRole(Object bodySearch) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.getWithQuery(roleUrl, null, bodySearch)
		return this
	}
	
	public RoleService updateProjectRole(String accountId, String projectId, String role, String userId) {
		def payload = """{
							"accountId": $accountId,
							"projectId": $projectId,
							"roleSlug": "$role",
							"userId": $userId
							}
						"""
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeader("x-account-id", accountId)
				.create(payload, userRolesUrl, null, 201)
		return this
	}
	
}
