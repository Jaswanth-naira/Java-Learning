package app;
public class Order
{
    private final ParcelSize size;
    private final int count;

    public Order(ParcelSize size, int count)
    {
        this.size = size;
        this.count = count;
    }

    public ParcelSize getSize()
    {
        return size;
    }

    public int getCount()
    {
        return count;
    }
}