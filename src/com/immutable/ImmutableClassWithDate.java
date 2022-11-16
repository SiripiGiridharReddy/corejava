package com.immutable;

import java.util.Date;

public final class ImmutableClassWithDate {

	private final Integer immutableField1;

	private final String immutableField2;


	private final Date mutableField;


	private ImmutableClassWithDate(Integer immutableField1, String immutableField2, Date mutableField) {
		this.immutableField1 = immutableField1;
		this.immutableField2 = immutableField2;
		 this.mutableField = new Date(mutableField.getTime());
	}


	public Integer getImmutableField1() {
		return immutableField1;
	}


	public String getImmutableField2() {
		return immutableField2;
	}


	public Date getMutableField() {
		return mutableField;
	}

	public static void main(String[] args) {

		ImmutableClassWithDate im=new ImmutableClassWithDate(12, "giri", new Date());
		System.out.println(im.immutableField2+im.immutableField1+im.mutableField);
		tryingtoModifiy(im.getImmutableField1(),im.getImmutableField2(),im.getMutableField());
		System.out.println(im.immutableField2+im.immutableField1+im.mutableField);
	}

	private static void tryingtoModifiy(Integer integer, String string, Date date) {

		integer=122;
		string="welcome";
		date.setDate(23);
	}	
}
