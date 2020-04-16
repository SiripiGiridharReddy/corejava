package com.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.common.Employee;

class EmpIdComparator implements Comparator<EmpComparatorExample> {
	@Override
	public int compare(EmpComparatorExample o1, EmpComparatorExample o2) {
		EmpComparatorExample EmpComp1 = (EmpComparatorExample) o1;
		EmpComparatorExample EmpComp2 = (EmpComparatorExample) o2;
		if (EmpComp1.empId == EmpComp2.empId)
			return 0;
		else if (EmpComp1.empId > EmpComp2.empId)
			return 1;
		else
			return -1;
	}
}
 class EmpNameComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		Employee empName=(Employee)o1;
		Employee empName2=(Employee)o2;
		return empName.getEmpName().compareTo(empName2.getEmpName());
	}

}


public class EmpComparatorExample {
	int empId;
	String empName;

	public EmpComparatorExample(int empId, String empName) {
		this.empId = empId;
		this.empName = empName;
	}

	public static void main(String[] args) {

		EmpComparatorExample e1 = new EmpComparatorExample(1542, "giri");
		EmpComparatorExample e3 = new EmpComparatorExample(6565, "giri");
		EmpComparatorExample e4 = new EmpComparatorExample(12, "giri");
		EmpComparatorExample e2 = new EmpComparatorExample(1, "gikhkri");
		List<EmpComparatorExample> list = new ArrayList<EmpComparatorExample>();
		list.add(e1);
		list.add(e2);
		list.add(e3);
		list.add(e4);
		Collections.sort(list, new EmpIdComparator());
//		Collections.sort(list, new EmpNameComparator());
		for(EmpComparatorExample lists:list)
		{
			System.out.println(lists.empId+" "+lists.empName);
		}
		
	}
}
