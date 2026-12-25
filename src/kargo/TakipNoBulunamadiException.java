package kargo;

public class TakipNoBulunamadiException extends RuntimeException {
    private final String takipNo;

    public TakipNoBulunamadiException(String mesaj, String takipNo) {
        super(mesaj + " (takipNo=" + takipNo + ")");
        this.takipNo = takipNo;
    }

    public String getTakipNo() { return takipNo; }
}
