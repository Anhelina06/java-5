abstract class Flower {
    private String name;
    private double price;
    private int stemLength;
    private int freshness;

    public Flower(String name, double price, int stemLength, int freshness) {
        this.name = name;
        this.price = price;
        this.stemLength = stemLength;
        this.freshness = freshness;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStemLength() {
        return stemLength;
    }

    public int getFreshness() {
        return freshness;
    }

    public abstract String getColor();

    @Override
    public String toString() {
        return name + " (" + getColor() + ", ₴" + price + ", freshness: "
                + freshness + "/5, stem: " + stemLength + " cm)";
    }
}
