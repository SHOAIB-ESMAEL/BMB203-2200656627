# BMB203 – Kargo Takip Sistemi

**Öğrenci:** SHOAIB ESMAEL
**Öğrenci No:** 2200656627
**Ders:** BMB203 – Nesneye Yönelik Programlama
**Dil:** Java 21+

## Nasıl Çalıştırılır

    javac -d out src/kargo/*.java
    java -cp out kargo.Main

## Main Çıktısı

    --- Gonderiler ---
    Zarf[TakipNo=T1, AliciAdi=Ali, Agirlik=0.5] Zarf[sayfa=10] -> Ucret=37.5
    Zarf[TakipNo=T2, AliciAdi=Veli, Agirlik=1.2] Zarf[sayfa=45] -> Ucret=112.5
    Zarf[TakipNo=T3, AliciAdi=Ayse, Agirlik=2.0] Zarf[sayfa=50] -> Ucret=187.5
    Koli[TakipNo=T4, AliciAdi=Mehmet, Agirlik=3.0] Koli[adet=2] -> Ucret=450.0
    Koli[TakipNo=T5, AliciAdi=Fatma, Agirlik=4.6] Koli[adet=1] -> Ucret=345.0
    Koli[TakipNo=T6, AliciAdi=Hasan, Agirlik=5.0] Koli[adet=3] -> Ucret=1125.0
    Zarf[TakipNo=T7, AliciAdi=Huseyin, Agirlik=0.8] Zarf[sayfa=5] -> Ucret=60.0
    Koli[TakipNo=T8, AliciAdi=Zeynep, Agirlik=6.0] Koli[adet=1] -> Ucret=450.0
    Toplam Ucret = 2767.5
    Beklenen hata: Agirlik 0-7 kg arasi olmali: 8.0
    Ekspres Toplam = 4151.25
    Beklenen hata: TakipNo bulunamadi (takipNo=YOK)
    T1 teslim edildi. Kalan = 7

## Tasarım Soruları

1. Gonderi abstract çünkü ortak alanlar var ama Hesapla() farklı. IVergiHesaplayici interface çünkü strateji değiştirilebilir.
2. Invariant'lar: constructor, setter, GonderiKabul (kapasite 65), TeslimEt (çift teslim), Hesapla (kg > 0), GecersizAgirlikException, KargoKapasiteException, TakipNoBulunamadiException.
3. Yeni alt tür için sadece YeniTip.java eklenir. KargoSubesi ve Siralayici değişmez.

## Yapay Zeka Beyanı

Bu ödevde Claude (Anthropic) tasarım öğrenimi ve hata ayıklama için kullanıldı. Tüm kod tarafımdan yazıldı ve anlaşıldı.
