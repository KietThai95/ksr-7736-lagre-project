package katalon.fw.lib

import java.awt.event.ItemEvent

import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.util.CryptoUtil

import internal.GlobalVariable

public class Credential {
	String userId
	String encryptedEmail
	String email
	String pwd
	String firstName
	String abbrName
	String accountId
	String accountName
	String customDomain
	String orgId
	String orgName
	String teamId
	String teamName
	String role
	String projectId
	String projectName
	Boolean testCloudLambdaTestEnvironment
	Boolean testCloudMobileNativeAppEnabled
	String numberOfParallels
	Boolean withoutActiveTunnel
	String forTestCases
	String systemRole
	String autId
	String clientCode
	String environmentId
	String apiKey
	String decryptedAPIKey
	String userGroupId
	String accountRole
	String projectRole
	String accountUUID
	String scope
	String grantType
	String clientId
	private List<Credential> filteredCredentials = []
	private List<Credential> onlyForSomeTestCasesCredentials = []

	public Credential() {
	}

	public Credential getCredentials() {
		TestData testData = GlobalVariable.credentialDataFile
		int rowNumbers = testData.getRowNumbers()
		List<Credential> credentials = []
		if (rowNumbers > 0) {
			(1..rowNumbers).each({ rowNumber ->
				credentials.add(new Credential().with {
					userId = testData.getValue('userId', rowNumber)
					encryptedEmail = testData.getValue('email', rowNumber)
					email = CryptoUtil.decode(CryptoUtil.getDefault(encryptedEmail))
					pwd = testData.getValue('pwd', rowNumber)
					firstName = testData.getValue('firstName', rowNumber)
					abbrName = testData.getValue('abbrName', rowNumber)
					accountId = testData.getValue('accountId', rowNumber)
					accountName = testData.getValue('accountName', rowNumber)
					customDomain = testData.getValue('customDomain', rowNumber)
					orgId = testData.getValue('orgId', rowNumber)
					orgName = testData.getValue('orgName', rowNumber)
					teamId = testData.getValue('teamId', rowNumber)
					teamName = testData.getValue('teamName', rowNumber)
					role = testData.getValue('role', rowNumber)
					projectId = testData.getValue('projectId', rowNumber)
					projectName = testData.getValue('projectName', rowNumber)
					testCloudLambdaTestEnvironment = testData.getValue('testCloudLambdaTestEnvironment', rowNumber).toBoolean()
					testCloudMobileNativeAppEnabled = testData.getValue('testCloudMobileNativeAppEnabled', rowNumber).toBoolean()
					numberOfParallels = testData.getValue('numberOfParallels', rowNumber)
					withoutActiveTunnel = testData.getValue('withoutActiveTunnel', rowNumber).toBoolean()
					forTestCases = testData.getValue('forTestCases', rowNumber)
					systemRole = testData.getValue('systemRole', rowNumber)
					autId = testData.getValue('autId', rowNumber)
					clientCode = testData.getValue('clientCode', rowNumber)
					environmentId = testData.getValue('environmentId', rowNumber)
					apiKey = testData.getValue('apiKey', rowNumber)
					decryptedAPIKey = CryptoUtil.decode(CryptoUtil.getDefault(apiKey))
					userGroupId = testData.getValue('userGroupId', rowNumber)
					accountRole = testData.getValue('accountRole', rowNumber)
					projectRole = testData.getValue('projectRole', rowNumber)
					accountUUID = testData.getValue('accountUUID', rowNumber)
					scope = testData.getValue('scope', rowNumber)
					grantType = testData.getValue('grant_type', rowNumber)
					clientId = testData.getValue('client_id', rowNumber)
					it
				})
			})
		}

		// Remove credentials that should only be used for certain test cases
		filteredCredentials = credentials.findAll {
			it.forTestCases.trim() == ''
		}

		// Put all credentials that are used for a specific test case in another array to use later if needed
		onlyForSomeTestCasesCredentials = credentials.findAll {
			it.forTestCases.trim() != ''
		}

		return this
	}

	/**
	 * This is used in case you want a credential that should be used by some specific test cases. Other test cases will not be able to access this credential.
	 * @return
	 */
	public Credential forThisTestCase() {
		String testCaseID = ((String) GlobalVariable.tcName).split('/').last().split(' ').first()

		filteredCredentials = onlyForSomeTestCasesCredentials.findAll {
			it.forTestCases.contains(testCaseID)
		}
		return this
	}

	public Credential withRole(String role) {
		filteredCredentials = filteredCredentials.findAll {
			it.role.toLowerCase() == role.toLowerCase()
		}
		return this
	}

	public Credential withEmailEqual(String expected) {
		if (!expected.isEmpty()) {
			filteredCredentials = filteredCredentials.findAll {
				it.email == expected
			}
		}
		return this
	}

	public Credential withFirstName(String firstName) {
		filteredCredentials = filteredCredentials.findAll {
			it.firstName.toLowerCase() == firstName.toLowerCase()
		}
		return this
	}

	public Credential inProject(String projectName) {
		if (!projectName.isEmpty()) {
			filteredCredentials = filteredCredentials.findAll {
				it.projectName == projectName
			}
		}
		return this
	}

	public Credential inAccount(String accountName) {
		filteredCredentials = filteredCredentials.findAll {
			it.accountName == accountName
		}
		return this
	}

	public Credential inOrg(String orgName) {
		if (!orgName.isEmpty()) {
			filteredCredentials = filteredCredentials.findAll {
				it.orgName == orgName
			}
		}
		return this
	}

	public Credential withTestCloudLambdaTestEnvironmentFlag(def enabled) {
		filteredCredentials = filteredCredentials.findAll {
			it.testCloudLambdaTestEnvironment == ((enabled instanceof String) ? enabled.toBoolean() : enabled)
		}
		return this
	}

	public Credential withoutActiveTunnel(def value) {
		filteredCredentials = filteredCredentials.findAll {
			it.withoutActiveTunnel == Boolean.parseBoolean(String.valueOf(value))
		}
		return this
	}

	public Credential withTestCloudMobileNativeAppEnabledFlag(def enabled) {
		filteredCredentials = filteredCredentials.findAll {
			it.testCloudMobileNativeAppEnabled == ((enabled instanceof String) ? enabled.toBoolean() : enabled)
		}
		return this
	}

	public Credential getFirst() {
		return filteredCredentials.first()
	}

	public Credential withSystemRole(String systemRole) {
		filteredCredentials = filteredCredentials.findAll {
			it.systemRole.toLowerCase() == systemRole.toLowerCase()
		}
		return this
	}

	public Credential getLast() {
		return filteredCredentials.last()
	}

	public Credential withUserGroupIdNotNull() {
		filteredCredentials = filteredCredentials.findAll {
			!it.userGroupId.isEmpty()
		}
		return this
	}

	public Credential withAccountRole(String accountRole) {
		filteredCredentials = filteredCredentials.findAll {
			it.accountRole.toLowerCase() == accountRole.toLowerCase()
		}
		return this
	}

	public Credential withProjectRole(String projectRole) {
		filteredCredentials = filteredCredentials.findAll {
			it.projectRole.toLowerCase() == projectRole.toLowerCase()
		}
		return this
	}

	public Credential withGrantType(String grantType) {
		filteredCredentials = filteredCredentials.findAll {
			it.grantType == grantType
		}
		return this
	}

	public Credential withScope(String scope) {
		filteredCredentials = filteredCredentials.findAll {
			it.scope == scope
		}
		return this
	}

	public Credential withClientId(String clientId) {
		filteredCredentials = filteredCredentials.findAll {
			it.clientId == clientId
		}
		return this
	}
}
