package app;
public class Main 
{
    public static void main(String[] args) 
    {
        Basket basket = new Basket();
        basket.addItem(new Item("Apple", "Fruit", 120));
        basket.addItem(new Item("Milk", "Dairy", 60));
        basket.addItem(new Item("Banana", "Fruit", 40));
        basket.addItem(new Item("Chips", "Snack", 30));
        basket.addItem(new Item("Paneer", "Dairy", 100));
        basket.addItem(new Item("Mango", "Fruit", 150));

        System.out.println("Fruit:");
        basket.itemsIn("Fruit").forEach(item -> System.out.println("- " + item));

        System.out.println("Over Rs 100: " + basket.countPricierThan(100));
        System.out.println("Bakery: " + basket.itemsIn("Bakery"));

        System.out.println("Names: " + basket.names());
        System.out.println("Total: Rs " + basket.total());
        System.out.println("Dairy total: Rs " + basket.totalIn("Dairy"));
        System.out.println("Bakery total: Rs " + basket.totalIn("Bakery"));

        basket.addItem(new Item("Biscuits", "Snack", 30));
        System.out.println("Cheapest first: " + basket.cheapestFirst());
        System.out.println("Fruit by price: " + basket.namesInPriceOrder("Fruit"));
        System.out.println("Snack by price: " + basket.namesInPriceOrder("Snack"));
    }
}