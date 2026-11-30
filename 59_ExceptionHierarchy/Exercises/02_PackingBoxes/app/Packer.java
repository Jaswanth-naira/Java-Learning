package app;
public class Packer
{
    public Item unpack(Item item)
    {
        if (item instanceof Box box)
        {
            return box.getInside();
        }
        throw new NotABoxException(item.getName() + " is not a box");
    }
}