package katalon.utilities

import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream

public class ZipUtility {
	public static void unzip(File zipFile) {
		File destDir = zipFile.parentFile

		zipFile.withInputStream { fis ->
			new ZipInputStream(fis).withCloseable { zis ->
				ZipEntry entry
				byte[] buffer = new byte[1024]

				while ((entry = zis.nextEntry) != null) {
					File outFile = new File(destDir, entry.name)

					// Zip Slip Protection
					String destPath = destDir.canonicalPath
					String outPath = outFile.canonicalPath
					if (!outPath.startsWith(destPath + File.separator)) {
						throw new IOException("Illegal zip entry: ${entry.name}")
					}
					if (entry.isDirectory()) {
						outFile.mkdirs()
					} else {
						outFile.parentFile.mkdirs()
						outFile.withOutputStream { fos ->
							int len
							while ((len = zis.read(buffer)) > 0) {
								fos.write(buffer, 0, len)
							}
						}
					}
					zis.closeEntry()
				}
			}
		}
	}
}
