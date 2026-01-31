package com.credentek.fantailp.common;

public class Files {

	private String fileName;
	private String fileContent;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileContent() {
		return fileContent;
	}

	public void setFileContent(String fileContent) {
		this.fileContent = fileContent;
	}

	@Override
	public String toString() {
		return "Files [fileName=" + fileName + ", fileContent=" + fileContent + "]";
	}

}
