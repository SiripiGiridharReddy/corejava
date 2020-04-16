import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerializationEx implements Serializable {
	int eid;
	String ename;

	SerializationEx(int eid, String ename) {
		this.eid = eid;
		this.ename = ename;
	}

	public static void main(String[] args) throws Exception {
		SerializationEx e = new SerializationEx(111, "ratan");
		// serialization [write the object to file]
		FileOutputStream fos = new FileOutputStream("xxxx.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(e);
		System.out.println("serialization completed");
		// deserialization [read object form text file]
		FileInputStream fis = new FileInputStream("xxxx.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		SerializationEx e1 = (SerializationEx) ois.readObject();// returns
																// Object
		System.out.println(e1.eid + "----" + e1.ename);
		System.out.println("de serialization completed");
	}
}
