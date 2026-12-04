package app;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Clinic
{
    private final Map<Slot, String> bookings = new TreeMap<>();

    public boolean book(Slot slot, String patientName)
    {
        Objects.requireNonNull(slot, "slot must not be null");
        Objects.requireNonNull(patientName, "patientName must not be null");
        return bookings.putIfAbsent(slot, patientName) == null;
    }

    public Map<Slot, String> schedule()
    {
        return new TreeMap<>(bookings);
    }

    public Set<String> patients()
    {
        Comparator<String> ignoreCaseOrder = (first, second) -> first.compareToIgnoreCase(second);
        Set<String> names = new TreeSet<>(ignoreCaseOrder);
        names.addAll(bookings.values());
        return names;
    }
}