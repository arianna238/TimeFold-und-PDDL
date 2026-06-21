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
                kostenMinimieren(constraintFactory),
                maximieren(constraintFactory)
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

    // Aufgabe 5B

    private Constraint kostenMinimieren(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .filter(g -> g.getGericht() != null)
                .penalize(HardSoftScore.ONE_SOFT,
                        g -> g.getGericht().berechneKosten())
                .asConstraint("Kosten minimieren");
    }

    //Aufgabe 5C

    private Constraint maximieren(ConstraintFactory factory) {
        return factory.forEach(TagesGericht.class)
                .filter(g -> g.getGericht() != null)
                .reward(HardSoftScore.ONE_SOFT,
                        g -> g.getGericht().berechneEinnahmen())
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

}
