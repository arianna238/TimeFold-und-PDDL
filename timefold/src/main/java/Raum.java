public class Raum {

    private String name;
    private int kapazitaet; //Aufgabe 3D

    public Raum() {
    }

    public Raum(String name, int kapazitaet) {
        this.name = name;
        this.kapazitaet = kapazitaet; //Aufgabe 3D
    }

    public String getName() {
        return name;
    }

    public int getKapazitaet() {
        return kapazitaet; //Aufgabe 3D
    }

    @Override
    public String toString() {
        return name;
    }
}