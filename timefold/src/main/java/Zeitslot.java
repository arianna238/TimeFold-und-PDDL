import java.time.DayOfWeek;

public class Zeitslot {
    private DayOfWeek tag;
    private String tageszeit;

    public Zeitslot(){
    }

    public Zeitslot(DayOfWeek tag, String tageszeit){
        this.tag = tag;
        this.tageszeit = tageszeit;
    }
    public DayOfWeek getTag() {
        return tag;
    }
    public String getTageszeit() {
        return tageszeit;
    }
    @Override
    public String toString() {
        return tag + " " +  tageszeit;
    }
}
