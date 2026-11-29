package app;
public class Main
{
    public static void main(String[] args)
    {
        LoyaltyCard card = new LoyaltyCard(500);
        card.purchase("120", "12");
        System.out.println("Balance: " + card.getBalance());
        System.out.println("Points: " + card.getPoints());

        try
        {
           card.purchase("abc", "5");
        } 
        catch (NumberFormatException ex)
        {
            System.out.println("Purchase failed: " + ex.getMessage());
        }

        System.out.println("Balance: " + card.getBalance());
        System.out.println("Points: " + card.getPoints());

        System.out.println("Purchase 50/5 done: " + card.tryPurchase("50", "5"));
        System.out.println("Purchase 100/1O done: " + card.tryPurchase("100", "1O"));
        System.out.println("Balance: " + card.getBalance());
        System.out.println("Points: " + card.getPoints());
    }
}