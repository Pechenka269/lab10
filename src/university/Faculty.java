package university;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) { this.name = name; }

    public String getName() { return name; }
    public Employee getDean() { return dean; }
    public List<Institute> getInstitutes() { return institutes; }

    // композиция: кафедры создаются самим факультетом
    public Institute addInstitute(String name, String address) {
        Institute i = new Institute(name, address);
        institutes.add(i);
        return i;
    }

    public void assignDean(Employee dean) { this.dean = dean; }

    @Override
    public String toString() { return "Факультет «" + name + "»"; }
}
