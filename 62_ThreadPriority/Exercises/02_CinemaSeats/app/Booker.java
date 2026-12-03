package app;

public class Booker implements Runnable {
    private final BoxOffice boxOffice;
    private final int tries;
    private final StringBuffer log;
    private final char letter;
    private final Object countLock = new Object();
    private int seatsGot;

    public Booker(BoxOffice boxOffice, int tries, StringBuffer log, char letter) {
        if (boxOffice == null) {
            throw new IllegalArgumentException("BoxOffice cannot be null");
        }
        if (tries < 0) {
            throw new IllegalArgumentException("Tries cannot be negative");
        }
        if (log == null) {
            throw new IllegalArgumentException("Log cannot be null");
        }
        this.boxOffice = boxOffice;
        this.tries = tries;
        this.log = log;
        this.letter = letter;
    }

    @Override
    public void run() {
        for (int i = 0; i < tries; i++) {
            if (boxOffice.bookSeat()) {
                log.append(letter);
                synchronized (countLock) {
                    seatsGot++;
                }
            }
        }
    }

    public int getSeatsGot() {
        synchronized (countLock) {
            return seatsGot;
        }
    }
}