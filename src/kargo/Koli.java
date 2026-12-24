package kargo;

public class Koli extends Gondri {
    private int desi;

    public Koli(String takipNo, String aliciAd, int desi) {
        super(takipNo, aliciAd);
        if (desi < 1 || desi > 80)
            throw new IllegalArgumentException("Desi 1-80 arasi olmali");
        this.desi = desi;
    }

    public int getDesi() { return desi; }

    @Override
    public double Hesapla(int kg) {
        if (kg <= 0)
            throw new IllegalArgumentException("kg pozitif olmali");
        return 75.0 * kg * 1.0;
    }

    @Override
    public String toString() {
        return super.toString() + " Koli[desi=" + desi + "]";
    }
}