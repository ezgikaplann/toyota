package com.hastane.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "doktor")
public class Doktor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "İsim boş olamaz")
    @Column(name = "isim", nullable = false)
    private String isim;

    @NotBlank(message = "Soyisim boş olamaz")
    @Column(name = "soyisim", nullable = false)
    private String soyisim;

    @Column(name = "brans")
    private String brans;

    @OneToMany(mappedBy = "doktor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<MusaitlikTarihi> musaitlikTarihleri;

    // Constructors
    public Doktor() {}

    public Doktor(String isim, String soyisim, String brans) {
        this.isim = isim;
        this.soyisim = soyisim;
        this.brans = brans;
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

    public String getBrans() {
        return brans;
    }

    public void setBrans(String brans) {
        this.brans = brans;
    }

    public List<MusaitlikTarihi> getMusaitlikTarihleri() {
        return musaitlikTarihleri;
    }

    public void setMusaitlikTarihleri(List<MusaitlikTarihi> musaitlikTarihleri) {
        this.musaitlikTarihleri = musaitlikTarihleri;
    }

    public String getTamIsim() {
        return this.isim + " " + this.soyisim;
    }

    @Override
    public String toString() {
        return "Doktor{" +
                "id=" + id +
                ", isim='" + isim + '\'' +
                ", soyisim='" + soyisim + '\'' +
                ", brans='" + brans + '\'' +
                '}';
    }
}