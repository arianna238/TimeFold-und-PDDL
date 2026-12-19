public class Kurs {

    private String name;
    private int nachfrage; //Aufgabe 3C
    private int gebuhr; //Aufgabe 3D

    public Kurs(){
    }
    public Kurs(String name,int nachfrage,int gebuhr){
        this.name = name;
        this.nachfrage = nachfrage; //Aufgabe 3C
        this.gebuhr = gebuhr; //Aufgabe 3D
    }

    public String getName() {

        return name;
    }
    public int  getNachfrage() {
        return nachfrage;  //Aufgabe 3C
    }
    public int getGebuhr() { return gebuhr; //Aufgabe 3D
    }
    @Override
    public String toString() {
        return name;
    }

}
