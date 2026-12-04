package app;
public class Main
{
    public static void main(String[] args) 
    {
        Clinic clinic = new Clinic();

        System.out.println("Ravi at D2 10:00: " + clinic.book(new Slot(2, 10), "Ravi"));
        System.out.println("asha at D1 14:00: " + clinic.book(new Slot(1, 14), "asha"));
        System.out.println("Meena at D1 9:00: " + clinic.book(new Slot(1, 9), "Meena"));
        System.out.println("Kiran at D2 10:00: " + clinic.book(new Slot(2, 10), "Kiran"));
        System.out.println("Schedule: " + clinic.schedule());

        System.out.println("Asha at D3 9:00: " + clinic.book(new Slot(3, 9), "Asha"));
        System.out.println("zoya at D2 15:00: " + clinic.book(new Slot(2, 15), "zoya"));
        System.out.println("Patients: " + clinic.patients());
    }
}