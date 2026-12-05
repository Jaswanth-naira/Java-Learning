package app;
import java.util.Objects;

public class Innings
{
    private static final int STRIKE_RATE_BALLS = 100;

    private final String name;
    private final int runs;
    private final int balls;

    public Innings(String name, int runs, int balls)
    {
        this.name = Objects.requireNonNull(name, "name");
        if (runs < 0) 
        {
            throw new IllegalArgumentException("runs cannot be negative: " + runs);
        }
        if (balls < 0)
        {
            throw new IllegalArgumentException("balls cannot be negative: " + balls);
        }
        this.runs = runs;
        this.balls = balls;
    }

    public String getName()
    {
        return name;
    }

    public int getRuns()
    {
        return runs;
    }

    public boolean isDuck()
    {
        return runs == 0 && balls > 0;
    }

    public int strikeRate() 
    {
        if (balls == 0) 
        {
            return 0;
        }
        return (runs * STRIKE_RATE_BALLS) / balls;
    }
}