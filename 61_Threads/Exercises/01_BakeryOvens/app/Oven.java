package app;
public class Oven extends Thread
{
    private final int trays;

    public Oven(String name, int trays)
    {
        super(name);
        this.trays = trays;
    }

    @Override
    public void run()
     {
        for (int tray = 1; tray <= trays; tray++)
        {
            System.out.println(Thread.currentThread().getName() + ": tray " + tray + " of " + trays);
        }
    }
}