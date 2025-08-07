package external.models

import java.time.ZoneOffset
import java.time.ZonedDateTime

public class SprintFields {
	String name
	Number originBoardId
	String goal
	String startDate
	String endDate

	public SprintFields(String name, Number boardId) {
		this.name = name
		this.originBoardId = boardId
		this.goal = "${name} goal"
		this.startDate = ZonedDateTime.now().withZoneSameInstant(ZoneOffset.UTC).toString()
		this.endDate = ZonedDateTime.now().plusDays(14).withZoneSameInstant(ZoneOffset.UTC).toString()
	}

	public SprintFields(String name, Number boardId, String startDate, String endDate) {
		this.name = name
		this.originBoardId = boardId
		this.goal = "${name} goal"
		this.startDate = ZonedDateTime.parse(startDate).withZoneSameInstant(ZoneOffset.UTC).toString()
		this.endDate = ZonedDateTime.parse(endDate).withZoneSameInstant(ZoneOffset.UTC).toString()
	}
}
