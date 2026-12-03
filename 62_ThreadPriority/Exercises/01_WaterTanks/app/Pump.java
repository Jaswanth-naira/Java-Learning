package app;
public class Pump implements Runnable 
{
    private final Tank tank;
    private final int strokes;
    private final int litresPerStroke;

    public Pump(Tank tank, int strokes, int litresPerStroke)
    {
        this.tank = tank;
        this.strokes = strokes;
        this.litresPerStroke = litresPerStroke;
    }

    @Override
    public void run() 
    {
        for (int i = 0; i < strokes; i++)
        {
            tank.fill(litresPerStroke);
        }
    }
}