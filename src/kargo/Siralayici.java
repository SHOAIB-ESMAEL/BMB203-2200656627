package kargo;

import java.util.Comparator;

public class Siralayici implements Comparator<Gondri> {
    private final int kg;

    public Siralayici(int kg) {
        if (kg <= 0) throw new IllegalArgumentException("kg pozitif olmali");
        this.kg = kg;
    }

    @Override
    public int compare(Gondri a, Gondri b) {
        double ua = a.Hesapla(kg);
        double ub = b.Hesapla(kg);
        return Double.compare(ub, ua);
    }
}