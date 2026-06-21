import java.util.List;

import ai.timefold.solver.core.api.domain.solution.PlanningEntityCollectionProperty;
import ai.timefold.solver.core.api.domain.solution.PlanningScore;
import ai.timefold.solver.core.api.domain.solution.PlanningSolution;
import ai.timefold.solver.core.api.domain.solution.ProblemFactCollectionProperty;
import ai.timefold.solver.core.api.domain.valuerange.ValueRangeProvider;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;

@PlanningSolution
public class MensaPlan {

    @ValueRangeProvider
    @ProblemFactCollectionProperty
    private List<Gericht> listeGerichte;

    @PlanningEntityCollectionProperty
    private List<TagesGericht> tagesGerichtListe;

    @PlanningScore
    private HardSoftScore score;

    public MensaPlan() {
    }

    public MensaPlan(List<Gericht> listeGerichte, List<TagesGericht> tagesGerichtListe) {
        this.listeGerichte = listeGerichte;
        this.tagesGerichtListe = tagesGerichtListe;
    }

    public List<Gericht> getListeGerichte() {
        return listeGerichte;
    }

    public List<TagesGericht> getTagesGerichtListe() {
        return tagesGerichtListe;
    }

    public HardSoftScore getScore() {
        return score;
    }
    public void setScore(HardSoftScore score) {
        this.score = score;
    }
}