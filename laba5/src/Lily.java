public class Lily extends Flower {
    private String color;

    public Lily(String color, double price, int stemLength, int freshness) {
        super("Lily", price, stemLength, freshness);
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }
}
