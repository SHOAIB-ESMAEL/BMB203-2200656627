package kargo;

public class StandartVergi implements IVergiHesaplayici {
    @Override
    public double hesapla(Gonderi gonderi) {
        return gonderi.Hesapla();
    }
}
