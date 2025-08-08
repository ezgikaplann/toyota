package com.hastane.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "hasta")
public class Hasta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "İsim boş olamaz")
    @Column(name = "isim", nullable = false)
    private String isim;

    @NotBlank(message = "Soyisim boş olamaz")
    @Column(name = "soyisim", nullable = false)
    private String soyisim;

    @Column(name = "telefon")
    private String telefon;

    @Column(name = "email")
    private String email;

    @Column(name = "tc_kimlik")
    private String tcKimlik;

    // Constructors
    public Hasta() {}

    public Hasta(String isim, String soyisim, String telefon, String email, String tcKimlik) {
        this.isim = isim;
        this.soyisim = soyisim;
        this.telefon = telefon;
        this.email = email;
        this.tcKimlik = tcKimlik;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getSoyisim() {
        return soyisim;
    }

    public void setSoyisim(String soyisim) {
        this.soyisim = soyisim;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTcKimlik() {
        return tcKimlik;
    }

    public void setTcKimlik(String tcKimlik) {
        this.tcKimlik = tcKimlik;
    }

    public String getTamIsim() {
        return this.isim + " " + this.soyisim;
    }

    @Override
    public String toString() {
        return "Hasta{" +
                "id=" + id +
                ", isim='" + isim + '\'' +
                ", soyisim='" + soyisim + '\'' +
                ", telefon='" + telefon + '\'' +
                ", email='" + email + '\'' +
                ", tcKimlik='" + tcKimlik + '\'' +
                '}';
    }
}
