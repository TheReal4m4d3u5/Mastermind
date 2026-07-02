import java.util.List;
import java.util.Random;

public class Codemaker extends Player {
    private final Random random = new Random();

    public Codemaker(String name) {
        super(name);
    }

    public SecretCode createSecretCode(List<String> allowedColors, int codeLength) {
        SecretCode code = new SecretCode();
        for (int i = 0; i < codeLength; i++) {
            String color = allowedColors.get(random.nextInt(allowedColors.size()));
            code.addPeg(new ColoredPeg(color));
        }
        return code;
    }
}
