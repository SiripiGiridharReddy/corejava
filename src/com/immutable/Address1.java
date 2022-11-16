package com.immutable;

public class Address1 {

	String county,zip;

	
	public Address1(String county, String zip) {
		this.county = county;
		this.zip = zip;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}
	
}
