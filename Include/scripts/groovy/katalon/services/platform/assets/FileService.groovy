package katalon.services.platform.assets

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class FileService extends BaseService<FileService> {
	def uploadUrl = { id -> GlobalVariable.publicDomainUrl + "/v2/te/to/api/v1/files/upload-url?objectName=elementCheckpoint.png&contentType=image%2Fpng&projectId=${id}&from-react-s3=true" }

	public FileService getFilePath(String projectId) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.get(uploadUrl(projectId))
		return this
	}

	public FileService uploadFileFromUrl(String uploadUrl, String filePath) {
		initRequestObject()
				.setUrl(uploadUrl)
				.withFileBodyContent(filePath)
				.sendPutRequest()
		return this
	}
}
