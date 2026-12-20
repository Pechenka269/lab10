package university;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private int id;
    private String name;
    private float hours; // часов в неделю
    private List<Lecturer> lecturers = new ArrayList<>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public float getHours() { return hours; }
    public List<Lecturer> getLecturers() { return lecturers; }

    public void addLecturer(Lecturer lecturer) {
        if (!lecturers.contains(lecturer)) {
            lecturers.add(lecturer);
            lecturer.teach(this);
        }
    }

    @Override
    public String toString() { return "Курс #" + id + " «" + name + "», " + hours + " ч/нед"; }
}
