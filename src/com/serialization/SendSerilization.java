package com.serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SendSerilization {
	public static void main(String[] args) throws IOException {
		Dog d=new Dog();
		FileOutputStream file = new FileOutputStream("C:\\Users\\giribabu.siripireddy\\git\\corejava\\src\\com\\serialization\\dog.src");
		ObjectOutputStream obj=new ObjectOutputStream(file);
		obj.writeObject(d);
		obj.close();
		System.out.println("success");
	}
}
