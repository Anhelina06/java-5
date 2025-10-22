import java.util.List;
import java.util.ArrayList;

public class FlowerShopApp {
    public static void main(String[] args) {
        try {
            List<Flower> flowers = new ArrayList<>();
            flowers.add(new Rose("Red", 120.0, 45, 5));
            flowers.add(new Tulip("Yellow", 70.0, 35, 4));
            flowers.add(new Daisy("White", 45.0, 30, 3));
            flowers.add(new Lily("Pink", 150.0, 50, 5));

            Bouquet bouquet = new Bouquet(flowers);
            bouquet.addAccessory(new Accessory("Silk Ribbon", 60.0));
            bouquet.addAccessory(new Accessory("Gift Wrap", 90.0));

            System.out.println("Total bouquet price: ₴" + bouquet.calculateTotalPrice());

            bouquet.sortByFreshness();
            System.out.println("\nFlowers sorted by freshness:");
            for (Flower flower : bouquet.getFlowers()) {
                System.out.println(flower);
            }

            System.out.println("\nSearching flowers with stem length between 32 and 45 cm:");
            List<Flower> foundFlowers = bouquet.findFlowersByStemLength(32, 45);
            if (foundFlowers.isEmpty()) {
                System.out.println("No flowers found in this range.");
            } else {
                for (Flower f : foundFlowers) {
                    System.out.println(f);
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
