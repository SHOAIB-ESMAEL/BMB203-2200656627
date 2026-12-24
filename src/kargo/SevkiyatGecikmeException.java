package kargo;

public class SevkiyatGecikmeException extends Exception {
    private final int gun;

    public SevkiyatGecikmeException(String mesaj, int gun) {
        super(mesaj + " (gun=" + gun + ")");
        this.gun = gun;
    }

    public int getGun() { return gun; }
}