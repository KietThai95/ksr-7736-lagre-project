package katalon.utilities

import java.nio.charset.StandardCharsets
import java.nio.file.Paths

import org.apache.commons.io.FileUtils

import com.kms.katalon.core.configuration.RunConfiguration

public class FileUtility {
	String path;

	public FileUtility(String path) {
		this.path = path;
	}

	private static String readFile(String path) {
		try {
			return FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	private static Map<String, List<String>> readCSVFile(String path, String separator) {
		try {
			def csvFile = new File(path)
			def lines = csvFile.readLines()
			def columnData = [:].withDefault { [] }

			if (lines.size() > 1) {
				def headers = lines[0].split(separator, -1).collect { it.trim() }
				lines[1..-1].each { line ->
					def values = line.split(separator, -1).collect { it.trim() }
					headers.eachWithIndex { h, i ->
						columnData[h] << (i < values.size() ? values[i] : '')
					}
				}
			}
			return columnData
		} catch (Exception e) {
			e.printStackTrace()
			return null
		}
	}

	public static String getAbsolutePath(String partialFilePath) {
		return new File(RunConfiguration.getProjectDir() + '/' + partialFilePath).getCanonicalPath()
	}

	public static String getDownloadLocationPath() {
		return System.getProperty("user.home") + "${File.separator}Downloads${File.separator}"
	}

	public static String getReportPath() {
		return Paths.get(System.getProperty('user.dir'), 'Reports').toString() + File.separatorChar
	}
}
