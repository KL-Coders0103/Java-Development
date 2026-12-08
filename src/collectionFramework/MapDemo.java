package collectionFramework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapDemo {

	public static void main(String[] args) {
		Map<Integer, String> student = new HashMap<Integer, String>();
		student.put(11,"Lovesh");
		student.put(12, "Bhavesh");
		student.put(13, "Sahil");
		
		System.out.println(student);
		
		Set s1 = student.entrySet();
		System.out.println(s1);
		
		//Iterator
		
		Iterator i = s1.iterator();
		while(i.hasNext()) {
//			System.out.println(i.next());
			
			Map.Entry<Integer, String> map = (Entry<Integer, String>)i.next();
			System.out.println(map.getKey()+" "+map.getValue());
		}
		
		
		// for
		for(Map.Entry<Integer, String> map : student.entrySet()) System.out.println(map.getKey()+" "+map.getValue());
		
	}

}
