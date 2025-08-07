package katalon.utilities

import java.security.GeneralSecurityException

import com.google.api.client.auth.oauth2.Credential
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.JsonFactory
import com.google.api.client.json.gson.GsonFactory
import com.google.api.client.util.store.FileDataStoreFactory
import com.google.api.services.sheets.v4.Sheets
import com.google.api.services.sheets.v4.SheetsScopes
import com.google.api.services.sheets.v4.model.ValueRange
import com.kms.katalon.core.configuration.RunConfiguration

public class GSheetUtility {

	private static final String APPLICATION_NAME = "Katalon Google Sheets Integration"
	private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance()
	private static final String TOKENS_DIRECTORY_PATH = "tokens"

	private static final List<String> SCOPES = Collections.singletonList(SheetsScopes.SPREADSHEETS)
	private static final String CREDENTIALS_FILE_PATH =  "./gsheet_credentials.json"

	private static Credential getCredentials(final NetHttpTransport HTTP_TRANSPORT) throws IOException {
		File file = new File(CREDENTIALS_FILE_PATH)
		InputStream input = new FileInputStream(file)
		if (input == null) {
			throw new FileNotFoundException("Credential file not found: ${CREDENTIALS_FILE_PATH}")
		}
		GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(input))

		GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
				HTTP_TRANSPORT, JSON_FACTORY, clientSecrets, SCOPES)
				.setDataStoreFactory(new FileDataStoreFactory(new File(TOKENS_DIRECTORY_PATH)))
				.setAccessType("offline")
				.build()
		LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build()
		return new AuthorizationCodeInstalledApp(flow, receiver).authorize("user")
	}

	static Sheets getSheetsService() throws GeneralSecurityException, IOException {
		final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport()
		return new Sheets.Builder(HTTP_TRANSPORT, JSON_FACTORY, getCredentials(HTTP_TRANSPORT))
				.setApplicationName(APPLICATION_NAME)
				.build()
	}

	static void appendValuesByRow(String spreadsheetId, String range, Object... values) throws IOException, GeneralSecurityException {
		Sheets service = getSheetsService()

		List<List<Object>> valueList = values.collect { row -> [row] }

		ValueRange body = new ValueRange().setValues(valueList)
		service.spreadsheets().values()
				.append(spreadsheetId, range, body)
				.setValueInputOption("RAW")
				.execute()
	}

	static void appendValuesByColumn(String spreadsheetId, String range, Object... values) throws IOException, GeneralSecurityException {
		Sheets service = getSheetsService()

		List<List<Object>> valueList = [
			values.collect {
				it as Object
			}
		]

		ValueRange body = new ValueRange().setValues(valueList)
		service.spreadsheets().values()
				.append(spreadsheetId, range, body)
				.setValueInputOption("RAW")
				.execute()
	}
}
