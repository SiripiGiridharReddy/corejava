package com.clonable;

public class StudentClone implements Cloneable {

	int sid;
	String sname;
	public StudentClone(int sid, String sname) {
		this.sid = sid;
		this.sname = sname;
	}
	
	
public int getSid() {
		return sid;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


public static void main(String[] args) throws CloneNotSupportedException {
	StudentClone st=new StudentClone(1, "giri");
	
	StudentClone clone = (StudentClone)st.clone();
	clone.setSid(200);
	System.out.println("cloned copy--"+clone.sid+"-"+clone.sname);
	//actual copy
	System.out.println("Actual copy--"+st.sid+"-"+st.sname);
}	
}
