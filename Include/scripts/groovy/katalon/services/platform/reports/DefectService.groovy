package katalon.services.platform.reports

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class DefectService extends BaseService<DefectService>{
	private String defectUrl = GlobalVariable.katalonApiUrl + "/v2/tm/defects/link"

	public DefectService removeDefectLink(long externalIssueId, long testResultId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setPayLoad(["externalIssueId": externalIssueId, "testResultId": testResultId])
				.setHeaders(GlobalVariable.requestHeader)
				.delete(defectUrl, null, 200)

		return this
	}
}