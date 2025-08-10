📚 Kütüphane Yönetim Sistemi (Java Console App)
Bu proje, Java kullanılarak geliştirilmiş basit bir konsol tabanlı Kütüphane Yönetim Sistemidir.
Kullanıcı, terminal üzerinden kitap ekleme, listeleme, arama, ödünç alma ve iade işlemlerini gerçekleştirebilir.


Özellikler
📖 Yeni kitap ekleme: Kullanıcı başlık ve yazar bilgisi girerek yeni kitap ekleyebilir.

📋 Tüm kitapları listeleme: Kütüphanedeki tüm kitaplar ekrana yazdırılır.

🔍 Kitap arama: Başlığa göre kitap araması yapılabilir.

📦 Kitap ödünç alma: Kullanıcı, kütüphanedeki kitaplardan birini ödünç alabilir.

⚠️ Ödünç kontrolü: Zaten ödünç alınmış kitap tekrar ödünç verilemez.

↩️ Kitap iade etme: Kullanıcı ödünç aldığı kitabı iade edebilir.

🚪 Çıkış: Kullanıcı menüden çıkış yapabilir.


Dosya Yapısı
bash
Kopyala
Düzenle

├── Book.java        # Kitap sınıfı
├── Library.java     # Kütüphane işlemlerini yöneten sınıf
└── MainApp.java     # Ana çalışma sınıfı (menü ve kullanıcı etkileşimi)

Kurulum ve Çalıştırma
Projeyi klonla / indir

bash
Kopyala
Düzenle
git clone <repo-link>
veya dosyaları manuel indir.

IntelliJ IDEA ile aç

src klasörünü proje olarak aç.

Java SDK (JDK 17 veya üstü) yüklü olmalı.

Çalıştır

MainApp.java dosyasını sağ tıkla → Run 'MainApp.main()' seç.


Kullanım Örneği
Program başlatıldığında menü şöyle görünür:

markdown
Kopyala
Düzenle
Kütüphane Yönetim Sistemine Hoş Geldiniz!
Lütfen bir seçenek seçin:
1. Yeni bir kitap ekleyin
2. Tüm kitapları görüntüle
3. Başlığa göre kitap arayın
4. Bir kitap ödünç alın
5. Bir kitabı iade edin
6. Çıkış
   Seçiminizi girin:

Örnek işlem akışı:

yaml
Kopyala
Düzenle
Seçiminizi girin: 2
Kitap: Suç ve Ceza | Yazar: Fyodor Dostoyevski
Kitap: Sefiller | Yazar: Victor Hugo
...


Notlar
Library sınıfında başlangıçta 10 adet kitap otomatik olarak eklenmiştir.

Arama işlemi büyük/küçük harf duyarsız yapılır.

Yanlış girişlerde kullanıcı uyarılır.

