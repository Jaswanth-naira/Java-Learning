package app;
public final class Item 
{
    private final String name;
    private final String category;
    private final int price;

    public Item(String name, String category, int price)
    {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() 
    {
        return name;
    }

    public String getCategory()
    {
        return category;
    }

    public int getPrice()
    {
        return price;
    }

    @Override
    public String toString() 
    {
        return name + " (" + category + ", Rs " + price + ")";
    }
}