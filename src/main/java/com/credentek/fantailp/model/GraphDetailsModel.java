package com.credentek.fantailp.model;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class GraphDetailsModel {
	
	private String requestDays;
	
	private String category;
	
	private List<Map<String,String>> errorDashBoard;
	
	private List<Map<String,String>> ftdDashBoard;
	
	private List<Map<String,String>> ftsOrFtaDashBoard;
	
	private String requestMonth;
	
	private String requestDate;

	public String getRequestDays() {
		return requestDays;
	}

	public void setRequestDays(String requestDays) {
		this.requestDays = requestDays;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public List<Map<String, String>> getErrorDashBoard() {
		return errorDashBoard;
	}

	public void setErrorDashBoard(List<Map<String, String>> errorDashBoard) {
		this.errorDashBoard = errorDashBoard;
	}

	public List<Map<String, String>> getFtdDashBoard() {
		return ftdDashBoard;
	}

	public void setFtdDashBoard(List<Map<String, String>> ftdDashBoard) {
		this.ftdDashBoard = ftdDashBoard;
	}

	public List<Map<String, String>> getFtsOrFtaDashBoard() {
		return ftsOrFtaDashBoard;
	}

	public void setFtsOrFtaDashBoard(List<Map<String, String>> ftsOrFtaDashBoard) {
		this.ftsOrFtaDashBoard = ftsOrFtaDashBoard;
	}

	public String getRequestMonth() {
		return requestMonth;
	}

	public void setRequestMonth(String requestMonth) {
		this.requestMonth = requestMonth;
	}

	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

}
