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

        VhsPlan problem = generateDemoData();

        Solver<VhsPlan> solver = solverFactory.buildSolver();
        VhsPlan solution = solver.solve(problem);

        printTimetable(solution);
    }

    private static VhsPlan generateDemoData() {
        Kurs edv01 = new Kurs("EDV_01", 123, 20); //Aufgabe 3C, 3E
        Kurs edv02 = new Kurs("EDV_02", 50, 30); //Aufgabe 3C, 3E
        Kurs webdesign = new Kurs("Webdesign", 84, 25); //Aufgabe 3C, 3E
        Kurs malerei = new Kurs("Painting", 105, 30); //Aufgabe 3C, 3E
        Kurs tonformen = new Kurs("Sound Forms", 39, 50); //Aufgabe 3C, 3E

        List<Lehrer> lehrerListe = List.of(
                new Lehrer("Ms Ahorn", List.of(edv01, edv02)),
                new Lehrer("Mr Eiche", List.of(edv02, webdesign)),
                new Lehrer("Ms Birke", List.of(webdesign, malerei)),
                new Lehrer("Mr Kiefer", List.of(malerei, tonformen))
        );

        List<Raum> raumListe = List.of(
                new Raum("Room01", 10), //Aufgabe 3D
                new Raum("Room02", 12), //Aufgabe 3D
                new Raum("Room03", 8), //Aufgabe 3D
                new Raum("Room04", 5) //Aufgabe 3D
        );

        List<Zeitslot> zeitslotListe = List.of(
                new Zeitslot(DayOfWeek.MONDAY, "morning"),
                new Zeitslot(DayOfWeek.MONDAY, "afternoon"),
                new Zeitslot(DayOfWeek.TUESDAY, "morning"),
                new Zeitslot(DayOfWeek.TUESDAY, "afternoon"),
                new Zeitslot(DayOfWeek.WEDNESDAY, "morning"),
                new Zeitslot(DayOfWeek.WEDNESDAY, "afternoon"),
                new Zeitslot(DayOfWeek.THURSDAY, "morning"),
                new Zeitslot(DayOfWeek.THURSDAY, "afternoon"),
                new Zeitslot(DayOfWeek.FRIDAY, "morning"),
                new Zeitslot(DayOfWeek.FRIDAY, "afternoon")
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

    private static void printTimetable(VhsPlan plan) {
        System.out.println("Score: " + plan.getScore());
        System.out.println();

        for (Zeitslot zeitslot : plan.getZeitslotListe()) {
            System.out.println(zeitslot + ":");
            boolean frei = true;

            for (KursTermin kursTermin : plan.getKursTerminListe()) {
                if (kursTermin.getZeitslot() == zeitslot) {
                    System.out.println("  " + kursTermin.getKurs()
                            + " | " + kursTermin.getLehrer()
                            + " | " + kursTermin.getRaum());
                    frei = false;
                }
            }

            if (frei) {
                System.out.println("  free");
            }

            System.out.println();
        }
    }
}