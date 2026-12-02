package app;

import java.util.Scanner;

public class OrderReader implements AutoCloseable {
    private final Scanner scanner;

    public OrderReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readText() {
        return scanner.nextLine();
    }

    public boolean hasCups() {
        return scanner.hasNextInt();
    }

    public int readCups() {
        int cups = scanner.nextInt();
        scanner.nextLine();
        return cups;
    }

    @Override
    public void close(){
        scanner.close();
    }
}