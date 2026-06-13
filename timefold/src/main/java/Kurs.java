public class Kurs {

    private String name;
    private int nachfrage;

    public Kurs(){
    }
    public Kurs(String name,int nachfrage){
        this.name = name;
        this.nachfrage = nachfrage;
    }

    public String getName() {
        return name;
    }
    public int  getNachfrage() {
        return nachfrage;
    }
    @Override
    public String toString() {
        return name;
    }

}
