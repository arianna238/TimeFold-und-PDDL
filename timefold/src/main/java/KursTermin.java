import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;

@PlanningEntity
public class KursTermin {

    @PlanningId
    private Long id;
    private Kurs kurs;

    @PlanningVariable
    private Lehrer lehrer;

    @PlanningVariable
    private Zeitslot zeitslot;

    @PlanningVariable
    private Raum raum;

    public KursTermin(){}

    public KursTermin(Long id,Kurs kurs){
        this.id = id;
        this.kurs = kurs; //kein Setter weil es nicht geplant wird
    }

    public Kurs getKurs() {
        return kurs;
    }
    public Long getId() {
        return id;
    }
    public Lehrer getLehrer() {
        return lehrer;
    }
    public void setLehrer(Lehrer lehrer) {
        this.lehrer = lehrer;
    }
    public Zeitslot getZeitslot() {
        return zeitslot;
    }
    public void setZeitslot(Zeitslot zeitslot) {
        this.zeitslot = zeitslot;
    }
    public Raum getRaum() {
        return raum;
    }
    public void setRaum(Raum raum) {
        this.raum = raum;
    }
    @Override
    public String toString() {
        return kurs + "(" + id + ")";
    }

}
