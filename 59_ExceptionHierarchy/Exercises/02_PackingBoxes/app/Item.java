package app;
public class Item 
{
    private final String name;
    private final int weightGrams;

    public Item(String name, int weightGrams)
    {
        this.name = name;
        this.weightGrams = weightGrams;
    }

    public String getName()
    {
        return name;
    }

    public int getWeightGrams()
    {
        return weightGrams;
    }
}