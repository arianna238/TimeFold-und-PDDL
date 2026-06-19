import java.time.DayOfWeek;
import java.time.Duration;
import java.util.List;

import ai.timefold.solver.core.api.solver.Solver;
import ai.timefold.solver.core.api.solver.SolverFactory;
import ai.timefold.solver.core.config.solver.SolverConfig;

public class Vhs {

    public static void main(String[] args) {
        SolverFactory<VhsPlan> solverFactory = SolverFactory.create(new SolverConfig()
                .withSolutionClass(VhsPlan.class)
                .withEntityClasses(KursTermin.class)
                .withConstraintProviderClass(VhsConstraint.class)
                .withTerminationSpentLimit(Duration.ofSeconds(5)));

        VhsPlan problem = erstelleDemoDaten();

        Solver<VhsPlan> solver = solverFactory.buildSolver();
        VhsPlan loesung = solver.solve(problem);

        ausgeben(loesung);
    }

    private static VhsPlan erstelleDemoDaten() {
        Kurs edv01 = new Kurs("EDV_01",123,20); //Aufgabe 3C, 3E
        Kurs edv02 = new Kurs("EDV_02",50,30); //Aufgabe 3C, 3E
        Kurs webdesign = new Kurs("Webdesign",84,25); //Aufgabe 3C, 3E
        Kurs malerei = new Kurs("Malerei",105,30); //Aufgabe 3C, 3E
        Kurs tonformen = new Kurs("Tonformen",39,50); //Aufgabe 3C, 3E

        List<Lehrer> lehrerListe = List.of(
                new Lehrer("Frau Ahorn", List.of(edv01, edv02)),
                new Lehrer("Herr Eiche", List.of(edv02, webdesign)),
                new Lehrer("Frau Birke", List.of(webdesign, malerei)),
                new Lehrer("Herr Kiefer", List.of(malerei, tonformen))
        );

        List<Raum> raumListe = List.of(
                new Raum("Raum01",10), //Aufgabe 3D
                new Raum("Raum02",12), //Aufgabe 3D
                new Raum("Raum03",8), //Aufgabe 3D
                new Raum("Raum04",5) //Aufgabe 3D
        );

        List<Zeitslot> zeitslotListe = List.of(
                new Zeitslot(DayOfWeek.MONDAY, "Vormittag"),
                new Zeitslot(DayOfWeek.MONDAY, "Nachmittag"),
                new Zeitslot(DayOfWeek.TUESDAY, "Vormittag"),
                new Zeitslot(DayOfWeek.TUESDAY, "Nachmittag"),
                new Zeitslot(DayOfWeek.WEDNESDAY, "Vormittag"),
                new Zeitslot(DayOfWeek.WEDNESDAY, "Nachmittag"),
                new Zeitslot(DayOfWeek.THURSDAY, "Vormittag"),
                new Zeitslot(DayOfWeek.THURSDAY, "Nachmittag"),
                new Zeitslot(DayOfWeek.FRIDAY, "Vormittag"),
                new Zeitslot(DayOfWeek.FRIDAY, "Nachmittag")
        );

        List<KursTermin> kursTerminListe = List.of(
                new KursTermin(1L, edv01),
                new KursTermin(2L, edv02),
                new KursTermin(3L, webdesign),
                new KursTermin(4L, malerei),
                new KursTermin(5L, tonformen)
        );

        return new VhsPlan(lehrerListe, raumListe, zeitslotListe, kursTerminListe);
    }

    private static void ausgeben(VhsPlan plan) {
        System.out.println("Score: " + plan.getScore());
        System.out.println();

        for (KursTermin k : plan.getKursTerminListe()) {
            System.out.println(k.getKurs()
                    + " | Nachfrage: " +k.getKurs().getNachfrage() + "Interessierten"
                    + " | " + k.getLehrer()
                    + " | " + k.getZeitslot()
                    + " | " + k.getRaum());
        }
    }
}