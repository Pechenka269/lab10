package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private LocalDate start;
    private LocalDate end;
    private List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() { return name; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
    public List<Participation> getParticipations() { return participations; }

    public void addParticipation(Participation p) {
        if (!participations.contains(p)) participations.add(p);
    }

    @Override
    public String toString() { return "Проект «" + name + "» (" + start + " — " + end + ")"; }
}
