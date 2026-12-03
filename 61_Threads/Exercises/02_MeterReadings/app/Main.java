package app;
public class Main 
{
    public static void main(String[] args)
    {
        MeterReader flat1 = new MeterReader("Flat 1", "1250");
        MeterReader flat2 = new MeterReader("Flat 2", "12O5");

        flat1.start();
        flat2.start();

        MeterReader flat1Recheck = new MeterReader("Flat 1", "1250");
        MeterReader flat2Corrected = new MeterReader("Flat 2", "1205");

        flat1Recheck.start();
        flat2Corrected.start();

        System.out.println("Main finished");
    }
}