import java.time.DayOfWeek;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ai.timefold.solver.core.api.solver.Solver;
import ai.timefold.solver.core.api.solver.SolverFactory;
import ai.timefold.solver.core.config.solver.SolverConfig;
public class Mensa {
    public static void main(String[] args) {
        SolverFactory<MensaPlan> solverFactory = SolverFactory.create(new SolverConfig()
                .withSolutionClass(MensaPlan.class)
                .withEntityClasses(TagesGericht.class)
                .withConstraintProviderClass(Contraints.class)
                .withTerminationSpentLimit(Duration.ofSeconds(5)));

        MensaPlan problem = generateDemoData();

        Solver<MensaPlan> solver = solverFactory.buildSolver();
        MensaPlan solution = solver.solve(problem);

        printTimetable(solution);
    }

    private static MensaPlan generateDemoData() {

        List<Gericht> gerichtListe = erstelleGerichte();

        List<TagesGericht> tagesGerichtListe = new ArrayList<>();
        int id = 1;

        for (int tag = 1; tag <= 30; tag++) {
            tagesGerichtListe.add(new TagesGericht(id++, tag, "Menue 1"));
            tagesGerichtListe.add(new TagesGericht(id++, tag, "Menue 2"));
        }

        return new MensaPlan(gerichtListe, tagesGerichtListe);
    }

    private static List<Gericht> erstelleGerichte() {
        return List.of(
                new Gericht(1, "Pasta mit Haehnchen und Spinat in Sahnesauce", "Pasta", "Haehnchen", List.of("Spinat"), List.of("Sahnesauce"), false, "beliebt"),
                new Gericht(2, "Bratreis mit Schwein, Brokkoli und Pfeffersauce", "Reis", "Schwein", List.of("Brokkoli"), List.of("Pfeffersauce"), false, "begehrt"),
                new Gericht(3, "Tofu-Zucchini Curry im Reisrand", "Reis", "Tofu", List.of("Zucchini"), List.of(), true, "neutral"),
                new Gericht(4, "Ofenkartoffel mit Sour Cream", "Kartoffeln", "kein", List.of(), List.of("Sour Cream"), true, "unbeliebt"),
                new Gericht(5, "Pasta mit Pilzen in Sahnesauce", "Pasta", "kein", List.of("Pilze"), List.of("Sahnesauce"), true, "unbeliebt"),
                new Gericht(6, "Reisbowl mit Tofu, Spinat und Sour Cream", "Reis", "Tofu", List.of("Spinat"), List.of("Sour Cream"), true, "unbeliebt"),
                new Gericht(7, "Pasta mit Zucchini, Tomaten und Pfeffersauce", "Pasta", "kein", List.of("Zucchini", "Tomate"), List.of("Pfeffersauce"), true, "neutral"),
                new Gericht(8, "Gefuellte Kartoffel mit Haehnchen, Zwiebeln und Sahnesauce", "Kartoffeln", "Haehnchen", List.of("Zwiebeln"), List.of("Sahnesauce"), false, "neutral"),
                new Gericht(9, "Reispfanne mit Brokkoli, Bohnen und Tomatensauce", "Reis", "kein", List.of("Brokkoli", "Bohnen"), List.of("Tomatensauce"), true, "beliebt"),
                new Gericht(10, "Kartoffelauflauf mexikanisch mit Schwein, Bohnen, Tomatensauce und Sour Cream", "Kartoffeln", "Schwein", List.of("Bohnen"), List.of("Tomatensauce", "Sour Cream"), false, "unbeliebt"),
                new Gericht(11, "Bratkartoffeln mit Fisch, Spinatbeilage und Pfeffersauce", "Kartoffeln", "Fisch", List.of("Spinat"), List.of("Pfeffersauce"), false, "neutral"),
                new Gericht(12, "Reispfanne mit Tofu, Pilzen und Brokkoli an Tomatensauce", "Reis", "Tofu", List.of("Pilze", "Brokkoli"), List.of("Tomatensauce"), true, "begehrt"),
                new Gericht(13, "Pasta mit Bohnen, Zwiebeln und Pfeffersauce", "Pasta", "kein", List.of("Bohnen", "Zwiebeln"), List.of("Pfeffersauce"), true, "neutral"),
                new Gericht(14, "Nudelauflauf mit Haehnchen, Tomaten und Tomatensauce", "Pasta", "Haehnchen", List.of("Tomate"), List.of("Tomatensauce"), false, "beliebt"),
                new Gericht(15, "Reispfanne mit Schwein, Zucchini und Pfeffersauce", "Reis", "Schwein", List.of("Zucchini"), List.of("Pfeffersauce"), false, "beliebt"),
                new Gericht(16, "Kartoffelsuppe mit Zwiebeln und Fleischersatzeinlage", "Kartoffeln", "Fleischersatz", List.of("Zwiebeln"), List.of(), true, "unbeliebt"),
                new Gericht(17, "Bohneneintopf mit Zucchini und Tomaten mit Reiseinlage", "Reis", "kein", List.of("Bohnen", "Zucchini", "Tomate"), List.of(), true, "begehrt"),
                new Gericht(18, "Pilzpfanne Stroganoff Art mit Pasta und Sahnesauce", "Pasta", "kein", List.of("Pilze"), List.of("Sahnesauce"), true, "neutral"),
                new Gericht(19, "Haehnchen Stroganoff Art mit Pilzen, Pasta und Sahnesauce", "Pasta", "Haehnchen", List.of("Pilze"), List.of("Sahnesauce"), false, "neutral"),
                new Gericht(20, "Reispfanne mit Haehnchen, Brokkoli und Pfeffersauce", "Reis", "Haehnchen", List.of("Brokkoli"), List.of("Pfeffersauce"), false, "beliebt"),
                new Gericht(21, "Kartoffelreibekuchen mit Zucchini und Zwiebeln", "Kartoffeln", "kein", List.of("Zucchini", "Zwiebeln"), List.of(), true, "beliebt"),
                new Gericht(22, "Tomatiger Fischeintopf mit Tomaten und Bohnen", "kein", "Fisch", List.of("Tomate", "Bohnen"), List.of(), false, "unbeliebt"),
                new Gericht(23, "Curryeintopf mit Tofu, Spinat und Brokkoli", "kein", "Tofu", List.of("Spinat", "Brokkoli"), List.of(), true, "neutral"),
                new Gericht(24, "Bohnenchili mit Tomaten, Zucchini und Reisbeilage", "Reis", "kein", List.of("Bohnen", "Tomate", "Zucchini"), List.of(), true, "beliebt"),
                new Gericht(25, "Kartoffelpfanne mit Brokkoli und Pfeffersauce", "Kartoffeln", "kein", List.of("Brokkoli"), List.of("Pfeffersauce"), true, "beliebt"),
                new Gericht(26, "Pasta Primavera mit Zucchini, Tomaten, Zwiebeln und Sahnesauce", "Pasta", "kein", List.of("Zucchini", "Tomate", "Zwiebeln"), List.of("Sahnesauce"), true, "begehrt"),
                new Gericht(27, "Haehncheneintopf mit Bohnen, Tomaten und Nudeleinlage", "Pasta", "Haehnchen", List.of("Bohnen", "Tomate"), List.of(), false, "unbeliebt"),
                new Gericht(28, "Pilzrisotto mit Fleischersatz", "Reis", "Fleischersatz", List.of("Pilze"), List.of(), true, "neutral"),
                new Gericht(29, "Kartoffelauflauf mit Spinat und Sour Cream", "Kartoffeln", "kein", List.of("Spinat"), List.of("Sour Cream"), true, "unbeliebt"),
                new Gericht(30, "Schweineschnitzel mit Bratkartoffeln und Pfeffersauce", "Kartoffeln", "Schwein", List.of(), List.of("Pfeffersauce"), false, "neutral"),
                new Gericht(31, "Gebratener Tofu mit Pilzen auf Nudeln mit Sahnesauce", "Pasta", "Tofu", List.of("Pilze"), List.of("Sahnesauce"), true, "neutral"));

    }

    private static void printTimetable(MensaPlan plan) {
        System.out.println("Score: " + plan.getScore());
        System.out.println();


        for (int tag = 1; tag <= 30; tag++) {
            System.out.println("Tag " + tag + ":");

            for (TagesGericht tagesGericht : plan.getTagesGerichtListe()) {
                if (tagesGericht.getTag() == tag) {
                    System.out.println("  " + tagesGericht.getMenu()
                            + ": " + tagesGericht.getGericht());
                }
            }

            System.out.println();
        }
    }
}
