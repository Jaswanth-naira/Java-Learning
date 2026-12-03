package app;

public class Main {
    private static final int CINEMA_SEATS = 50000;
    private static final int CINEMA_BOOKER_TRIES = 40000;
    private static final int THEATRE_SEATS = 30000;
    private static final int KIOSK_TRIES = 20000;

    public static void main(String[] args) throws InterruptedException {
        BoxOffice cinema = new BoxOffice(CINEMA_SEATS);

        StringBuffer cinemaLog = new StringBuffer();
        Booker online = new Booker(cinema, CINEMA_BOOKER_TRIES, cinemaLog, 'O');
        Booker counter = new Booker(cinema, CINEMA_BOOKER_TRIES, cinemaLog, 'C');

        Thread onlineThread = new Thread(online, "Online");
        Thread counterThread = new Thread(counter, "Counter");

        onlineThread.start();
        counterThread.start();

        onlineThread.join();
        counterThread.join();

        int onlineGot = online.getSeatsGot();
        int counterGot = counter.getSeatsGot();
        int totalSold = onlineGot + counterGot;

        System.out.println("Online got: " + onlineGot);
        System.out.println("Counter got: " + counterGot);
        System.out.println("Total sold: " + totalSold);
        System.out.println("Seats left: " + cinema.getSeatsLeft());

        BoxOffice theatre = new BoxOffice(THEATRE_SEATS);
        StringBuffer theatreLog = new StringBuffer();
        Booker kiosk = new Booker(theatre, KIOSK_TRIES, theatreLog, 'K');

        Thread kioskThread1 = new Thread(kiosk, "Kiosk 1");
        Thread kioskThread2 = new Thread(kiosk, "Kiosk 2");

        kioskThread1.start();
        kioskThread2.start();

        kioskThread1.join();
        kioskThread2.join();

        System.out.println("Kiosk got: " + kiosk.getSeatsGot());
        System.out.println("Theatre seats left: " + theatre.getSeatsLeft());
        System.out.println("Cinema log length: " + cinemaLog.length());
        System.out.println("Theatre log length: " + theatreLog.length());
    }
}