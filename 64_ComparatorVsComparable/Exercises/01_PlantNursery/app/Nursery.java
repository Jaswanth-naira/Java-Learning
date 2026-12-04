package app;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Nursery 
{
    private final List<Plant> plants = new ArrayList<>();

    public void addPlant(Plant plant)
    {
        plants.add(Objects.requireNonNull(plant, "plant must not be null"));
    }

    public List<Plant> arrivals()
    {
        return new ArrayList<>(plants);
    }

    public List<Plant> plantsByName()
    {
        List<Plant> sorted = new ArrayList<>(plants);
        Collections.sort(sorted);
        return sorted;
    }

    public List<Plant> plantsByPrice()
    {
        List<Plant> sorted = new ArrayList<>(plants);
        Comparator<Plant> byPrice = (first, second) -> {
            int priceOrder = Integer.compare(first.getPrice(), second.getPrice());
            if (priceOrder != 0)
            {
                return priceOrder;
            }
            return first.compareTo(second);
        };
        sorted.sort(byPrice);
        return sorted;
    }

    public List<Plant> tallestFirst()
    {
        List<Plant> sorted = new ArrayList<>(plants);
        Comparator<Plant> byHeightDesc = (first, second) ->
        {
            int heightOrder = Integer.compare(second.getHeightCm(), first.getHeightCm());
            if (heightOrder != 0) 
            {
                return heightOrder;
            }
            return first.compareTo(second);
        };
        sorted.sort(byHeightDesc);
        return sorted;
    }
}