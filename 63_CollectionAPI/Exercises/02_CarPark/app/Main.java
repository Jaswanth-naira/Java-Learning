package app;

import java.util.Map;

public class Main
{
    private static String formatBay(Integer bay)
    {
        return bay == null ? "none" : bay.toString();
    }

    public static void main(String[] args)
    {
        CarPark carPark = new CarPark(3);
        System.out.println("Free bays: " + carPark.freeBayCount());

        System.out.println("Pass added: " + carPark.addPass(new Plate("KA", 1234)));
        System.out.println("Pass added: " + carPark.addPass(new Plate("MH", 77)));
        System.out.println("Pass added again: " + carPark.addPass(new Plate("KA", 1234)));

        System.out.println("Passes: " + carPark.passCount());

        Plate kaCheck = new Plate("KA", 1234);
        System.out.println(kaCheck + " has pass: " + carPark.hasPass(kaCheck));

        Plate otherNumber = new Plate("KA", 4321);
        System.out.println(otherNumber + " has pass: " + carPark.hasPass(otherNumber));

        Plate otherState = new Plate("MH", 1234);
        System.out.println(otherState + " has pass: " + carPark.hasPass(otherState));

        Plate kaCar = new Plate("KA", 1234);
        Plate tnCar = new Plate("TN", 501);
        Plate mhCar = new Plate("MH", 77);
        Plate dlCar = new Plate("DL", 9);
        Plate gaCar = new Plate("GA", 42);

        System.out.println("Parked " + kaCar + " in bay: " + formatBay(carPark.park(kaCar)));
        System.out.println("Parked " + tnCar + " in bay: " + formatBay(carPark.park(tnCar)));

        Plate kaDuplicate = new Plate("KA", 1234);
        System.out.println("Parked " + kaDuplicate + " in bay: " + formatBay(carPark.park(kaDuplicate)));

        System.out.println("Parked " + mhCar + " in bay: " + formatBay(carPark.park(mhCar)));
        System.out.println("Parked " + dlCar + " in bay: " + formatBay(carPark.park(dlCar)));

        System.out.println("Free bays: " + carPark.freeBayCount());

        System.out.println(kaCar + " left bay: " + formatBay(carPark.leave(kaCar)));
        System.out.println(mhCar + " left bay: " + formatBay(carPark.leave(mhCar)));
        System.out.println(mhCar + " left bay: " + formatBay(carPark.leave(mhCar)));

        System.out.println("Parked " + dlCar + " in bay: " + formatBay(carPark.park(dlCar)));
        System.out.println(tnCar + " left bay: " + formatBay(carPark.leave(tnCar)));
        System.out.println("Parked " + gaCar + " in bay: " + formatBay(carPark.park(gaCar)));

        System.out.println("Free bays: " + carPark.freeBayCount());

        Plate dlLookup = new Plate("DL", 9);
        System.out.println(dlLookup + " is in bay: " + formatBay(carPark.bayOf(dlLookup)));
        System.out.println(kaCar + " is in bay: " + formatBay(carPark.bayOf(kaCar)));

        CarPark cityPark = new CarPark(5);
        cityPark.park(new Plate("KA", 11));
        cityPark.park(new Plate("MH", 5));
        cityPark.park(new Plate("KA", 1234));
        cityPark.park(new Plate("KA", 22));
        cityPark.park(new Plate("TN", 8));

        cityPark.addPass(new Plate("KA", 1234));
        cityPark.leave(new Plate("MH", 5));
        cityPark.park(new Plate("KA", 33));

        System.out.println("Towed from KA: " + cityPark.towState("KA"));
        System.out.println("Free bays: " + cityPark.freeBayCount());

        Plate cityDlCar = new Plate("DL", 4);
        System.out.println("Parked " + cityDlCar + " in bay: " + formatBay(cityPark.park(cityDlCar)));

        System.out.println("Towed from KA: " + cityPark.towState("KA"));
        System.out.println("Towed from GJ: " + cityPark.towState("GJ"));

        Map<Plate, Integer> parked = cityPark.parkedList();
        System.out.println("Parked cars: " + parked.size());
        for (Map.Entry<Plate, Integer> entry : parked.entrySet())
        {
            System.out.println(entry.getKey() + " in bay " + entry.getValue());
        }
    }
}