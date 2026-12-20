package university;

public abstract class Employee {
    private static int counter = 0;

    private int ssNo;
    private String name;
    private String email;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public static int getCounter() { return counter; }
    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public abstract String getInfo();

    @Override
    public String toString() { return name + " <" + email + ">"; }
}
