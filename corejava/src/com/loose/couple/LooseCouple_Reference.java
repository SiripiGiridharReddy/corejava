package com.loose.couple;
class Teacher{
	int techid;
	String techName;
}

class Student{
	int stid;
	String stName;
	Teacher teacher;
	public int getStid() {
		return stid;
	}
	public void setStid(int stid) {
		this.stid = stid;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
	public Teacher getTeacher() {
		return teacher;
	}
	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}
	
}
public class LooseCouple_Reference {
	static Teacher ts;
	public static void main(String[] args) {
		Student s=new Student();
		ts=new Teacher();
	Teacher ts=s.getTeacher();
	System.out.println(ts.hashCode());
	
	}

}
