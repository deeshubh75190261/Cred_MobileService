package com.credentek.fantailp.commonagentservice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.commonagentdao.FileTransferDao;
import com.credentek.fantailp.model.CommonRequestModel;

@Service
public class DownloadPackageServiceImpl implements DownloadPackageService {

	protected Logger log = LogManager.getLogger(DownloadPackageServiceImpl.class);

	@Autowired
	private FileTransferDao fileTransferDao;

	@Autowired
	private HttpServletResponse httpServletResponse;

	@Override
	public byte[] downloadPackage(CommonRequestModel commonRequestModel) {
		log.info("Inside DownloadPackageServiceImpl's downloadPackage: ");
		byte[] byteArray = new byte[0];
		if (commonRequestModel != null) {
			String newVersion = commonRequestModel.getNewVersion();
			String apFlag = commonRequestModel.getApFlag();
			String fetchDownloadDetails = fileTransferDao.fetchDownloadDetails(newVersion, apFlag);

			File fileToDownload = null;
			String selFileName = "";
			long contentLength = 0;
			String folderName = "";
			String slashChar = null;
			long range = 0;

			try {
				if (!"".equals(fetchDownloadDetails) && fetchDownloadDetails.contains("~")) {
					String[] fetchDownloadDetailsArray = fetchDownloadDetails.split("~");
					if (!fetchDownloadDetailsArray[0].equalsIgnoreCase("null")) {
						contentLength = Long.parseLong(fetchDownloadDetailsArray[0]);
					}
					if (fetchDownloadDetailsArray[1] != null) {
						selFileName = fetchDownloadDetailsArray[1];
					}
					if (fetchDownloadDetailsArray[2] != null) {
						folderName = fetchDownloadDetailsArray[2];
					}
					log.info("fileName=" + selFileName + ", path=" + folderName);
					String os = System.getProperty("os.name").toUpperCase();
					if (os.contains("WINDOW")) {
						slashChar = "\\";
					} else {
						slashChar = "/";
					}
					fileToDownload = new File(folderName + slashChar + selFileName);
					FileInputStream fileInputStream = new FileInputStream(fileToDownload);
					contentLength = fileToDownload.length();
					if (range > contentLength) {
						log.warn("Starting point of file is greater than actual file size");
					} else {
						ServletOutputStream servletOutputStream = httpServletResponse.getOutputStream();
						byteArray = new byte[409600];
						if (range > 0) {
							fileInputStream.skip(range);
						}
						int readBytes = 0;
						while ((readBytes = fileInputStream.read(byteArray, 0, 409600)) != -1) {
							servletOutputStream.write(byteArray, 0, readBytes);
						}
						fileInputStream.close();
						servletOutputStream.flush();
					}
				}
			} catch (FileNotFoundException e) {
				log.info("Exception : Inside DownloadPackageServiceImpl's downloadPackage: ", e);
			} catch (IOException e) {
				log.info("Exception : Inside DownloadPackageServiceImpl's downloadPackage: ", e);
			} catch (Exception ex) {
				log.info("Exception : Inside DownloadPackageServiceImpl's downloadPackage: ", ex);
			}
		}
		return byteArray;
	}

}
