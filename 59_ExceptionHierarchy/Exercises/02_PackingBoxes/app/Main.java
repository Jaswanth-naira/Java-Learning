package app;

public class Main
{
    public static void main(String[] args)
    {
        Item charger = new Item("Charger", 120);
        Box smallBox = new Box("Small box", 50);
        try
        {
            smallBox.putInside(charger);
        } 
        catch (PackingException e) {
            System.out.println("Can't pack: " + e.getMessage());
        }

        Packer packer = new Packer();
        Item unpackedFromBox = packer.unpack(smallBox);
        System.out.println("Inside: " + unpackedFromBox.getName());

        try
        {
            Item unpackedFromCharger = packer.unpack(charger);
            System.out.println("Inside: " + unpackedFromCharger.getName());
        }   catch (NotABoxException e) {
            System.out.println("Can't unpack: " + e.getMessage());
        }

        Box emptyBox = new Box("Empty box", 30);
        Item unpackedEmpty = packer.unpack(emptyBox);
        if (unpackedEmpty == null) 
        {
            System.out.println("Inside: none");
        }
        else
        {
            System.out.println("Inside: " + unpackedEmpty.getName());
        }

        try
        {
            Item feather = new Item("Feather", 0);
            System.out.println("Created: " + feather.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Box bigBox = new Box("Big box", 200);
        try
        {
            bigBox.putInside(smallBox);
        } catch (PackingException e) {
            System.out.println("Can't pack: " + e.getMessage());
        }

        System.out.println("Charger total: " + charger.totalWeight());
        System.out.println("Small box total: " + smallBox.totalWeight());
        System.out.println("Big box total: " + bigBox.totalWeight());
        System.out.println("Empty box total: " + emptyBox.totalWeight());

        Box loopBox = new Box("Loop box", 40);
        try
        {
            loopBox.putInside(loopBox);
        } catch (PackingException e) {
            System.out.println("Can't pack: " + e.getMessage());
        }

        System.out.println("Loop box total: " + loopBox.totalWeight());
    }
}