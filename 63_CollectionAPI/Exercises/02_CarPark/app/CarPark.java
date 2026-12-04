package app;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class CarPark
{
    private final Set<Plate> seasonPasses = new HashSet<>();
    private final TreeSet<Integer> freeBays = new TreeSet<>();
    private final Map<Plate, Integer> plateToBay = new LinkedHashMap<>();

    public CarPark(int bays)
    {
        if (bays < 0)
        {
            throw new IllegalArgumentException("bays must not be negative: " + bays);
        }
        for (int bay = 1; bay <= bays; bay++)
        {
            freeBays.add(bay);
        }
    }

    public boolean addPass(Plate plate)
    {
        Objects.requireNonNull(plate, "plate must not be null");
        return seasonPasses.add(plate);
    }

    public boolean hasPass(Plate plate)
    {
        Objects.requireNonNull(plate, "plate must not be null");
        return seasonPasses.contains(plate);
    }

    public int passCount()
    {
        return seasonPasses.size();
    }

    public int freeBayCount()
    {
        return freeBays.size();
    }

    public Integer park(Plate plate)
    {
        Objects.requireNonNull(plate, "plate must not be null");
        if (freeBays.isEmpty() || plateToBay.containsKey(plate))
        {
            return null;
        }
        Integer bay = freeBays.first();
        freeBays.remove(bay);
        plateToBay.put(plate, bay);
        return bay;
    }

    public Integer leave(Plate plate)
    {
        Objects.requireNonNull(plate, "plate must not be null");
        Integer bay = plateToBay.remove(plate);
        if (bay != null)
        {
            freeBays.add(bay);
        }
        return bay;
    }

    public Integer bayOf(Plate plate)
    {
        Objects.requireNonNull(plate, "plate must not be null");
        return plateToBay.get(plate);
    }
    
public int towState(String stateCode)
{
    Objects.requireNonNull(stateCode, "stateCode must not be null");

    int towed = 0;

    Iterator<Map.Entry<Plate, Integer>> iterator =
            plateToBay.entrySet().iterator();

    while (iterator.hasNext())
    {
        Map.Entry<Plate, Integer> entry = iterator.next();
        Plate plate = entry.getKey();

        if (plate.getStateCode().equals(stateCode)
                && !hasPass(plate))
        {
            freeBays.add(entry.getValue());
            iterator.remove();
            towed++;
        }
    }

    return towed;


}

    public Map<Plate, Integer> parkedList()
    {
        return new LinkedHashMap<>(plateToBay);
    }
}