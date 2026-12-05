package app;
import java.util.Objects;

public final class Bus
{
    private static final int NO_ROUTE = 0;
    private static final int SPARE_SEATS = 30;

    private final String number;
    private final int route;
    private final int seats;

    public Bus(String number, int route, int seats) 
    {
        this.number = Objects.requireNonNull(number, "number must not be null");
        this.route = route;
        this.seats = seats;
    }

    public Bus(String number)
    {
        this(number, NO_ROUTE, SPARE_SEATS);
    }

    public String getNumber()
    {
        return number;
    }

    public int getRoute()
    {
        return route;
    }

    public int getSeats()
    {
        return seats;
    }

    @Override
    public String toString()
    {
        return number + " (route " + route + ", " + seats + " seats)";
    }
}