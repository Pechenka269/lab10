public abstract class Employee {

	private int ssNo;
	private String name;
	private String email;
	private static int counter;

	public abstract String getInfo();

	public int getSsNo() {
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

	public static int getCounter() {
		return this.counter;
	}

}