package kargo;

public class SabitKdv implements IVergiHesaplayici {
    public static final double ORAN = 0.01;

    @Override
    public double VergiliTutar(double tutar) {
        return tutar * (1 + ORAN);
    }
}