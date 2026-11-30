package app;

public class ParcelReader 
{
    public ParcelSize readSize(String text)
    {
        return ParcelSize.valueOf(text);
    }

    public int readCount(String text)
    {
        return Integer.parseInt(text);
    }

    public Order readOrder(String sizeText, String countText)
    {
        ParcelSize size = readSize(sizeText);
        int count = readCount(countText);
        return new Order(size, count);
    }
}