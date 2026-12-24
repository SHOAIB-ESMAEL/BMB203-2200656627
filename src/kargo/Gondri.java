package kargo;

public abstract class Gonderi {
    private String TakipNo;
    private String AliciAdi;
    private double Agirlik;

    public Gonderi(String TakipNo, String AliciAdi, double Agirlik) {
        if (TakipNo == null || TakipNo.isBlank())
            throw new IllegalArgumentException("TakipNo bos olamaz");
        if (AliciAdi == null || AliciAdi.isBlank())
            throw new IllegalArgumentException("AliciAdi bos olamaz");
        if (Agirlik <= 0 || Agirlik > 7)
            throw new GecersizAgirlikException("Agirlik 0-7 kg arasi olmali: " + Agirlik);
        this.TakipNo = TakipNo;
        this.AliciAdi = AliciAdi;
        this.Agirlik = Agirlik;
    }

    public String getTakipNo() { return TakipNo; }
    public String getAliciAdi() { return AliciAdi; }
    public double getAgirlik() { return Agirlik; }

    public abstract double Hesapla();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[TakipNo=" + TakipNo
                + ", AliciAdi=" + AliciAdi + ", Agirlik=" + Agirlik + "]";
    }
}
