package com.immutable;

/**
 * @author Giridhar
 *
 */

public final class Address {
	private final int hsNo;
	private String village;

	public Address(int hsNo, String village) {
		super();
		this.hsNo = hsNo;
		this.village = village;
	}

	public int getHsNo() {
		return hsNo;
	}

	public String getVillage() {
		return village;
	}

}
