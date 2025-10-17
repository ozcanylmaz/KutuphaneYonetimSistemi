// DOSYA ADI: Author.java
package com.kutuphane.entity; // Bu paketin başında olmalı!

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "birth_date")
    private Integer birthDate;

    @Column(name = "country")
    private String country;

    // İlişki Alanı
    @OneToMany(mappedBy = "author",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Book> books;

    // **ÖNEMLİ:** Getter ve Setter metotlarını eklemelisiniz!
    // IntelliJ'de genellikle sağ tıklayıp "Generate" (veya Alt+Insert) ile otomatik oluşturabilirsiniz.

    // Örnek bir Getter ve Setter yapısı:
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    // ... Diğer alanlar için de aynısı yapılacak.
}