import java.util.List;

import ai.timefold.solver.core.api.domain.solution.PlanningEntityCollectionProperty;
import ai.timefold.solver.core.api.domain.solution.PlanningScore;
import ai.timefold.solver.core.api.domain.solution.PlanningSolution;
import ai.timefold.solver.core.api.domain.solution.ProblemFactCollectionProperty;
import ai.timefold.solver.core.api.domain.valuerange.ValueRangeProvider;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
@PlanningSolution
public class VhsPlan {

    @ValueRangeProvider
    @ProblemFactCollectionProperty
    private List<Lehrer> lehrerListe;

    @ValueRangeProvider
    @ProblemFactCollectionProperty
    private List<Raum> raumListe;

    @ValueRangeProvider
    @ProblemFactCollectionProperty
    private List<Zeitslot> zeitslotListe;

    @PlanningEntityCollectionProperty
    private List<KursTermin> kursTerminListe;

    @PlanningScore
    private HardSoftScore score;

    public VhsPlan() {
    }

    public VhsPlan(List<Lehrer> lehrerListe,
                   List<Raum> raumListe,
                   List<Zeitslot> zeitslotListe,
                   List<KursTermin> kursTerminListe) {
        this.lehrerListe = lehrerListe;
        this.raumListe = raumListe;
        this.zeitslotListe = zeitslotListe;
        this.kursTerminListe = kursTerminListe;
    }

    public List<Lehrer> getLehrerListe() {
        return lehrerListe;
    }

    public List<Raum> getRaumListe() {
        return raumListe;
    }

    public List<Zeitslot> getZeitslotListe() {
        return zeitslotListe;
    }

    public List<KursTermin> getKursTerminListe() {
        return kursTerminListe;
    }

    public HardSoftScore getScore() {
        return score;
    }
}
