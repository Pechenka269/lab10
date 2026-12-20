package university;

import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> associates = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ResearchAssociate> getAssociates() { return associates; }

    public void addAssociate(ResearchAssociate a) {
        if (!associates.contains(a)) {
            associates.add(a);
            a.joinInstitute(this);
        }
    }

    @Override
    public String toString() { return "Кафедра «" + name + "», " + address; }
}
