package com.model;

import org.springframework.beans.factory.annotation.Value;

public class EducationDetails {
	@Value("2024")
	private int yearofpassout;
	@Value("GEC")
	private String collegename;
	@Value("CSE")
	private String stream;
	
	
	public int getYearofpassout() {
		return yearofpassout;
	}


	public void setYearofpassout(int yearofpassout) {
		this.yearofpassout = yearofpassout;
	}


	public String getCollegename() {
		return collegename;
	}


	public void setCollegename(String collegename) {
		this.collegename = collegename;
	}


	public String getStream() {
		return stream;
	}


	public void setStream(String stream) {
		this.stream = stream;
	}


	@Override
	public String toString() {
		return "EducationDetails [yearofpassout=" + yearofpassout + ", collegename=" + collegename + ", stream="
				+ stream + "]";
	}
	
	
	

}
