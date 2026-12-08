package compareObjects;

public class ComparableDemo implements Comparable<ComparableDemo>{
	
	int id;
	String name;
	
	public ComparableDemo(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int compareTo(ComparableDemo o) {
		return this.id - o.id;
	}
	
	

}
