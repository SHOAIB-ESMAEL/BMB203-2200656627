package kargo;

public class Zarf extends Gondri {
    private int sayfaAdet;

    public Zarf(String takipNo, String aliciAd, int sayfaAdet) {
        super(takipNo, aliciAd);
        if (sayfaAdet < 1 || sayfaAdet > 50)
            throw new IllegalArgumentException("SayfaAdet 1-50 arasi olmali");
        this.sayfaAdet = sayfaAdet;
    }

    public int getSayfaAdet() { return sayfaAdet; }

    @Override
    public double Hesapla(int kg) {
        if (kg <= 0)
            throw new IllegalArgumentException("kg pozitif olmali");
        double ucret = 75.0 * kg * 1.0;
        if (sayfaAdet > 44)
            ucret = ucret * 1.25;
        return ucret;
    }

    @Override
    public String toString() {
        return super.toString() + " Zarf[sayfa=" + sayfaAdet + "]";
    }
}