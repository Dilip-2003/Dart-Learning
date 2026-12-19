import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Chapter14Verify {
    static class Temperature {
        private double kelvin;
        Temperature(double kelvin) { setKelvin(kelvin); }
        public final void setKelvin(double kelvin) {
            if (Double.isNaN(kelvin) || kelvin < 0.0) throw new IllegalArgumentException("Below absolute zero");
            this.kelvin = kelvin;
        }
        public double getKelvin() { return kelvin; }
    }

    static class StudentReport {
        private final int[] scores;
        private final List<String> tags;
        StudentReport(int[] scores, List<String> tags) {
            this.scores = Arrays.copyOf(scores, scores.length);
            this.tags = List.copyOf(tags); // unmodifiable immutable copy (Java 10+)
        }
        public int[] getScores() { return Arrays.copyOf(scores, scores.length); }
        public List<String> getTags() { return Collections.unmodifiableList(tags); }
    }

    record ScoreCard(String name, int[] scores) {
        ScoreCard {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Blank name");
            scores = Arrays.copyOf(scores, scores.length); // defensive copy in compact ctor
        }
        @Override public int[] scores() { return Arrays.copyOf(scores, scores.length); }
    }

    public static void main(String[] args) {
        Temperature t = new Temperature(300.0);
        System.out.println("kelvin=" + t.getKelvin());

        int[] raw = {90, 95};
        List<String> tagList = new ArrayList<>(List.of("Java"));
        StudentReport rep = new StudentReport(raw, tagList);
        raw[0] = 0; tagList.add("Hack");
        System.out.println("scores=" + Arrays.toString(rep.getScores()) + ", tags=" + rep.getTags());

        int[] r2 = {80, 85};
        ScoreCard sc = new ScoreCard("Aarav", r2);
        r2[0] = 1;
        System.out.println("record scores=" + Arrays.toString(sc.scores()));
    }
}
