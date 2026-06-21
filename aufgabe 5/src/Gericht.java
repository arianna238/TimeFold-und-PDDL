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

    //----Hilfsmethoden-------

    //Aufgabe 5B

    public int berechneKosten() {
        int kosten = 0;

        if (!kohlenhydrat.equals("kein")) {
            kosten += 20;
        }

        if (!protein.equals("kein")) {
            kosten += 100;
        }

        kosten += gemuse.size() * 50;
        kosten += sauce.size() * 5;

        return kosten;
    }

    //Aufgabe 5C

    public int berechneEinnahmen() {
        int kosten = berechneKosten();

        if (beliebtheit.equals("unbeliebt")) {
            return (int) (kosten * 1.5);
        }
        if (beliebtheit.equals("neutral")) {
            return (int) (kosten * 2.2);
        }
        if (beliebtheit.equals("beliebt")) {
            return (int) (kosten * 2.5);
        }
        if (beliebtheit.equals("begehrt")) {
            return kosten * 3;
        }

        return kosten;
    }
}
