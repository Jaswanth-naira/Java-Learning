package app;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main
{
    public static void main(String[] args)
     {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in)))
         {
            RentalReader rentalReader = new RentalReader(reader);
            int ridersBooked = 0;

            while (true)
            {
                try
                {
                    System.out.print("Rider: ");
                    String rider = rentalReader.readText();
                    if (rider == null || rider.isEmpty())
                    {
                        break;
                    }

                    System.out.println("Booked for: " + rider);

                    System.out.print("Hours: ");
                    Integer hours = rentalReader.readInt();
                    if (hours == null) {
                        System.out.println("No booking: hours must be a whole number");
                    } 
                    else
                    {
                        System.out.println("Hours booked: " + hours);
                        ridersBooked++;
                    }
                } 
                finally 
                {
                    System.out.println("---");
                }
            }

            System.out.println("Riders booked: " + ridersBooked);
        } 
        catch (IOException e)
        {
            System.out.println("Input failed: " + e.getMessage());
        }
    }
}