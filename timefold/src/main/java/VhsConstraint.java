import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.*;

public class VhsConstraint implements ConstraintProvider {

    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[] {
                raumKonflikt(constraintFactory),
                lehrerKonflikt(constraintFactory),
                falscherLehrer(constraintFactory),
                zuVieleKurseProTag(constraintFactory),
               // grosseRaeumeNutzen(constraintFactory) wegen Aufgabe 3E auskommentiert,
                //           denn es ensteht ein Konflikt
                maximieren(constraintFactory)

        };
    }

    private Constraint raumKonflikt(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(KursTermin.class)
                .join(KursTermin.class,
                        Joiners.equal(KursTermin::getZeitslot),
                        Joiners.equal(KursTermin::getRaum),
                        Joiners.lessThan(KursTermin::getId)) //damit es sich nicht mit sich selber vergleich
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Raumkonflikt");
    }

    private Constraint lehrerKonflikt(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(KursTermin.class)
                .join(KursTermin.class,
                        Joiners.equal(KursTermin::getZeitslot),
                        Joiners.equal(KursTermin::getLehrer),
                        Joiners.lessThan(KursTermin::getId))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Lehrerkonflikt");
    }
    private Constraint falscherLehrer(ConstraintFactory constraintFactory) {
        return constraintFactory
                .forEach(KursTermin.class)
                .filter(kursTermin -> kursTermin.getLehrer() != null
                        && !kursTermin.getLehrer().getKursen().contains(kursTermin.getKurs()))
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Falscher Lehrer");
    }
    private Constraint zuVieleKurseProTag(ConstraintFactory factory) {
        return factory.forEach(KursTermin.class)
                // Alle Termine nach Lehrer und Tag gruppieren.
                // Danach wird gezählt, wie viele Termine dieser Lehrer an diesem Tag hat.
                .groupBy(
                        KursTermin::getLehrer,
                        k -> k.getZeitslot().getTag(),
                        ConstraintCollectors.count()
                )
                // Wenn ein Lehrer an einem Tag mehr als zwei Kurse hat, ist das verboten.
                .filter((lehrer, tag, anzahl) -> anzahl > 2)
                .penalize(HardSoftScore.ONE_HARD)
                .asConstraint("Zu viele Kurse pro Tag");
    }
    /* -----------Aufgabe 3D---------------
    private Constraint grosseRaeumeNutzen(ConstraintFactory factory) {
        return factory.forEach(KursTermin.class)
                // Nur Termine betrachten, bei denen schon ein Raum ausgewählt wurde.
                .filter(k -> k.getRaum() != null)
                // Größere Räume sind besser, weil dort mehr Teilnehmer Platz haben.
                // Deshalb gibt es Soft-Punkte für die Kapazität des Raums.
                .reward(HardSoftScore.ONE_SOFT, k -> k.getRaum().getKapazitaet())
                .asConstraint("Grosse Raeume nutzen");
    }*/
    //--------------------Aufgabe 3E--------------------
    private Constraint maximieren(ConstraintFactory factory) {
        return factory.forEach(KursTermin.class)
                .filter(k->k.getRaum() != null)
                .reward(HardSoftScore.ONE_SOFT,
                        k->Math.min(k.getKurs().getNachfrage(),k.getRaum().getKapazitaet())
                                * k.getKurs().getGebuhr())
                .asConstraint("Maximieren");
    }
}
