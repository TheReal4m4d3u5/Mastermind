import java.util.List;

public class Codebreaker extends Player {
    public Codebreaker(String name) {
        super(name);
    }

    public Guess makeGuess(String input, List<String> allowedColors, int codeLength) {
        String[] parts = input.trim().toUpperCase().split("\\s+");
        if (parts.length != codeLength) {
            throw new IllegalArgumentException("Enter exactly " + codeLength + " colors.");
        }

        Guess guess = new Guess();
        for (String color : parts) {
            if (!allowedColors.contains(color)) {
                throw new IllegalArgumentException("Invalid color: " + color);
            }
            guess.addPeg(new ColoredPeg(color));
        }
        return guess;
    }
}
