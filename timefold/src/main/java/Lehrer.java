import java.util.List;

public class Lehrer {

    private String name;
    private List<Kurs> kursen;

    public Lehrer(){}

    public Lehrer(String name, List<Kurs> kursen){
        this.name = name;
        this.kursen = kursen;
    }

    public String getName() {
        return name;
    }
    public List<Kurs> getKursen() {
        return kursen;
    }

    @Override
    public String toString() {
        return name;
    }
}
