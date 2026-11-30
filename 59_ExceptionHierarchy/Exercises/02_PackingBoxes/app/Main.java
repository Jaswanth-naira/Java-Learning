package app;
public class Main
{
    public static void main(String[] args)
     {
        Item charger = new Item("Charger", 120);
        Box smallBox = new Box("Small box", 50);
        smallBox.putInside(charger);

        Packer packer = new Packer();

        Item unpackedFromBox = packer.unpack(smallBox);
        System.out.println("Inside: " + unpackedFromBox.getName());

        Item unpackedFromCharger = packer.unpack(charger);
        System.out.println("Inside: " + unpackedFromCharger.getName());
    }
}