public class KeyPeg extends Peg {
    public static final String BLACK = "BLACK";
    public static final String WHITE = "WHITE";

    public KeyPeg(String value) {
        super(value);
    }

    @Override
    public String toString() {
        return getValue().equals(BLACK) ? "B" : "W";
    }
}
