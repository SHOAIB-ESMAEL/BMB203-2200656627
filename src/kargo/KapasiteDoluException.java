package kargo;

public class KapasiteDoluException extends RuntimeException {
    private final int kapasite;

    public KapasiteDoluException(String mesaj, int kapasite) {
        super(mesaj + " (kapasite=" + kapasite + ")");
        this.kapasite = kapasite;
    }

    public int getKapasite() { return kapasite; }
}