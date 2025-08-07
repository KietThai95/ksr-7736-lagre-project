package katalon.models.platform.executions

public class Scheduler {
	Boolean repeatEnable
	String startTime
	String endTime
	int interval
	String intervalUnit
	String timeZone
	Object days

	public Scheduler(String startTime) {
		this.repeatEnable = false
		this.startTime = startTime
		this.endTime = ""
		this.interval = 0
		this.intervalUnit = "DAY"
		this.days = []
		this.timeZone = "Asia/Saigon"
	}
}
