import java.util.ArrayList;
import java.util.List;

class GecersizAgirlikException extends RuntimeException {
    public GecersizAgirlikException(String m) { super(m); }
}

class KargoKapasiteException extends RuntimeException {
    public KargoKapasiteException(String m) { super(m); }
}

class TakipNoBulunamadiException extends RuntimeException {
    private final String takipNo;
    public TakipNoBulunamadiException(String mesaj, String takipNo) {
        super(mesaj + " (takipNo=" + takipNo + ")");
        this.takipNo = takipNo;
    }
    public String getTakipNo() { return takipNo; }
}

abstract class Gonderi {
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

class Zarf extends Gonderi {
    private int sayfaAdet;
    public Zarf(String TakipNo, String AliciAdi, double Agirlik, int sayfaAdet) {
        super(TakipNo, AliciAdi, Agirlik);
        if (sayfaAdet < 1 || sayfaAdet > 50)
            throw new IllegalArgumentException("SayfaAdet 1-50 arasi olmali");
        this.sayfaAdet = sayfaAdet;
    }
    public int getSayfaAdet() { return sayfaAdet; }
    @Override
    public double Hesapla() {
        double ucret = 75.0 * getAgirlik();
        if (sayfaAdet > 44) ucret = ucret * 1.25;
        return ucret;
    }
}

class Koli extends Gonderi {
    private int adet;
    public Koli(String TakipNo, String AliciAdi, double Agirlik, int adet) {
        super(TakipNo, AliciAdi, Agirlik);
        if (adet < 1) throw new IllegalArgumentException("Adet 1 veya daha buyuk olmali");
        this.adet = adet;
    }
    public int getAdet() { return adet; }
    @Override
    public double Hesapla() { return 75.0 * getAgirlik() * adet; }
}

interface IVergiHesaplayici {
    double hesapla(Gonderi gonderi);
}

class StandartVergi implements IVergiHesaplayici {
    @Override
    public double hesapla(Gonderi gonderi) { return gonderi.Hesapla(); }
}

class EkspresVergi implements IVergiHesaplayici {
    @Override
    public double hesapla(Gonderi gonderi) { return gonderi.Hesapla() * 1.5; }
}

class KargoSubesi {
    public static final int KAPASITE = 65;
    private final List<Gonderi> gonderiler = new ArrayList<>();
    private IVergiHesaplayici vergiHesaplayici = new StandartVergi();

    public void setVergiHesaplayici(IVergiHesaplayici v) { this.vergiHesaplayici = v; }

    public void GonderiKabul(Gonderi gonderi) {
        if (gonderiler.size() >= KAPASITE)
            throw new KargoKapasiteException("Sube kapasitesi doldu: " + KAPASITE);
        for (Gonderi g : gonderiler)
            if (g.getTakipNo().equals(gonderi.getTakipNo()))
                throw new IllegalArgumentException("TakipNo zaten var: " + gonderi.getTakipNo());
        gonderiler.add(gonderi);
    }

    public List<Gonderi> getGonderiler() { return gonderiler; }

    public double toplamUcret() {
        double toplam = 0;
        for (Gonderi g : gonderiler) toplam += vergiHesaplayici.hesapla(g);
        return toplam;
    }

    public Gonderi TakipNoIleBul(String takipNo) {
        for (Gonderi g : gonderiler)
            if (g.getTakipNo().equals(takipNo)) return g;
        throw new TakipNoBulunamadiException("TakipNo bulunamadi", takipNo);
    }

    public void TeslimEt(String takipNo) {
        Gonderi g = TakipNoIleBul(takipNo);
        gonderiler.remove(g);
    }

    public void listele() {
        for (Gonderi g : gonderiler)
            System.out.println(g + " -> Ucret=" + vergiHesaplayici.hesapla(g));
    }
}

public class Main {
    public static void main(String[] args) {
        KargoSubesi sube = new KargoSubesi();

        sube.GonderiKabul(new Zarf("T1", "Ali", 0.5, 10));
        sube.GonderiKabul(new Zarf("T2", "Veli", 1.2, 45));
        sube.GonderiKabul(new Zarf("T3", "Ayse", 2.0, 50));
        sube.GonderiKabul(new Koli("T4", "Mehmet", 3.0, 2));
        sube.GonderiKabul(new Koli("T5", "Fatma", 4.6, 1));
        sube.GonderiKabul(new Koli("T6", "Hasan", 5.0, 3));
        sube.GonderiKabul(new Zarf("T7", "Huseyin", 0.8, 5));
        sube.GonderiKabul(new Koli("T8", "Zeynep", 6.0, 1));

        System.out.println("--- Gonderiler ---");
        sube.listele();
        System.out.println("Toplam Ucret = " + sube.toplamUcret());

        try {
            sube.GonderiKabul(new Zarf("T9", "X", 8.0, 10));
        } catch (GecersizAgirlikException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }

        sube.setVergiHesaplayici(new EkspresVergi());
        System.out.println("Ekspres Toplam = " + sube.toplamUcret());

        try {
            sube.TakipNoIleBul("YOK");
        } catch (TakipNoBulunamadiException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }

        sube.TeslimEt("T1");
        System.out.println("T1 teslim edildi. Kalan = " + sube.getGonderiler().size());
    }
}
