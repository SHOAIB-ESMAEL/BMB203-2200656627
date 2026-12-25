package kargo;

public class EkspresVergi implements IVergiHesaplayici {
    @Override
    public double hesapla(Gonderi gonderi) {
        return gonderi.Hesapla() * 1.5;
    }
}
