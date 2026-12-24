package kargo;

public class KademeliVergi implements IVergiHesaplayici {
    public static final double ESIK = 300.0;
    public static final double DUSUK_ORAN = 0.01;
    public static final double YUKSEK_ORAN = 0.20;

    @Override
    public double VergiliTutar(double tutar) {
        if (tutar <= ESIK) return tutar * (1 + DUSUK_ORAN);
        double alt = ESIK * (1 + DUSUK_ORAN);
        double ust = (tutar - ESIK) * (1 + YUKSEK_ORAN);
        return alt + ust;
    }
}