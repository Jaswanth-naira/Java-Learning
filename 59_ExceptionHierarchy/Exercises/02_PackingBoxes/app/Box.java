package app;
public class Box extends Item 
{
    private Item inside;

    public Box(String name, int emptyWeightGrams)
    {
        super(name, emptyWeightGrams);
    }

    public void putInside(Item item) throws PackingException
    {
        if (item == this)
        {
            throw new PackingException(getName() + " can't go inside itself");
        }
        this.inside = item;
    }

    public Item getInside()
    {
        return inside;
    }

    @Override
    public int totalWeight()
    {
        int insideWeight = (inside == null) ? 0 : inside.totalWeight();
        return getWeightGrams() + insideWeight;
    }
}