package app;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Depot 
{
    private final List<Bus> buses = new ArrayList<>();

    public void addBus(Bus bus)
    {
        buses.add(Objects.requireNonNull(bus, "bus must not be null"));
    }

    public Optional<Bus> findBus(String number) 
    {
        return buses.stream()
                .filter(bus -> Objects.equals(bus.getNumber(), number))
                .findFirst();
    }

    public Optional<Bus> largestBus() 
    {
        return buses.stream()
                .max(Comparator.comparingInt(Bus::getSeats));
    }

    public List<String> busNumbers()
    {
        return buses.stream()
                .map(Bus::getNumber)
                .sorted()
                .toList();
    }

    public int totalSeats()
    {
        return buses.stream()
                .map(Bus::getSeats)
                .reduce(0, Integer::sum);
    }

    public void addSpares(List<String> numbers) 
    {
        Objects.requireNonNull(numbers, "numbers must not be null");
        List<Bus> spares = numbers.stream()
                .map(Bus::new)
                .toList();
        buses.addAll(spares);
    }
}