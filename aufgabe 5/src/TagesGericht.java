import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.lookup.PlanningId;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;

@PlanningEntity
public class TagesGericht {
    @PlanningId
    private int id;
    private String tag;
    private String menu;

    @PlanningVariable
    private Gericht gericht;

    public TagesGericht(){}

    public TagesGericht(int id, String tag, String menu, String gericht) {
        this.id = id;
        this.tag = tag;
        this.menu = menu;
    }
    public int getId() {
        return id;
    }
    public String getTag() {
        return tag;
    }
    public String getMenu() {
        return menu;
    }
    public Gericht getGericht() {
        return gericht;
    }
    public void setGericht(Gericht gericht) {
        this.gericht = gericht;
    }
    @Override
    public String toString() {
        return "Tag " + tag + " " + menu + ": " + gericht;
    }
}
