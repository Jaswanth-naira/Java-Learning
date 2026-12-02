package app;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        try (OrderReader reader = new OrderReader(new Scanner(System.in)))
        {
            System.out.print("Name: ");
            String name = reader.readText();
            System.out.println("Hello, " + name);
            System.out.print("Cups: ");
            while (!reader.hasCups())
            {
                String badLine = reader.readText();
                System.out.println("Not a whole number: " + badLine);
                System.out.print("Cups: ");
            }
            int cups = reader.readCups();
            System.out.println("Cups ordered: " + cups);

            System.out.print("Note: ");
            String note = reader.readText();
            System.out.println("Note saved: [" + note + "]");
        }
        System.out.println("Order closed");
    }
}