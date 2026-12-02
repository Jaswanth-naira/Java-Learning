package app;
public class Main 
{
    public static void main(String[] args)
    {
        System.out.println("Main running on: " + Thread.currentThread().getName());
        Oven ovenA = new Oven("Oven A", 3);
        ovenA.run();
        ovenA.start();
        Oven ovenB = new Oven("Oven B", 2);
        ovenB.start();
        System.out.println("All ovens started");
    }
}