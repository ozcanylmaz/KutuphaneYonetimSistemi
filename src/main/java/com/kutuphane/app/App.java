// DOSYA YOLU: src/main/java/com/kutuphane/app/App.java

package com.kutuphane.app;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {

        EntityManagerFactory emf = null;

        try {
            System.out.println("Veritabanı bağlantısı başlatılıyor...");

            // persistence.xml dosyasındaki persistence-unit ismini kullanıyoruz.
            emf = Persistence.createEntityManagerFactory("kutuphanePU");

            System.out.println("Veritabanı bağlantısı başarılı! Tablolar kontrol edildi/oluşturuldu.");

        } catch (Exception e) {
            System.err.println("Veritabanı bağlantısında veya tablo oluşturmada HATA oluştu!");
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close(); // Kaynakları serbest bırak
            }
        }
    }
}