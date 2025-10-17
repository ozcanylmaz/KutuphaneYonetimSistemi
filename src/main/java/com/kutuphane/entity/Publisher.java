package com.kutuphane.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "publishers")
public class Publisher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "establishment_year")
    private Integer establishmentYear;

    @Column(name = "address")
    private String address;

    // İlişki Alanı (One-to-Many)
    @OneToMany(mappedBy = "publisher",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Book> books;

    // Constructor (Boş)
    public Publisher() {
    }

    // Constructor (Dolu)
    public Publisher(String name, Integer establishmentYear, String address) {
        this.name = name;
        this.establishmentYear = establishmentYear;
        this.address = address;
    }

    // ===================================
    // GETTER ve SETTER METOTLARI
    // ===================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getEstablishmentYear() {
        return establishmentYear;
    }

    public void setEstablishmentYear(Integer establishmentYear) {
        this.establishmentYear = establishmentYear;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}