package app;
import java.util.Objects;
public final class Plant implements Comparable<Plant> 
{
    private final String name;
    private final int heightCm;
    private final int price;

    public Plant(String name, int heightCm, int price)
    {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.heightCm = heightCm;
        this.price = price;
    }

    public int getPrice()
    {
        return price;
    }

    public int getHeightCm()
    {
        return heightCm;
    }

    @Override
    public int compareTo(Plant other) 
    {
        Objects.requireNonNull(other, "other must not be null");
        int byName = this.name.compareTo(other.name);
        if (byName != 0)
        {
            return byName;
        }
        return Integer.compare(this.heightCm, other.heightCm);
    }

    @Override
    public String toString()
    {
        return name + " (" + heightCm + " cm, Rs " + price + ")";
    }
}