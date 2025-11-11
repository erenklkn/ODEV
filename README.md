 Rod Cutting Problem - Dynamic Programming

Bu proje, Rod Cutting (Çubuk Kesme Problemi) için Java kullanılarak geliştirilmiş bir dinamik programlama çözümü içerir. Amaç, çubuğu en uygun şekillerde keserek maksimum kazanç elde etmektir.

 Problem Tanımı

Rod Cutting problemi, uzunluğu *n* olan bir çubuğun; her uzunluk için verilen fiyatlara göre toplam kazancı en yüksek olacak şekilde parçalara ayrılmasını amaçlar.

Örnek:

 Çubuk uzunluğu: 4
 Fiyat listesi: {2, 5, 7, 8}

En iyi çözüm:

 Kesimler: 2 + 2
  Toplam kazanç: 10
 Kullanılan Yöntem

Bu projede **Dynamic Programming (DP)** yaklaşımı kullanılmıştır.

`dp[i]`: uzunluğu *i* olan çubuktan elde edilebilecek maksimum kazanç
 `cuts[i]`: bu kazancı elde etmek için ilk yapılması gereken kesim uzunluğu

Zaman karmaşıklığı: **O(n²)**

 Dosyalar

* **Main.java**: Kullanıcıdan veri alan ve Rod Cutting problemini çözen ana dosya.

 Programın Çalışma Adımları

1. Kullanıcıdan çubuğun uzunluğu alınır.
2. 1’den n’e kadar her uzunluk için fiyatlar girilir.
3. DP tablosu oluşturularak maksimum kazanç hesaplanır.
4. Çubuğun hangi uzunluklarda kesilmesi gerektiği geri takip edilerek ekrana yazdırılır.

Kullanılan Teknolojiler

Java (JDK 8+)

Scanner ile kullanıcıdan veri alma

Dynamic Programming yaklaşımı

