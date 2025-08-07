package katalon.fw.lib

import java.awt.Toolkit
import java.awt.datatransfer.DataFlavor

import org.apache.commons.lang3.SystemUtils

import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

public class BaseCMDPrompt <T> {
	Process proc
	List<Process> procs = []
	List<String> commands = []
	String fullLog = ''

	public T sleep(long timeOut) {
		Thread.sleep(timeOut * 1000)
		return this
	}

	public T switchToProcess(int index) {
		proc = procs[index - 1]
		return this
	}

	public T getFullLogs() {
		BufferedReader stdInput = new BufferedReader(new
				InputStreamReader(proc.getInputStream()))

		BufferedReader stdError = new BufferedReader(new
				InputStreamReader(proc.getErrorStream()))

		// Read the output from the command
		String s = ''
		fullLog = ''
		while ((s = stdInput.readLine()) != null) {
			fullLog = fullLog + s + System.lineSeparator()
		}
		// Read any errors from the attempted command
		while ((s = stdError.readLine()) != null) {
			fullLog = fullLog + s + System.lineSeparator()
		}

		return this
	}

	public T printLogs() {
		KeywordUtil.logInfo(fullLog)
		return this
	}

	public T verifyLogContains(String expected) {
		KeywordUtil.logInfo("Actual: ${fullLog}")
		KeywordUtil.logInfo("Expected: ${expected}")
		WS.verifyEqual(fullLog.contains(expected), true)
		return this
	}

	public T verifyLogNotContains(String expected) {
		KeywordUtil.logInfo("Actual: ${fullLog}")
		KeywordUtil.logInfo("Expected: ${expected}")
		WS.verifyEqual(!fullLog.contains(expected), true)
		return this
	}

	public void executeCommand(String[] commands) {
		KeywordUtil.logInfo(commands[2])

		proc = Runtime.getRuntime().exec(commands)
		procs.add(proc)
		this.commands = []
	}

	public void executeWindowsCommand(String command) {
		executeCommand((String[]) ["cmd", "/c", command])
	}

	public void executeLinuxMacOSCommand(String command) {
		executeCommand((String[]) ["bash", "-c", command])
	}

	public T executeCommand() {
		if (SystemUtils.IS_OS_WINDOWS) {
			executeWindowsCommand(commands.join(' && '))
		} else {
			executeLinuxMacOSCommand(commands.join('; '))
		}
		return this
	}

	public T close() {
		proc.destroy()
		return this
	}

	public T closeAll() {
		procs.each { it?.destroy() }
		return this
	}

	public T open() {
		return this
	}

	public T startInputCommand() {
		return this
	}

	public T pasteFromClipboard() {
		commands.add((String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor))
		return this
	}

	public T input(String command) {
		commands.add(command)
		return this
	}

	public T cd(String location) {
		commands.add("cd ${location}")
		return this
	}

	public T createFolder(String folderName) {
		commands.add("mkdir ${folderName}")
		return this
	}

	public T moveFile(String fileName, String destination) {
		if (SystemUtils.IS_OS_WINDOWS) {
			commands.add("move ${fileName} ${destination}")
		} else {
			commands.add("mv ${fileName} ${destination}")
		}
		return this
	}

	public T removeFolder(String directory) {
		if (SystemUtils.IS_OS_WINDOWS) {
			commands.add("rmdir /Q /s ${directory}")
		} else {
			commands.add("rm -r ${directory}")
		}
		return this
	}

	public T unzip(String fileName) {
		if (SystemUtils.IS_OS_WINDOWS) {
			commands.add("tar -xf ${fileName}")
		} else {
			commands.add("unzip ${fileName}")
		}
		return this
	}
}
