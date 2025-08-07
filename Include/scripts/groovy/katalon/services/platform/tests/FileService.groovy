package katalon.services.platform.tests

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class FileService extends BaseService<FileService> {
	def uploadUrl = { id -> GlobalVariable.katalonApiUrl + "/v2/tm/files/upload-url?objectName=test-cases.csv&contentType=text%2Fcsv&projectId=${id}&from-react-s3=true" }

	public FileService getFilePath(String projectId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(uploadUrl(projectId))
		return this
	}

	public FileService uploadFileFromUrl(String url) {
		initRequestObject()
				.setContentLengthHeader("0")
				.update(null, url)
		return this
	}
}
