public abstract class Peg {
    private final String value;

    protected Peg(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
