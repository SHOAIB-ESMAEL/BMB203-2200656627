package kargo;

import java.util.*;

public class KargoSubesi {
    public static final int KAPASITE = 65;
    public static final int ESIK_GUN = 7;

    private final List<Gondri> gonderiler = new ArrayList<>();
    private final Set<Integer> teslimEdilen = new HashSet<>();
    private IVergiHesaplayici vergiHesaplayici;

    public KargoSubesi(IVergiHesaplayici vergi) {
        if (vergi == null)
            throw new IllegalArgumentException("VergiHesaplayici null olamaz");
        this.vergiHesaplayici = vergi;
    }

    public void setVergiHesaplayici(IVergiHesaplayici vergi) {
        this.vergiHesaplayici = vergi;
    }

    public void GonderiKabul(Gondri g) {
        if (gonderiler.size() >= KAPASITE)
            throw new KapasiteDoluException("Kapasite dolu", KAPASITE);
        gonderiler.add(g);
    }

    public double TeslimEt(int id, int gun) throws Exception {
        Gondri g = gonderiler.stream()
                .filter(x -> x.getId() == id)
                .findFirst()
                .orElseThrow(() -> new GonderiBulunamadiException("Gonderi bulunamadi", id));

        if (teslimEdilen.contains(id))
            throw new IllegalStateException("Zaten teslim edildi");

        if (gun > ESIK_GUN)
            throw new SevkiyatGecikmeException("Sevkiyat gecikti", gun);

        teslimEdilen.add(id);
        return vergiHesaplayici.VergiliTutar(g.Hesapla(gun));
    }

    public List<Gondri> getGonderiler() {
        return Collections.unmodifiableList(gonderiler);
    }

    public List<Gondri> siralaTutaraGore(int kg) {
        List<Gondri> kopya = new ArrayList<>(gonderiler);
        kopya.sort(new Siralayici(kg));
        return kopya;
    }

    public double toplamUcret(int kg) {
        return gonderiler.stream()
                .mapToDouble(g -> vergiHesaplayici.VergiliTutar(g.Hesapla(kg)))
                .sum();
    }
}