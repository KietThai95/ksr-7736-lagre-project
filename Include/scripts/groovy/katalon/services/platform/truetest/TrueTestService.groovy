package katalon.services.platform.truetest

import internal.GlobalVariable
import katalon.fw.lib.BaseService



public class TrueTestService extends BaseService<TrueTestService> {
	static String testcaseGeneratorUrl = GlobalVariable.apiUrl + "/v2/e2etg/generator/test-case"
}
