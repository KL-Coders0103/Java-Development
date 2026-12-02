package collectionFramework;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		Map<Integer, String> student = new LinkedHashMap<Integer, String>();
		student.put(11,"Lovesh");
		student.put(12, "Bhavesh");
		student.put(13, "Sahil");
		student.put(null, null);
		student.put(15, null);
		
		System.out.println(student);
		
		System.out.println(	student.entrySet());
		System.out.println(student.get(11));
		System.out.println(student.isEmpty());
		System.out.println(student.containsKey(44));
		System.out.println(student.containsValue("kjhgf"));
		
		student.remove(11);
		System.out.println("after remove: "+ student);
		System.out.println(student.getOrDefault(1091,"STudnet not found"));
		
		student.putIfAbsent(16, "reshma");
		System.out.println("after put: "+ student);
		
		student.replace(12, "Bhavesh","neeta");
		System.out.println(student);
		
		
		//for Method
		student.forEach((k,v)->{
			System.out.println(k+" "+v);
		});
		
		System.out.println("Keyset: "+ student.keySet());
		System.out.println("Value: "+ student.values());
	}

}
