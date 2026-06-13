public class Raum {

    private String name;
    private int kapazitaet;

    public Raum() {
    }

    public Raum(String name, int kapazitaet) {
        this.name = name;
        this.kapazitaet = kapazitaet;
    }

    public String getName() {
        return name;
    }

    public int getKapazitaet() {
        return kapazitaet;
    }

    @Override
    public String toString() {
        return name;
    }
}