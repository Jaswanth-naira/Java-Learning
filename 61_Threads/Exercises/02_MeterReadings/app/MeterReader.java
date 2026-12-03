package app;
public class MeterReader extends Thread
{
    private final String readingText;
    public MeterReader(String flat, String readingText) 
    {
        super(flat);
        this.readingText = readingText;
    }

    @Override
    public void run() 
    {
        try
        {
            int units = Integer.parseInt(readingText);
            System.out.println(getName() + ": " + units + " units");
        }
         catch (NumberFormatException e)
        {
            System.out.println(getName() + ": bad reading \"" + readingText + "\"");
        }
    }
}