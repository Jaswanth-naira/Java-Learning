package app;
public class Main
{
    private static final long TOP_UP_DELAY_MILLIS = 500;
    private static final long CHECK_MILLIS = 100;
    private static final int TOP_UP_LITRES = 50;

    public static void main(String[] args) throws InterruptedException
     {
        Tank garden = new Tank();
        Pump gardenPump = new Pump(garden, 1000, 2);
        Thread gardenThread = new Thread(gardenPump, "Garden pump");

        System.out.println("Before start: " + gardenThread.getState());

        gardenThread.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Priority: " + gardenThread.getPriority());

        gardenThread.start();
        gardenThread.join();

        System.out.println("After join: " + gardenThread.getState());
        System.out.println("Garden tank: " + garden.getLitres() + " litres");

        Tank roof = new Tank();
        Pump northPump = new Pump(roof, 100000, 1);
        Pump southPump = new Pump(roof, 100000, 1);
        Thread northThread = new Thread(northPump, "North pump");
        Thread southThread = new Thread(southPump, "South pump");

        northThread.start();
        southThread.start();
        northThread.join();
        southThread.join();

        System.out.println("Roof tank: " + roof.getLitres() + " litres");

        Runnable topUp = () -> {
            try 
            {
                Thread.sleep(TOP_UP_DELAY_MILLIS);
                garden.fill(TOP_UP_LITRES);
            } catch (InterruptedException e) {
                System.out.println("Top-up interrupted");
            }
        };

        Thread topUpThread = new Thread(topUp, "Top-up");
        topUpThread.start();

        Thread.sleep(CHECK_MILLIS);

        System.out.println("During top-up: " + topUpThread.getState());
        topUpThread.join();
        System.out.println("Garden tank after top-up: " + garden.getLitres() + " litres");
    }
}