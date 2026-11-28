package app;
public class CodeReader 
{
    private static final int CATEGORY_LENGTH = 3;
    private static final int PRICE_START = 4;
    
    
    public String category(String code)
    {
        return code.substring(0, CATEGORY_LENGTH);
    }

    public int price(String code)
    {
        return Integer.parseInt(code.substring(PRICE_START));
    }

    public int pricePerItem(String code, int items)
    {
        return price(code) / items;
    }
}