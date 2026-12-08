package collectionFramework;

import java.util.HashMap;
import java.util.Map;

public class MapMethods {

	public static void main(String[] args) {
		Map<Integer, String> student = new HashMap<Integer, String>();
		student.put(11,"Lovesh");
		student.put(12, "Bhavesh");
		student.put(14, "Sahil");
		
		System.out.println(student);
		
		student.merge(13, "Aditya", (oldval, newVal) -> oldval + ", "+newVal);
		
		System.out.println(student);
		
		System.out.println(student.size());
	}

}
