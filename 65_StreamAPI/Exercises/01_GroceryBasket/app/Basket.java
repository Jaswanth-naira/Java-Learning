package app;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Basket
{
    private static final Comparator<Item> CHEAPEST_FIRST =
            Comparator.comparingInt(Item::getPrice).thenComparing(Item::getName);

    private final List<Item> items = new ArrayList<>();
    public void addItem(Item item) 
    {
        items.add(item);
    }

    public List<Item> itemsIn(String category)
    {
        return items.stream()
                .filter(item -> item.getCategory().equals(category))
                .toList();
    }

    public long countPricierThan(int price) 
    {
        return items.stream()
                .filter(item -> item.getPrice() > price)
                .count();
    }

    public List<String> names()
    {
        return items.stream()
                .map(Item::getName)
                .toList();
    }

    public int total() 
    {
        return items.stream()
                .map(Item::getPrice)
                .reduce(0, Integer::sum);
    }

    public int totalIn(String category)
    {
        return itemsIn(category).stream()
                .map(Item::getPrice)
                .reduce(0, Integer::sum);
    }

    public List<Item> cheapestFirst()
    {
        return items.stream()
                .sorted(CHEAPEST_FIRST)
                .toList();
    }

    public List<String> namesInPriceOrder(String category)
     {
         return itemsIn(category).stream()
                .sorted(CHEAPEST_FIRST)
                .map(Item::getName)
                .toList();
    }
}