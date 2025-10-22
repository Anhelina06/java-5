import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Bouquet {
    private List<Flower> flowers = new ArrayList<>();
    private List<Accessory> accessories = new ArrayList<>();

    public Bouquet(List<Flower> flowers) {
        this.flowers.addAll(flowers);
    }

    public void addFlower(Flower flower) {
        flowers.add(flower);
    }

    public void addAccessory(Accessory accessory) {
        accessories.add(accessory);
    }

    public List<Flower> getFlowers() {
        return flowers;
    }

    public double calculateTotalPrice() {
        double flowerSum = flowers.stream().mapToDouble(Flower::getPrice).sum();
        double accessorySum = accessories.stream().mapToDouble(Accessory::getPrice).sum();
        return flowerSum + accessorySum;
    }

    public void sortByFreshness() {
        flowers.sort(Comparator.comparingInt(Flower::getFreshness).reversed());
    }

    public List<Flower> findFlowersByStemLength(int min, int max) {
        List<Flower> result = new ArrayList<>();
        for (Flower f : flowers) {
            if (f.getStemLength() >= min && f.getStemLength() <= max) {
                result.add(f);
            }
        }
        return result;
    }
}
