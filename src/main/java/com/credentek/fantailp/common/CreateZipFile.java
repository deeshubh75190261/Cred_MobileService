package com.credentek.fantailp.common;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.nio.file.Files;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CreateZipFile {

	protected static Logger log = LogManager.getLogger(CreateZipFile.class);

	public static byte[] createZipFile(String folderPath) throws IOException {
		log.info("Inside ConvertZIP: createZipFile");
		// Get the path to the folder to be zipped
		Path folderPath1 = Paths.get(folderPath);

		// Create a new ByteArrayOutputStream to hold the zipped folder contents
		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		// Create a new ZipOutputStream to write the folder contents to the
		// ByteArrayOutputStream
		try (ZipOutputStream zos = new ZipOutputStream(baos)) {
			// Recursively add all files in the folder to the zip file
			Files.walk(folderPath1).filter(path -> !Files.isDirectory(path)).forEach(path -> {
				ZipEntry entry = new ZipEntry(folderPath1.getFileName().toString());
				try {
					zos.putNextEntry(entry);
					zos.write(Files.readAllBytes(path));
					zos.closeEntry();
					
					// Write the zip content to a file on the local machine
		            String destinationPath = Paths.get("/home/credentek/ZipFile/", folderPath1.getFileName().toString()).toString();
		            try (FileOutputStream fos = new FileOutputStream(destinationPath)) {
		                fos.write(baos.toByteArray());
		            }
					
					
				} catch (IOException e) {
					log.info("Error in createZipFile:", e);
				} catch (Throwable e) {
					log.info("Error :", e);
				}
			});
		}
		
		return baos.toByteArray();
	}

}
