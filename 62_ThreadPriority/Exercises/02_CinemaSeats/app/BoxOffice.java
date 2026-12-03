package app;
public class BoxOffice
{
    private int seatsLeft;

    public BoxOffice(int initialSeats)
    {
        if (initialSeats < 0)
        {
            throw new IllegalArgumentException("Initial seats cannot be negative");
        }
        this.seatsLeft = initialSeats;
    }

    public synchronized boolean bookSeat()
    {
        if (seatsLeft > 0) 
        {
            seatsLeft--;
            return true;
        }
        return false;
    }

    public synchronized int getSeatsLeft() 
    {
        return seatsLeft;
    }
}