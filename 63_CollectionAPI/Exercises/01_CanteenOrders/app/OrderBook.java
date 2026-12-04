package app;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class OrderBook 
{
    private final List<String> orders = new ArrayList<>();
    private final Map<String, Integer> prices = new HashMap<>();

    private boolean hasPosition(int position) 
    {
        return position >= 1 && position <= orders.size();
    }

    public void addOrder(String item)
    {
        orders.add(item);
    }

    public int orderCount() 
    {
        return orders.size();
    }

    public String orderAt(int position)
    {
        if (!hasPosition(position))
        {
            return null;
        }
        return orders.get(position - 1);
    }

    public String cancel(int position) 
    {
        if(!hasPosition(position)) 
        {
            return null;
        }
        return orders.remove(position - 1);
    }

    public Set<String> distinctItems()
    {
        return new TreeSet<>(orders);
    }

    public String firstRepeat()
    {
        Set<String> seen = new HashSet<>();
        for (String item : orders)
        {
            if (!seen.add(item)) 
            {
                return item;
            }
        }
        return null;
    }

    public Integer setPrice(String item, int price)
    {
        return prices.put(item, price);
    }

    public int billTotal() {
        int total = 0;
        for (String item : orders)
        {
            Integer price = prices.get(item);
            if (price != null) 
            {
                total += price;
            }
        }
        return total;
    }
}