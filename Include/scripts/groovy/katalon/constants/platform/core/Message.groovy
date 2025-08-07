package katalon.constants.platform.core

public class Message {
	
	//Common message
	public static final EMPTY_FIELD = "Please fill out this field"
	
	// Executions message
	public static final TEST_RUN_STARTED_SUCCESS = "Test run started successfully." // by click Instant run in Schedule list
	public static final TEST_RUN_CREATED_SUCCESS = "Test Run is created successfully." // by click Run now in Schedule detail
	public static final TEST_RUN_CANCELED_SUCCESS = "Cancel test run successfully." // by click Cancel in Schedule detail
	public static final INVALID_SCHEDULE_STARTDATE = "Please select a date earlier than the end date." // by input start date lower than end date

	//Test module message
	public static final ADD_MANUAL_TC_TO_AUTO_SUITE = "Manual test case cannot be added to Automated test suite." // by adding Manual test case to Automation Test Suite

	//Assets Module
	public static final LARGER_FILE = 'File is larger than 14 MB.'
	public static final UNQUALIFIED_IMAGE = 'unqualified image(s) not available to upload.'
}
