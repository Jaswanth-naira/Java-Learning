package app;
public class Main
{
    public static void main(String[] args)
    {
        CodeReader reader = new CodeReader();
        System.out.println("Category: " + reader.category("TEA-120"));
        System.out.println("Price: " + reader.price("TEA-120"));
        
        try 
        {
            System.out.println("Price: " + reader.price("TEA-12x"));
        }
        catch(NumberFormatException e)
        {
            System.out.println("Bad price: " + e.getMessage());
        }
        System.out.println("Part 1 done");

        try
        {
        System.out.println("Per item: " + reader.pricePerItem("TEA-120", 4));
        System.out.println("Per item: " + reader.pricePerItem("TEA-120", 0));
        System.out.println("Both worked");
        } catch(ArithmeticException ex)
        {
            System.out.println("No items: " + ex.getMessage());
        }

        int price = 0;
        try 
        {
            price = reader.price("TEA-1x0");
        } catch(NumberFormatException ex)
        {
            System.out.println("Using fallback price");
        }
        System.out.println("Price used: " + price);
        try 
        {
           System.out.println("Price: " + reader.price("TEA"));
        }
       
        catch(NumberFormatException ex)
        {
            System.out.println("Bad price: " + ex.getMessage());
        }
        catch(StringIndexOutOfBoundsException ex)
        {
            System.out.println("Code too short: " + ex.getMessage());
        }
        catch(Exception ex)
        {
            System.out.println("Other problem: " + ex);
        }

        try
        {
            System.out.println("Per item: " + reader.pricePerItem("TEA-120", 0));
        }
        catch (NumberFormatException e)
        {
            System.out.println("Bad price: " + e.getMessage());
        } 
        catch (StringIndexOutOfBoundsException e)
        {
            System.out.println("Code too short: " + e.getMessage());
        }
        catch (Exception e) 
        {
            System.out.println("Other problem: " + e);
        }

        try 
        {
            System.out.println("Per item: " + reader.pricePerItem("TEA-1x0", 2));
        } 
        catch (NumberFormatException | ArithmeticException e)
        {
            System.out.println("Can't price per item: " + e.getMessage());
        }
    }
}