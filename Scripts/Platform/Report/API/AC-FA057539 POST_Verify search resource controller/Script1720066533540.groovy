import internal.GlobalVariable
import katalon.fw.lib.Credential
import katalon.fw.lib.Page
import katalon.services.common.LoginService
import katalon.services.common.SearchService
import katalon.services.common.UserService
import katalon.services.platform.reports.DashboardService

Credential user = Page.nav(Credential)
	.getCredentials()
	.withRole(role)
	.inProject("Report Analytics")
	.getFirst()
	
'User login to Platform'
Page.nav(LoginService)
	.loginWithEncryptedPwd(user.email, user.pwd)
	.getToken()

def projects = Page.nav(UserService).getMe().parseResponseBodyToJsonObject().projects;
accountUUID = projects.find { it.id == user.projectId.toInteger() }.team.organization.accountUUID

if(!token) {
	token = GlobalVariable.encodedToken
}

if (filterType in ["Execution", "Execution1" ]) {
	
def bodyExecution = [
    "from": "${filterType}",
    "where": [
        "and": [
            [
                "fieldName": "Project.id",
                "operator": "=",
                "value": user.projectId
            ],
            [
                "fieldName": "startTime",
                "operator": ">=",
                "value": "2024-01-26T00:00:00.000+07:00"
            ],
            [
                "fieldName": "startTime",
                "operator": "<",
                "value": "2024-07-03T00:00:00.000+07:00"
            ]
        ]
    ],
    "limit": 10,
    "page": 0,
    "sorts": [
        [
            "fieldName": "order",
            "order": "desc"
        ]
    ]
]

Page.nav(SearchService).initRequestObject()
				.setUrl("${GlobalVariable.apiUrl}/v2/ra/web/search")
				.setBearerAuthorizationHeader(token)
				.setAcceptHeader("application/json, text/plain, */*")
				.setJsonContentTypeHeader()
				.setHeader("x-account-id", accountUUID)
				.setHeader("x-project-id", user.projectId)
				.setPayLoad(bodyExecution)
				.sendPostRequest()
				.verifyStatusCode(status.toInteger())


if(status.toInteger() == 200) {
	Page.nav(SearchService).verifyPropertyValue("items[0].projectId", user.projectId)
							  .verifyResponseBodyContentContainsProperties(["items","totalPages","currentPage","totalRecords"])
	} 

else {
	Page.nav(SearchService).verifyResponseBodyContentContainsProperties(errorMessage)
	}

}

else {

'Verify API with filter type = UserTeam'

def bodyUserTeam = [
		    "from": "${filterType}",
		    "where": [
		        "and": [
		            [
		                "fieldName": "Team.id",
		                "operator": "=",
		                "value": user.teamId
		            ]
		        ]
		    ],
		    "limit": 100,
		    "page": 0,
		    "sorts": [
		        [
		            "fieldName": "User.email",
		            "order": "asc"
		        ]
		    ]
	]
	
Page.nav(SearchService).initRequestObject()
	.setUrl("${GlobalVariable.apiUrl}/v2/ra/web/search")
	.setBearerAuthorizationHeader(token)
	.setAcceptHeader("application/json, text/plain, */*")
	.setJsonContentTypeHeader()
	.setHeader("x-account-id", accountUUID)
	.setHeader("x-project-id", user.projectId)
	.setPayLoad(bodyUserTeam)
	.sendPostRequest()
	.verifyStatusCode(status.toInteger())

if(status.toInteger() == 200) {
		Page.nav(SearchService).verifyResponseBodyContentContainsProperties(["items","totalPages","currentPage","totalRecords"])
	}
	 
else {
		Page.nav(SearchService).verifyResponseBodyContentContainsProperties(errorMessage)
	}
}