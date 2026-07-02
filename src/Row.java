public class Row {
    private final Guess guess;
    private final Feedback feedback;

    public Row(Guess guess, Feedback feedback) {
        this.guess = guess;
        this.feedback = feedback;
    }

    public Guess getGuess() {
        return guess;
    }

    public Feedback getFeedback() {
        return feedback;
    }
}
