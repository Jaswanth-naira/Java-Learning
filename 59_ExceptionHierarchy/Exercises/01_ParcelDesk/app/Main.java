package app;
public class Main
{
    public static void main(String[] args)
    {
        ParcelReader reader = new ParcelReader();

        try
        {
            System.out.println("Size: " + reader.readSize("LARGE"));
            System.out.println("Size: " + reader.readSize("Large"));
        } catch (IllegalArgumentException e) {
            System.out.println("Bad size: " + e.getMessage());
        }

        try
        {
            Order order = reader.readOrder("MEDIUM", "3");
            System.out.println("Order: " + order.getCount() + " x " + order.getSize());

            Order second = reader.readOrder("medium", "3");
            System.out.println("Order: " + second.getCount() + " x " + second.getSize());
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e);
        }

        try 
        {
            Order third = reader.readOrder("MEDIUM", "3 boxes");
            System.out.println("Order: " + third.getCount() + " x " + third.getSize());
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e);
        }

        LabelPrinter printer = new LabelPrinter();
        System.out.println("Printer ready: " + printer.warmUp());
    }
}