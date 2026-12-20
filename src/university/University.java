package university;

import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties = new ArrayList<>();

    public University(String name) { this.name = name; }

    public String getName() { return name; }
    public List<Faculty> getFaculties() { return faculties; }

    // композиция: факультеты создаются самим университетом
    public Faculty addFaculty(String name) {
        Faculty f = new Faculty(name);
        faculties.add(f);
        return f;
    }

    public void printStructure() {
        System.out.println("Университет «" + name + "»");
        for (Faculty f : faculties) {
            System.out.println("  " + f + ", декан: " + (f.getDean() == null ? "не назначен" : f.getDean()));
            for (Institute i : f.getInstitutes()) {
                System.out.println("    " + i);
                for (ResearchAssociate a : i.getAssociates())
                    System.out.println("      - " + a.getInfo());
            }
        }
    }
}
