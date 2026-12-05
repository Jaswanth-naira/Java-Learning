package app;
import java.util.List;

public class Main 
{
    public static void main(String[] args)
    {
        Depot depot = new Depot();
        depot.addBus(new Bus("KA-01", 5, 40));
        depot.addBus(new Bus("KA-07", 12, 52));
        depot.addBus(new Bus("KA-03", 5, 33));

        System.out.println("Find KA-07: " + depot.findBus("KA-07"));
        System.out.println(
                "Route of KA-03: "
                        + depot.findBus("KA-03")
                                .map(bus -> "route " + bus.getRoute())
                                .orElse("no such bus"));
        System.out.println(
                "Route of KA-99: "
                        + depot.findBus("KA-99")
                                .map(bus -> "route " + bus.getRoute())
                                .orElse("no such bus"));
        System.out.println("Largest: " + depot.largestBus());

        Depot newDepot = new Depot();
        System.out.println("Largest in new depot: " + newDepot.largestBus());

        System.out.println("Bus numbers:");
        depot.busNumbers().forEach(System.out::println);
        System.out.println("Total seats: " + depot.totalSeats());

        depot.addSpares(List.of("KA-21", "KA-20"));
        System.out.println("Find KA-21: " + depot.findBus("KA-21"));
        System.out.println("Total seats now: " + depot.totalSeats());
        System.out.println("All numbers: " + depot.busNumbers());
    }
}