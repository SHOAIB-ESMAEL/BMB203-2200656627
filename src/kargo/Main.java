package kargo;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BMB203 Kargo Takip Sistemi ===\n");

        // 1. KargoSubesi kapasite 65 + VergiMuaf
        IVergiHesaplayici muaf = new VergiMuaf("BELGE-001");
        KargoSubesi sube = new KargoSubesi(muaf);
        System.out.println("1. Sube olusturuldu (kapasite=" + KargoSubesi.KAPASITE + ", strateji=VergiMuaf)");

        // 2. 11 gonderi (en az 2 her türden)
        System.out.println("\n2. Gonderiler ekleniyor...");
        Zarf z1 = new Zarf("T1", "Ali", 10);
        Zarf z2 = new Zarf("T2", "Veli", 45);
        Zarf z3 = new Zarf("T3", "Can", 20);
        Koli k1 = new Koli("T4", "Deniz", 5);
        Koli k2 = new Koli("T5", "Ece", 10);
        Koli k3 = new Koli("T6", "Fatih", 15);
        Sogutucu s1 = new Sogutucu("T7", "Gizem", 2);
        Sogutucu s2 = new Sogutucu("T8", "Hakan", 4);
        Sogutucu s3 = new Sogutucu("T9", "Ilker", 0);
        Zarf z4 = new Zarf("T10", "Jale", 8);
        Koli k4 = new Koli("T11", "Kemal", 3);

        Gondri[] hepsi = {z1,z2,z3,k1,k2,k3,s1,s2,s3,z4,k4};
        for (Gondri g : hepsi) {
            sube.GonderiKabul(g);
            System.out.println("   Eklendi: " + g);
        }

        // 3. Zarf sayfa=45, 8 gün, 2 kg
        System.out.println("\n3. Zarf (SayfaAdet=45 > 44) hesabi (2 kg):");
        System.out.printf("   Temel=%.2f, Ek%%25 sonrasi=%.2f%n", 75.0*2*1.0, z2.Hesapla(2));
        System.out.println("   (sayfa > 44 -> +%25 uygulandi)");

        // 4. Kural ihlali: kg <= 0
        System.out.println("\n4. Kural ihlali denemesi (kg=0):");
        try {
            z1.Hesapla(0);
        } catch (IllegalArgumentException e) {
            System.out.println("   Hata yakalandi: " + e.getMessage());
        }

        // 5. GonderiBulunamadiException
        System.out.println("\n5. GonderiBulunamadiException denemesi (id=999):");
        try {
            sube.TeslimEt(999, 3);
        } catch (Exception e) {
            System.out.println("   Hata yakalandi: " + e.getMessage());
        }
        System.out.println("   Program devam ediyor...");

        // 6. Strateji değiştir -> KademeliVergi, Koli 4 kg
        System.out.println("\n6. Strateji degistiriliyor -> KademeliVergi");
        sube.setVergiHesaplayici(new KademeliVergi());
        double k1Temel = k1.Hesapla(4);
        double k1Vergili = new KademeliVergi().VergiliTutar(k1Temel);
        System.out.printf("   Koli 4 kg: temel=%.2f, KademeliVergi sonrasi=%.2f%n", k1Temel, k1Vergili);

        // 7. Iki kaydi teslim et, listele
        System.out.println("\n7. Teslim islemleri:");
        try {
            sube.TeslimEt(z1.getId(), 3);
            sube.TeslimEt(k1.getId(), 5);
            System.out.println("   Iki gonderi teslim edildi.");
        } catch (Exception e) {
            System.out.println("   Hata: " + e.getMessage());
        }

        System.out.println("\n   Tum gonderiler:");
        for (Gondri g : sube.getGonderiler()) {
            System.out.println("   - " + g);
        }
        System.out.printf("   Toplam ucret (4 kg varsayim): %.2f TL%n", sube.toplamUcret(4));

        // 8. Ek görevler: Para + Sirala
        System.out.println("\n8. Ek gorevler:");
        Para p1 = new Para(100, "TRY");
        Para p2 = new Para(50, "TRY");
        System.out.println("   Para topla: " + p1.topla(p2));

        System.out.println("   Tutara gore sirali (4 kg):");
        for (Gondri g : sube.siralaTutaraGore(4)) {
            System.out.printf("     %.2f - %s%n", g.Hesapla(4), g);
        }
    }
}