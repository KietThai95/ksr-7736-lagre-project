package external.models

import java.time.ZoneOffset
import java.time.ZonedDateTime

public class ReleaseFields {
	String name
	String project
	String description
	String releaseDate
	boolean archived
	boolean overdue
	boolean released

	public ReleaseFields(String name, String projectKey, String description, String releaseDate, boolean released = true) {
		this.name = name
		this.project = projectKey
		this.description = description
		this.releaseDate = ZonedDateTime.parse(releaseDate).withZoneSameInstant(ZoneOffset.UTC).toString()
		this.released = released
		this.archived = false
		this.overdue = false
	}

	public ReleaseFields(String name, String projectKey, String description, boolean archived = false, boolean overdue = false) {
		this.name = name
		this.project = projectKey
		this.description = description
		this.releaseDate = ZonedDateTime.now().withZoneSameInstant(ZoneOffset.UTC).toString()
		this.released = false
		this.archived = archived
		this.overdue = overdue
	}
}
