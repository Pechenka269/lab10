package university;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public List<Course> getCourses() { return courses; }

    public void teach(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addLecturer(this);
        }
    }

    @Override
    public String getInfo() {
        return "Преподаватель: " + this + " (SSN " + getSsNo() + "), область: " + getFieldOfStudy();
    }
}
