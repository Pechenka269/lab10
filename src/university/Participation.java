package university;

public class Participation {
    private ResearchAssociate associate;
    private Project project;
    private int hours;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getAssociate() { return associate; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }
}
