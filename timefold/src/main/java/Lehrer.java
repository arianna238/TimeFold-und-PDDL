public class Lehrer {

    private String name;

    public Lehrer(){}

    public Lehrer(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString() {
        return name;
    }
}
