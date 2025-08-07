package katalon.services.platform.assets

import internal.GlobalVariable
import katalon.fw.lib.BaseService

public class BaseLineCollectionService extends BaseService<BaseLineCollectionService>{
	static String baseLineCollectionUrl = GlobalVariable.katalonApiUrl + "/v2/te/to/api/v1/baseline-collections"

	public BaseLineCollectionService create(Object body) {
		initRequestObject()
				.setBearerAuthorizationHeader()
				.setHeaders(GlobalVariable.requestHeader)
				.create(body, baseLineCollectionUrl)
		return this
	}
}
