package com.compositionAggregation;

public class AggregationExample {

	int empId;    
	String empName;    
	Address empAddress;

	public AggregationExample(int empId, String empName, Address empAddress) {
		this.empId = empId;
		this.empName = empName;
		this.empAddress = empAddress;
	}    

	// create display() method for showing data  
	void display(){    
		System.out.println("Employee Id: "+empId);  
		System.out.println("Employee Name: "+empName);    
		System.out.println("Address: "+empAddress.street+""+empAddress.city+" "+empAddress.state+" "+empAddress.zip+" "+empAddress.country);    
	}    
	// main() method start  
	public static void main(String[] args) {   
		// create objects of Address class  
		Address add1 = new Address("15205 North Kierland Blvd. Suite 100","Scottsdale","AZ", "85254", "America");    
		Address add2 = new Address("2829 Ala Kalanikaumaka, Kukui'ula Village", "Koloa","HI", "96756", "America");    

		// create object of AggregationExample by passing value to the constructor  
		AggregationExample employee1 = new AggregationExample(001, "Lucy", add1);    
		AggregationExample employee2 = new AggregationExample(002, "Paul", add2);    
		// show data to the users  
		employee1.display();    
		employee2.display();    

	}
}