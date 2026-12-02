package app;
import java.io.BufferedReader;
import java.io.IOException;

public class RentalReader
{
    private final BufferedReader reader;

    public RentalReader(BufferedReader reader) 
    {
        this.reader = reader;
    }

    public String readText() throws IOException
    {
        return reader.readLine();
    }

    public Integer readInt() throws IOException 
    {
        String line = readText();
        if (line == null)
        {
            throw new IOException("Unexpected end of input while reading integer");
        }
        String trimmed = line.trim();
        try
        {
            return Integer.parseInt(trimmed);
        }
        catch (NumberFormatException e)
         {
            return null;
        }
    }
}