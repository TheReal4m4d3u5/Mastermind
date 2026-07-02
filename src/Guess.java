import java.util.ArrayList;
import java.util.List;

public class Guess {
    private final List<ColoredPeg> guessPegs = new ArrayList<>();

    public void addPeg(ColoredPeg peg) {
        guessPegs.add(peg);
    }

    public List<ColoredPeg> getPegs() {
        return guessPegs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (ColoredPeg peg : guessPegs) {
            sb.append(peg.getValue()).append(" ");
        }
        return sb.toString().trim();
    }
}
