package app;

public class Tank
 {
    private int litres;

    public synchronized void fill(int litres)
    {
        this.litres += litres;
    }

    public int getLitres()
    {
        return litres;
    }
}