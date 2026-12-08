package collectionFramework;

import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) {
		TreeMap<Integer, String> t1 = new TreeMap<Integer, String>();
		t1.put(11, "Lovesh");
	    t1.put(12, "Bhavesh");
	    t1.put(13, "Sahil");
	    t1.put(14, "Aditya");
	    
	    System.out.println(t1);
	    
	    System.out.println(t1.firstKey());
	    System.out.println(t1.lastKey());
	    System.out.println(t1.higherKey(9));
	    System.out.println(t1.lowerKey(15));
	    System.out.println(t1.higherEntry(13));
        System.out.println(t1.lowerEntry(13));


	    System.out.println(t1.ceilingKey(10));
	    System.out.println(t1.floorKey(15));
	}

}
