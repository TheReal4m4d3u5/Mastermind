import java.util.ArrayList;
import java.util.List;

public class Feedback {
    private final List<KeyPeg> keyPegs = new ArrayList<>();

    public void addKeyPeg(KeyPeg peg) {
        keyPegs.add(peg);
    }

    public List<KeyPeg> getKeyPegs() {
        return keyPegs;
    }

    public int blackCount() {
        int count = 0;
        for (KeyPeg peg : keyPegs) {
            if (peg.getValue().equals(KeyPeg.BLACK)) count++;
        }
        return count;
    }

    public boolean isCorrect(int codeLength) {
        return blackCount() == codeLength;
    }

    @Override
    public String toString() {
        if (keyPegs.isEmpty()) return "No pegs";
        StringBuilder sb = new StringBuilder();
        for (KeyPeg peg : keyPegs) {
            sb.append(peg).append(" ");
        }
        return sb.toString().trim();
    }
}
