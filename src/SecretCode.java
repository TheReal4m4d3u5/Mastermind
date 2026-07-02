import java.util.ArrayList;
import java.util.List;

public class SecretCode {
    private final List<ColoredPeg> keyPegs = new ArrayList<>();

    public void addPeg(ColoredPeg peg) {
        keyPegs.add(peg);
    }

    public List<ColoredPeg> getPegs() {
        return keyPegs;
    }

    public Feedback compareTo(Guess guess) {
        List<ColoredPeg> guessPegs = guess.getPegs();
        boolean[] secretUsed = new boolean[keyPegs.size()];
        boolean[] guessUsed = new boolean[guessPegs.size()];
        Feedback feedback = new Feedback();

        for (int i = 0; i < keyPegs.size(); i++) {
            if (keyPegs.get(i).getValue().equals(guessPegs.get(i).getValue())) {
                feedback.addKeyPeg(new KeyPeg(KeyPeg.BLACK));
                secretUsed[i] = true;
                guessUsed[i] = true;
            }
        }

        for (int i = 0; i < guessPegs.size(); i++) {
            if (guessUsed[i]) continue;
            for (int j = 0; j < keyPegs.size(); j++) {
                if (!secretUsed[j] && guessPegs.get(i).getValue().equals(keyPegs.get(j).getValue())) {
                    feedback.addKeyPeg(new KeyPeg(KeyPeg.WHITE));
                    secretUsed[j] = true;
                    break;
                }
            }
        }
        return feedback;
    }

    public String reveal() {
        StringBuilder sb = new StringBuilder();
        for (ColoredPeg peg : keyPegs) {
            sb.append(peg.getValue()).append(" ");
        }
        return sb.toString().trim();
    }
}
