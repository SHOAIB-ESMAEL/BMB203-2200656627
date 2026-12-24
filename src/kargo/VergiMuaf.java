package kargo;

public class VergiMuaf implements IVergiHesaplayici {
    private final String belgeNo;

    public VergiMuaf(String belgeNo) {
        if (belgeNo == null || belgeNo.isBlank())
            throw new IllegalArgumentException("Muafiyet belge no zorunlu");
        this.belgeNo = belgeNo;
    }

    public String getBelgeNo() { return belgeNo; }

    @Override
    public double VergiliTutar(double tutar) {
        return tutar;
    }
}