public class Tulip extends Flower {
    private String color;

    public Tulip(String color, double price, int stemLength, int freshness) {
        super("Tulip", price, stemLength, freshness);
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }
}
