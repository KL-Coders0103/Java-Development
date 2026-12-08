package compareObjects;

import java.util.ArrayList;
import java.util.Collections;

public class Test {

	public static void main(String[] args) {
		ArrayList<ComparableDemo> list = new ArrayList<ComparableDemo>();
		list.add(new ComparableDemo(11, "Lovesh"));
		list.add(new ComparableDemo(18, "Bhavesh"));
		list.add(new  ComparableDemo(25, "Aditya"));
		
		Collections.sort(list);
		System.out.println(list);
	}

}
