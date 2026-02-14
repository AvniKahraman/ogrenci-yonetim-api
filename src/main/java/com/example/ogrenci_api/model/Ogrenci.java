package com.example.ogrenci_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ogrenciler")
public class Ogrenci {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    private int yas;

    private String bolum;

    @Column(unique = true)
    private String email;

    // Boş constructor (ZORUNLU!)
    public Ogrenci() {
    }

    // Parametreli constructor
    public Ogrenci(String ad, String soyad, int yas, String bolum, String email) {
        this.ad = ad;
        this.soyad = soyad;
        this.yas = yas;
        this.bolum = bolum;
        this.email = email;
    }

    // Getter ve Setter'lar
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }

    public String getBolum() {
        return bolum;
    }

    public void setBolum(String bolum) {
        this.bolum = bolum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}