import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.*;

public class Contraints implements ConstraintProvider {

    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[] {
                keingleichesGericht(constraintFactory),
                vegetarischesGericht(constraintFactory),
                anlicheZutaten(constraintFactory)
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
                        Joiners.equal(TagesGericht::getId))
                .penalize(HardSoftScore.ONE_HARD).asConstraint("Es soll mindestens ein vegetarisches Gericht geben");

    }

    private Constraint anlicheZutaten(ConstraintFactory factory) {
        return factory.forEach(Gericht.class).
    }


}
