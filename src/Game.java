import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Game {
    private static final int CODE_LENGTH = 4;
    private static final int MAX_ROUNDS = 10;
    private static final List<String> COLORS = Arrays.asList("RED", "BLUE", "GREEN", "YELLOW", "ORANGE", "PURPLE");

    private final Codemaker codemaker;
    private final Codebreaker codebreaker;
    private final SecretCode secretCode;
    private final Board board;
    private final Scanner scanner;

    public Game() {
        codemaker = new Codemaker("Computer Codemaker");
        codebreaker = new Codebreaker("Human Codebreaker");
        secretCode = codemaker.createSecretCode(COLORS, CODE_LENGTH);
        board = new Board(secretCode);
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Welcome to Mastermind!");
        System.out.println("Colors: " + COLORS);
        System.out.println("Enter " + CODE_LENGTH + " colors separated by spaces.");
        System.out.println("B = correct color and position. W = correct color wrong position.\n");

        for (int roundNumber = 1; roundNumber <= MAX_ROUNDS; roundNumber++) {
            board.printBoard();
            Guess guess = readGuess(roundNumber);
            Feedback feedback = secretCode.compareTo(guess);
            Round round = new Round(roundNumber, guess, feedback);
            board.record(new Row(round.getGuess(), round.getFeedback()));

            if (feedback.isCorrect(CODE_LENGTH)) {
                board.printBoard();
                System.out.println("\nYou broke the code in round " + roundNumber + "!");
                return;
            }
        }

        board.printBoard();
        System.out.println("\nGame over. The secret code was: " + secretCode.reveal());
    }

    private Guess readGuess(int roundNumber) {
        while (true) {
            try {
                System.out.print("Round " + roundNumber + " guess: ");
                String input = scanner.nextLine();
                return codebreaker.makeGuess(input, COLORS, CODE_LENGTH);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
