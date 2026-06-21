import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.*;

public class Contraints implements ConstraintProvider {

    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[] {
                keingleichesGericht(constraintFactory),
                vegetarischesGericht(constraintFactory),
                nichtanlicheZutaten(constraintFactory),
                gleicheHauptkomponentenHintereinander(constraintFactory),
                kostenMinimieren(constraintFactory)
        };
    }

    private Constraint keingleichesGericht(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .join(TagesGericht.class,
                        Joiners.equal(TagesGericht::getGericht),
                        Joiners.equal(TagesGericht::getTag),
                        Joiners.lessThan(TagesGericht::getId))
                .penalize(HardSoftScore.ONE_HARD).asConstraint("Kein gleiches Gericht am selben Tag");
    }

    private Constraint vegetarischesGericht(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .join(TagesGericht.class,
                        Joiners.equal(TagesGericht::getTag),
                        Joiners.lessThan(TagesGericht::getId))
                .filter((a,b)-> a.getGericht() != null
                && b.getGericht() != null
                && !a.getGericht().getVegetarisch()
                && !b.getGericht().getVegetarisch())
                .penalize(HardSoftScore.ONE_HARD).asConstraint("Es soll mindestens ein vegetarisches Gericht geben");

    }

    private Constraint nichtanlicheZutaten(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .join(TagesGericht.class,
                      Joiners.equal(TagesGericht::getTag),
                        Joiners.lessThan(TagesGericht::getId))
                .filter((a,b)->a.getGericht() != null
                && b.getGericht() != null
                && !anlicheZutaten(a.getGericht(), b.getGericht()))
                .penalize(HardSoftScore.ONE_SOFT).asConstraint("Die Gerichte sollen änhliche Zutaten haben");
    }

    private Constraint gleicheHauptkomponentenHintereinander(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .join(TagesGericht.class,
                        Joiners.lessThan(TagesGericht::getId))
                .filter((a,b)->a.getGericht()!=null
                && b.getGericht()!= null
                && b.getTag()==(a.getTag()+1)
                && gleicheHaupkomponenten(a.getGericht(), b.getGericht()))
                .penalize(HardSoftScore.ONE_HARD).asConstraint("Keine änliche Hauptkomponenten hinterienander");
    }
    private Constraint kostenMinimieren(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .filter(t -> t.getGericht() != null)
                .penalize(HardSoftScore.ONE_SOFT,
                        t -> berechneKosten(t.getGericht()))
                .asConstraint("Kosten minimieren");
    }
    private Constraint einnahmenMaximieren(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .filter(t -> t.getGericht() != null)
                .reward(HardSoftScore.ONE_SOFT,
                        t -> berechneEinnahmen(t.getGericht()))
                .asConstraint("Einnahmen maximieren");
    }

    //----------Hilfsmethode---------------
    private boolean anlicheZutaten(Gericht a, Gericht b) {
        for (String gemuse: a.getGemuse()) {
            if (b.getGemuse().contains(gemuse)) {
                return true;
            }
        }
        if (a.getKohlenhydrat().equals(b.getKohlenhydrat())) {
            return true;
        }
        if (a.getProtein().equals(b.getProtein())) {
            return true;
        }
       for (String sauce : a.getSauce()){
           if (b.getSauce().contains(sauce)) {
               return true;
           }
       }
        return false;
    }

    private boolean gleicheHaupkomponenten(Gericht a, Gericht b) {
        if (a.getKohlenhydrat().equals(b.getKohlenhydrat()) && a.getProtein().equals(b.getProtein())) {
            return true;
        }
        return false;
    }

    private int berechneKosten(Gericht gericht) {
        int kosten = 0;
        // Kohlenhydrat kostet 20 Cent, wenn eins vorhanden ist
        if (!gericht.getKohlenhydrat().equals("kein")) {
            kosten += 20;
        }
        // Protein kostet 100 Cent, wenn eins vorhanden ist
        if (!gericht.getProtein().equals("kein")) {
            kosten += 100;
        }
        // Jedes Gemüse kostet 50 Cent
        kosten += gericht.getGemuse().size() * 50;
        // Jede Sauce kostet 5 Cent
        kosten += gericht.getSauce().size() * 5;
        return kosten;
    }

    private int berechneEinnahmen(Gericht gericht) {
        int kosten = berechneKosten(gericht);

        if (gericht.getBeliebtheit().equals("unbeliebt")) {
            return (int) (kosten * 1.5);
        }
        if (gericht.getBeliebtheit().equals("neutral")) {
            return (int) (kosten * 2.2);
        }
        if (gericht.getBeliebtheit().equals("beliebt")) {
            return (int) (kosten * 2.5);
        }
        if (gericht.getBeliebtheit().equals("begehrt")) {
            return kosten * 3;
        }

        return kosten;
    }

}
