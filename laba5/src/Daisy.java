public class Daisy extends Flower {
    private String color;

    public Daisy(String color, double price, int stemLength, int freshness) {
        super("Daisy", price, stemLength, freshness);
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }
}
