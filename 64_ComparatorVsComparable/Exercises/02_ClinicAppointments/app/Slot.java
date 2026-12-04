package app;
import java.util.Objects;

public final class Slot implements Comparable<Slot>
{
    private final int day;
    private final int hour;

    public Slot(int day, int hour)
    {
        this.day = day;
        this.hour = hour;
    }

    @Override
    public int compareTo(Slot other)
     {
        Objects.requireNonNull(other, "other must not be null");
        int dayOrder = Integer.compare(this.day, other.day);
        if (dayOrder != 0)
        {
            return dayOrder;
        }
        return Integer.compare(this.hour, other.hour);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) 
        {
            return true;
        }
        if (!(obj instanceof Slot other)) 
        {
            return false;
        }
        return this.day == other.day && this.hour == other.hour;
    }

    @Override
    public int hashCode() 
    {
        return Objects.hash(day, hour);
    }

    @Override
    public String toString()
     {
        return "D" + day + " " + hour + ":00";
    }
}