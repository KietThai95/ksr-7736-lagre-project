package katalon.models.platform.executions

import com.kms.katalon.core.util.KeywordUtil

import katalon.enums.platform.executions.AgentType

public class Configurations {
	String os
	String osVersion
	String browser
	String browserVersion
	String browserType
	Boolean headless
	String agentName
	String agentType
	Boolean isAgentActive
	Object metadata

	public Configurations(String os = "windows", String browserType = "chrome", String browserVersion = "132", Boolean isHeadless = false) {
		this.os = os.toLowerCase()
		this.osVersion = ""
		this.browserType = browserType.toUpperCase()
		this.browserVersion = browserVersion
		this.browser = browserType.toLowerCase()
		this.headless = isHeadless
		this.agentType = AgentType.TEST_CLOUD_AGENT.toString()
		this.metadata = [
			"browserVersionType": "stable"
		]
	}

	public Configurations(String os, String browserType, String browserVersion, String agentType, String agentName = "", Boolean isLocalAgent = false, Object metadata = null) {
		def lstOfAgent = AgentType.values()
		if(!lstOfAgent.contains(agentType)) {
			KeywordUtil.markFailedAndStop("Agent type $agentType is not in [${lstOfAgent.toString()}]")
		}
		this.os = os.toLowerCase()
		this.browser = browserType.toLowerCase()
		this.browserVersion = browserVersion
		this.browserType = browserType.toUpperCase()
		this.agentType = agentType
		if(!agentName.equals("")) {
			this.agentName = agentName
			this.isAgentActive = isLocalAgent
		}
		this.metadata = metadata
	}
}
