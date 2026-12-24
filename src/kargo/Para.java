package kargo;

import java.util.Objects;

public final class Para {
    private final double tutar;
    private final String paraBirimi;

    public Para(double tutar, String paraBirimi) {
        if (paraBirimi == null || paraBirimi.isBlank())
            throw new IllegalArgumentException("ParaBirimi bos olamaz");
        this.tutar = tutar;
        this.paraBirimi = paraBirimi;
    }

    public double getTutar() { return tutar; }
    public String getParaBirimi() { return paraBirimi; }

    public Para topla(Para diger) {
        if (!this.paraBirimi.equals(diger.paraBirimi))
            throw new IllegalArgumentException(
                    "Farkli para birimleri toplanamaz: " + paraBirimi + " vs " + diger.paraBirimi);
        return new Para(this.tutar + diger.tutar, this.paraBirimi);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Para p)) return false;
        return Double.compare(p.tutar, tutar) == 0 && paraBirimi.equals(p.paraBirimi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tutar, paraBirimi);
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", tutar, paraBirimi);
    }
}