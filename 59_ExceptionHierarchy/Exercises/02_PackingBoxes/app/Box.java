package app;
public class Box extends Item
{
    private Item inside;

    public Box(String name, int emptyWeightGrams)
    {
        super(name, emptyWeightGrams);
    
    }

    public void putInside(Item item)
    {
        this.inside = item;
    }

    public Item getInside() 
    {
        return inside;
    }
}