package katalon.enums.platform.manualtest

public enum Environment {
	WIN("Windows", ["11", "10", "8.1", "8", "7", "Others"]),
	MAC("macOS", ["Sonoma","Ventura", "Monterey", "Big Sur", "Catalina", "Mojave"]),
	LINUX("Linux", ["Ubuntu", "Fedora", "Debian"]),
	ANDROID("Android", ["15", "14", "13", "12", "11", "10"]),
	IOS("iOS", ["15", "14", "13", "12", "11", "10"]),
	OTHERS("Others", []),
	CHROME("Chrome", ["130", "129", "128"]),
	FIREFOX("Firefox",  ["130", "129", "128"]),
	EDGE("Edge", ["127", "126", "125"]),
	SAFARI("Safari", ["18.0", "17.6"])

	String value
	List<String> versions

	Environment(String value, List<String> versions) {
		this.value = value
		this.versions = versions
	}

	public String getValue() {
		return value
	}

	public List<String> getVersions() {
		return versions
	}
}