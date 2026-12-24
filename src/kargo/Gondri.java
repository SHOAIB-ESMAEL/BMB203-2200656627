package kargo;

public abstract class Gondri {
    private static int sayac = 0;
    private final int id;
    private String takipNo;
    private String aliciAd;

    public Gondri(String takipNo, String aliciAd) {
        if (takipNo == null || takipNo.isBlank())
            throw new IllegalArgumentException("TakipNo bos olamaz");
        if (aliciAd == null || aliciAd.isBlank())
            throw new IllegalArgumentException("AliciAd bos olamaz");
        this.id = ++sayac;
        this.takipNo = takipNo;
        this.aliciAd = aliciAd;
    }

    public int getId() {
        return id;
    }

    public String getTakipNo() {
        return takipNo;
    }

    public String getAliciAd() {
        return aliciAd;
    }

    public abstract double Hesapla(int kg);

    @Override
    public String toString() {
        return String.format("#%d %s (alici: %s)", id, takipNo, aliciAd);
    }
}