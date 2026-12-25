package kargo;

public class Main {
    public static void main(String[] args) {
        KargoSubesi sube = new KargoSubesi();

        // 1) 8 gonderi ekle
        sube.GonderiKabul(new Zarf("T1", "Ali", 0.5, 10));
        sube.GonderiKabul(new Zarf("T2", "Veli", 1.2, 45));
        sube.GonderiKabul(new Zarf("T3", "Ayse", 2.0, 50));
        sube.GonderiKabul(new Koli("T4", "Mehmet", 3.0, 2));
        sube.GonderiKabul(new Koli("T5", "Fatma", 4.6, 1));
        sube.GonderiKabul(new Koli("T6", "Hasan", 5.0, 3));
        sube.GonderiKabul(new Zarf("T7", "Huseyin", 0.8, 5));
        sube.GonderiKabul(new Koli("T8", "Zeynep", 6.0, 1));

        // 2) Listele + toplam
        System.out.println("--- Gonderiler ---");
        sube.listele();
        System.out.println("Toplam Ucret = " + sube.toplamUcret());

        // 3) Gecersiz agirlik
        try {
            sube.GonderiKabul(new Zarf("T9", "X", 8.0, 10));
        } catch (GecersizAgirlikException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }

        // 4) Strateji degistir
        sube.setVergiHesaplayici(new EkspresVergi());
        System.out.println("Ekspres Toplam = " + sube.toplamUcret());

        // 5) Olmayan takip no
        try {
            sube.TakipNoIleBul("YOK");
        } catch (TakipNoBulunamadiException e) {
            System.out.println("Beklenen hata: " + e.getMessage());
        }

        // 6) Teslim et
        sube.TeslimEt("T1");
        System.out.println("T1 teslim edildi. Kalan = " + sube.getGonderiler().size());
    }
}
