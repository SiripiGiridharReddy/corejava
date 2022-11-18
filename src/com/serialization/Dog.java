package com.serialization;

import java.io.Serializable;

public class Dog implements Serializable {

	//we are providing serialversion to sender--so receiver will give exact wht ever having sender
	private static final long serialVersionUID = 6529685098267757690L;

	int i = 10;
	int j = 20;
	transient String mail = "sgiri2230";
	transient static String name = "Giri";
	int sal = 20000;

}
