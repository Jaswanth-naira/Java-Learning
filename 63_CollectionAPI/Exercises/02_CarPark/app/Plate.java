package app;

import java.util.Objects;

public final class Plate
{
    private final String stateCode;
    private final int number;

    public Plate(String stateCode, int number)
    {
        this.stateCode = Objects.requireNonNull(stateCode, "stateCode must not be null");
        this.number = number;
    }

    public String getStateCode()
    {
        return stateCode;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (!(obj instanceof Plate other))
        {
            return false;
        }
        return number == other.number && Objects.equals(stateCode, other.stateCode);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(stateCode, number);
    }

    @Override
    public String toString()
    {
        return stateCode + "-" + number;
    }
}
