import java.util.ArrayList;
import java.util.List;

public class Board {
    private final SecretCode secretCode;
    private final List<Row> rows = new ArrayList<>();

    public Board(SecretCode secretCode) {
        this.secretCode = secretCode;
    }

    public SecretCode getSecretCode() {
        return secretCode;
    }

    public void record(Row row) {
        rows.add(row);
    }

    public void printBoard() {
        System.out.println("\nBoard:");
        if (rows.isEmpty()) {
            System.out.println("No guesses yet.");
            return;
        }

        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            System.out.printf("%2d. %-28s | Feedback: %s%n", i + 1, row.getGuess(), row.getFeedback());
        }
    }
}
