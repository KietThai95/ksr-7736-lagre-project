package katalon.pages.platform.common

import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import katalon.fw.lib.BasePage

public class PlatformTable extends BasePage<PlatformTable> {

	private String tableName
	private String table = "//div[@role='grid']"
	private String headers
	private int focusRowIndex
	private int columnIndex
	private String cell

	def header = { label -> xpath("${table}//div[@role='columnheader' and descendant::*[text()='${label}']]") }
	def badgeHeader = { label -> xpath("${table}//div[@role='columnheader']//span[text()='${label}']") }
	def gridCell = { columnIndex, rowIndex -> xpath("${table}//div[@role='rowgroup']/div[@role='row'][${rowIndex}]//div[@role='gridcell'][${columnIndex}]")}
	def emptyData = { return xpath("${table}/descendant::div[text()='There is no data to display']")}

	def PlatformTable targetTable(String tableName) {

		if (tableName.equalsIgnoreCase("main")) {
			this.table = table = "//div[@role='grid']"
		} else {
			this.tableName = tableName
			this.table = "//p[text()='${tableName}']//following::div[@role='grid'][1]"
		}

		return this
	}

	def PlatformTable verifyTableContainsHeaders(String... headers) {
		headers.each { headerLabel ->
			WebUI.verifyElementVisible(header(headerLabel))
		}
		return this
	}

	def PlatformTable verifyTableContainsBadgeHeaders(String... headers) {
		headers.each { headerLabel ->
			WebUI.verifyElementVisible(badgeHeader(headerLabel))
		}
		return this
	}

	private int getColumnIndexByHeader(String columnHeader) {
		return WebUI.getAttribute(header(columnHeader), 'aria-colindex').toInteger()
	}

	private int getRowIndexByCellData(String cellData) {
		def rows = WebUI.findWebElements(xpath("${table}//div[@role='rowgroup']/div[@role='row']"),30)
		rows.eachWithIndex { row, index ->
			if (row.getText().contains(cellData)) {
				return index
			}
		}
		return -1
	}

	private List<String> getListOfHeaders() {
		def headerElements = WebUI.findWebElements(xpath("${table}//div[@role='columnheader']"),30)
		List<String> columnHeaders = headerElements.collect { it.getText() }
		return columnHeaders
	}

	private String getCellData(int rowIndex = focusRowIndex, int columnIndex) {
		return WebUI.getText(gridCell(columnIndex, rowIndex))
	}

	def PlatformTable targetRow(int rowIndex) {
		this.focusRowIndex = rowIndex
		return this
	}

	def PlatformTable verifyCellContent(int rowIndex, int columnIndex, String expectedText) {
		String cellText = getCellData(rowIndex, columnIndex)
		WebUI.verifyMatch(cellText, expectedText, false)
		return this
	}

	def PlatformTable verifyCellContent(String header, String expectedText) {
		String cellText = getCellData(getColumnIndexByHeader(header)).replaceAll("\\r?\\n", "")
		WebUI.verifyMatch(cellText, expectedText, false)
		return this
	}
	
	def PlatformTable verifyCellContentMatch(String header, String expectedRegex) {
		String cellText = getCellData(getColumnIndexByHeader(header))
		WebUI.verifyMatch(cellText, expectedRegex, true)
		return this
	}
	
	def PlatformTable verifyCellContentNotMatch(String header, String expectedRegex) {
		String cellText = getCellData(getColumnIndexByHeader(header))
		WebUI.verifyNotMatch(cellText, expectedRegex, true)
		return this
	}

	def PlatformTable verifyCellSubItem(int rowIndex = focusRowIndex, String header, String path) {
		WebUI.verifyElementVisible(xpath("${table}//div[@role='rowgroup']/div[@role='row'][${rowIndex}]//div[@role='gridcell'][${getColumnIndexByHeader(header)}]//${path}"))
		return this
	}

	def PlatformTable verifyNoDataDisplay() {
		WebUI.verifyElementVisible(emptyData())
		return this
	}
}
