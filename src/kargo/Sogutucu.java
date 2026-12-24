package kargo;

public class Sogutucu extends Gondri {
    private int derece;

    public Sogutucu(String takipNo, String aliciAd, int derece) {
        super(takipNo, aliciAd);
        if (derece < -2 || derece > 8)
            throw new IllegalArgumentException("Derece -2 ile 8 arasi olmali");
        this.derece = derece;
    }

    public int getDerece() { return derece; }

    @Override
    public double Hesapla(int kg) {
        if (kg <= 0)
            throw new IllegalArgumentException("kg pozitif olmali");
        return 75.0 * kg * 2.0;
    }

    @Override
    public String toString() {
        return super.toString() + " Sogutucu[derece=" + derece + "]";
    }
}