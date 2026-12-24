\# BMB203 – Kargo Takip Sistemi



\*\*Öğrenci:\*\* SHOAIB ESMAEL

\*\*Öğrenci No:\*\* 2200656627

\*\*Ders:\*\* BMB203 – Nesneye Yönelik Programlama

\*\*Dil:\*\* Java 21+



\## Nasıl Çalıştırılır

javac -d out src/kargo/\*.java

java -cp out kargo.Main



\## Main Çıktısı

(buraya Main çıktısını yapıştır)



\## Tasarım Soruları

1\. Gondri abstract çünkü ortak alanlar var ama Hesapla farklı. IVergiHesaplayici interface çünkü strateji değiştirilebilir.

2\. Invariant'lar: constructor, setter, GonderiKabul (kapasite 65), TeslimEt (çift teslim), Hesapla (kg>0).

3\. Yeni alt tür için sadece YeniTip.java eklenir. KargoSubesi ve Siralayici değişmez.



\## Yapay Zeka Beyanı

Bu ödevde Claude (Anthropic) tasarım öğrenimi ve hata ayıklama için kullanıldı. Tüm kod tarafımdan yazıldı ve anlaşıldı.

