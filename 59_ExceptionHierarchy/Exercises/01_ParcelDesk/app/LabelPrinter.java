package app;

public class LabelPrinter
{
    private static final int WARM_UP_MILLIS = 300;
    public boolean warmUp()
     {
        try 
        {
            Thread.sleep(WARM_UP_MILLIS);
            return true;
        } catch (InterruptedException e) {
            return false;
        }
    }
}