package app;
public class Main
{
    public static void main(String[] args)
    {
        OrderBook book = new OrderBook();

        book.addOrder("Vada");
        book.addOrder("Tea");
        book.addOrder("Idli");
        book.addOrder("Tea");
        book.addOrder("Dosa");

        System.out.println("Orders: " + book.orderCount());
        System.out.println("Order 1: " + book.orderAt(1));
        System.out.println("Order 5: " + book.orderAt(5));

        String order6 = book.orderAt(6);
        System.out.println("Order 6: " + (order6 == null ? "none" : order6));

        System.out.println("Cancelled order 2: " + book.cancel(2));
        System.out.println("Order 2 now: " + book.orderAt(2));
        System.out.println("Orders: " + book.orderCount());

        String cancelled0 = book.cancel(0);
        System.out.println("Cancelled order 0: " + (cancelled0 == null ? "none" : cancelled0));

        String firstRepeat1 = book.firstRepeat();
        System.out.println("First repeat: " + (firstRepeat1 == null ? "none" : firstRepeat1));

        book.addOrder("Idli");
        book.addOrder("Vada");

        String firstRepeat2 = book.firstRepeat();
        System.out.println("First repeat: " + (firstRepeat2 == null ? "none" : firstRepeat2));

        System.out.println("Items: " + book.distinctItems());
        System.out.println("Orders: " + book.orderCount());

        Integer oldDosa = book.setPrice("Dosa", 40);
        System.out.println("Old Dosa price: " + (oldDosa == null ? "none" : oldDosa));

        book.setPrice("Idli", 30);
        book.setPrice("Tea", 15);

        Integer oldTea = book.setPrice("Tea", 20);
        System.out.println("Old Tea price: " + (oldTea == null ? "none" : oldTea));

        System.out.println("Bill: " + book.billTotal());

        Integer oldVada = book.setPrice("Vada", 25);
        System.out.println("Old Vada price: " + (oldVada == null ? "none" : oldVada));

        System.out.println("Bill: " + book.billTotal());
    }
}