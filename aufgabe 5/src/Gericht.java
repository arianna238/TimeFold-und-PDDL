import java.util.List;

public class Gericht {

    private int nummer;
    private String name;
    private String kohlenhydrat;
    private String protein;
    private List<String> gemuse;
    private List<String> sauce;
    private boolean vegetarisch;
    private String beliebtheit;

    public Gericht(){}

    public Gericht(int nummer,String name, String kohlenhydrat,String protein,List<String> gemuse,List<String> sauce,
                   boolean vegetarisch,String beliebtheit){
        this.nummer=nummer;
        this.name=name;
        this.kohlenhydrat=kohlenhydrat;
        this.protein=protein;
        this.gemuse=gemuse;
        this.sauce=sauce;
        this.vegetarisch=vegetarisch;
        this.beliebtheit = beliebtheit;
    }

    public int getNummer() {
        return nummer;
    }
    public String getName() {
        return name;
    }
    public String getKohlenhydrat() {
        return kohlenhydrat;
    }
    public String getProtein() {
        return protein;
    }
    public List<String> getGemuse() {
        return gemuse;
    }
    public List<String> getSauce() {
        return sauce;
    }
    public boolean getVegetarisch() {
        return vegetarisch;
    }
    public String getBeliebtheit(){
        return beliebtheit;
    }
    @Override
    public String toString() {
        return nummer + ". " + name;
    }
}
