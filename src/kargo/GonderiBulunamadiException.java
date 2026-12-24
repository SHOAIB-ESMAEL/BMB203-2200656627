package kargo;

public class GonderiBulunamadiException extends Exception {
    private final int id;

    public GonderiBulunamadiException(String mesaj, int id) {
        super(mesaj + " (id=" + id + ")");
        this.id = id;
    }

    public int getId() { return id; }
}