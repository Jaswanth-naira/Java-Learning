package app;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class PhoneBook
{
    private final List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact)
    {
        Objects.requireNonNull(contact, "contact must not be null");
        contacts.removeIf(existing -> existing.getName().equalsIgnoreCase(contact.getName()));
        contacts.add(contact);
    }

    public Optional<Contact> findContact(String name)
    {
        return contacts.stream()
                .filter(contact -> contact.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public Optional<String> findPhone(String name)
    {
        return findContact(name).map(Contact::getPhone);
    }

    public int importLines(List<String> lines)
    {
        Objects.requireNonNull(lines, "lines must not be null");
        List<Contact> validContacts = lines.stream()
                .map(Contact::parse)
                .flatMap(Optional::stream)
                .toList();
        validContacts.forEach(this::addContact);
        return validContacts.size();
    }

    public List<String> names()
    {
        return contacts.stream()
                .map(Contact::getName)
                .sorted(String::compareToIgnoreCase)
                .toList();
    }
}