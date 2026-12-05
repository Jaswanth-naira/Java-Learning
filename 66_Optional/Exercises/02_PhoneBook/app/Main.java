package app;
import java.util.List;

public class Main 
{
    public static void main(String[] args)
     {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.addContact(new Contact("Asha", "98450-11111"));
        phoneBook.addContact(new Contact("Ravi", "99001-22222"));
        phoneBook.addContact(new Contact("meena", "97400-33333"));

        System.out.println("Find ravi: " + phoneBook.findContact("ravi"));
        System.out.println("Meena's phone: " + phoneBook.findPhone("Meena").orElse("unknown"));
        System.out.println("Kiran's phone: " + phoneBook.findPhone("Kiran").orElse("unknown"));

        phoneBook.findContact("asha").ifPresent(contact -> System.out.println("Calling " + contact.getName()));
        phoneBook.findContact("kiran").ifPresent(contact -> System.out.println("Calling " + contact.getName()));

        List<String> lines = List.of("Kiran:96320-44444", "no colon here", "Zoya : 95910-55555", ":12345", "Hari:   ", "ravi:99001-99999");
        System.out.println("Imported: " + phoneBook.importLines(lines));
        System.out.println("Kiran's phone now: " + phoneBook.findPhone("Kiran").orElse("unknown"));
        System.out.println("Ravi's phone now: " + phoneBook.findPhone("Ravi").orElse("unknown"));
        System.out.println("Find zoya: " + phoneBook.findContact("zoya"));
        System.out.println("Names: " + phoneBook.names());
    }
}