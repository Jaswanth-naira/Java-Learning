package app;
public class Main
{
    public static void main(String[] args) {
        Nursery nursery = new Nursery();

        nursery.addPlant(new Plant("Tulsi", 45, 150));
        nursery.addPlant(new Plant("Aloe", 20, 90));
        nursery.addPlant(new Plant("Tulsi", 30, 120));
        nursery.addPlant(new Plant("Jasmine", 60, 200));

        System.out.println("Arrivals: " + nursery.arrivals());
        System.out.println("By name: " + nursery.plantsByName());
        System.out.println("Arrivals again: " + nursery.arrivals());

        nursery.addPlant(new Plant("Ajwain", 15, 90));
        System.out.println("By price: " + nursery.plantsByPrice());

        nursery.addPlant(new Plant("Basil", 60, 80));
        System.out.println("Tallest first: " + nursery.tallestFirst());
        System.out.println("By price now: " + nursery.plantsByPrice());
    }
}