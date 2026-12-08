package collectionFramework;

public class HashTableDemo {

	public static void main(String[] args) {
		int[] table = new int[10];
		int[] keys = {120,121,105,142,206};
		
		for(int key:keys) {
			int index = key % 10;
			table[index] = key;
		}
		
		for(int i=0; i<table.length; i++) System.out.println("index "+i+":"+table[i]);
	}

}
