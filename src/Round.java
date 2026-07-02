public class Round {
    private final int roundNumber;
    private final Guess guess;
    private final Feedback feedback;

    public Round(int roundNumber, Guess guess, Feedback feedback) {
        this.roundNumber = roundNumber;
        this.guess = guess;
        this.feedback = feedback;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public Guess getGuess() {
        return guess;
    }

    public Feedback getFeedback() {
        return feedback;
    }
}
