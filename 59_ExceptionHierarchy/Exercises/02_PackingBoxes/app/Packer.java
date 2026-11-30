package app;
public class Packer
{
    public Item unpack(Item item)
    {
        Box box = (Box) item;
        return box.getInside();
    }
}