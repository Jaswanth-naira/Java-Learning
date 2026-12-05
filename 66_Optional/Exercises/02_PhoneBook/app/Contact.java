package app;
import java.util.Objects;
import java.util.Optional;

public final class Contact
{
    private final String name;
    private final String phone;

    public Contact(String name, String phone) 
    {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.phone = Objects.requireNonNull(phone, "phone must not be null");
    }

    public static Optional<Contact> parse(String line)
    {
        if (line == null)
        {
            return Optional.empty();
        }
        int colonIndex = line.indexOf(':');
        if (colonIndex < 0)
        {
            return Optional.empty();
        }
        String parsedName = line.substring(0, colonIndex).trim();
        String parsedPhone = line.substring(colonIndex + 1).trim();
        if (parsedName.isEmpty() || parsedPhone.isEmpty())
        {
            return Optional.empty();
        }
        return Optional.of(new Contact(parsedName, parsedPhone));
    }

    public String getName()
    {
        return name;
    }

    public String getPhone() 
    {
        return phone;
    }

    @Override
    public String toString() 
    {
        return name + " (" + phone + ")";
    }
}