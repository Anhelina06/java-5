public class Rose extends Flower {
    private String color;

    public Rose(String color, double price, int stemLength, int freshness) {
        super("Rose", price, stemLength, freshness);
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }
}
