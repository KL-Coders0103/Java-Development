package compareObjects;

import java.util.ArrayList;
import java.util.Collections;

public class Test2 {
	public static void main(String[] args) {
		ArrayList<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(11, "Lovesh"));
		list.add(new Employee(18, "Bhavesh"));
		list.add(new  Employee(25, "Aditya"));
		
		Collections.sort(list, new IdComparator());
		System.out.println(list);
		
		Collections.sort(list, new NameComparator());
		System.out.println(list);
	}

}
