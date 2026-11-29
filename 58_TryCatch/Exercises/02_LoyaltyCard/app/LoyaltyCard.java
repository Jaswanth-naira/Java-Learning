package app;
public class LoyaltyCard
{
    private int balance;
    private int points;

    public LoyaltyCard(int balance)
    {
        this.balance = balance;
    }

    public int getBalance()
    {
        return balance;
    }

    public int getPoints()
    {
        return points;
    }

    public void purchase(String amountText, String pointsText) 
    {
        int amount = Integer.parseInt(amountText);
        int earnedPoints = Integer.parseInt(pointsText);
        balance -= amount;
        points += earnedPoints;
    }

    public boolean tryPurchase(String amountText, String pointsText)
    {
        try
        {
            purchase(amountText, pointsText);
            return true;
        }
        catch (NumberFormatException ex)
        {
            return false;
        }
    }
}