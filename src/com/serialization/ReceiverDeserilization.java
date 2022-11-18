package com.serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ReceiverDeserilization {
public static void main(String[] args) throws IOException, ClassNotFoundException {
	
	FileInputStream fis=new FileInputStream("C:\\Users\\giribabu.siripireddy\\git\\corejava\\src\\com\\serialization\\dog.src");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Dog d=(Dog)ois.readObject();
	
	System.out.println(d.i+"----"+d.j+"--"+d.mail+"--"+d.name+d.sal);
			
}
}
