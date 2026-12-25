package kargo;

import java.util.ArrayList;
import java.util.List;

public class KargoSubesi {
    public static final int KAPASITE = 65;
    private final List<Gonderi> gonderiler = new ArrayList<>();
    private IVergiHesaplayici vergiHesaplayici = new StandartVergi();

    public void setVergiHesaplayici(IVergiHesaplayici vergiHesaplayici) {
        this.vergiHesaplayici = vergiHesaplayici;
    }

    public void GonderiKabul(Gonderi gonderi) {
        if (gonderiler.size() >= KAPASITE)
            throw new KargoKapasiteException("Sube kapasitesi doldu: " + KAPASITE);
        for (Gonderi g : gonderiler) {
            if (g.getTakipNo().equals(gonderi.getTakipNo()))
                throw new IllegalArgumentException("TakipNo zaten var: " + gonderi.getTakipNo());
        }
        gonderiler.add(gonderi);
    }

    public List<Gonderi> getGonderiler() {
        return gonderiler;
    }

    public double toplamUcret() {
        double toplam = 0;
        for (Gonderi g : gonderiler)
            toplam += vergiHesaplayici.hesapla(g);
        return toplam;
    }

    public Gonderi TakipNoIleBul(String takipNo) {
        for (Gonderi g : gonderiler)
            if (g.getTakipNo().equals(takipNo))
                return g;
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
