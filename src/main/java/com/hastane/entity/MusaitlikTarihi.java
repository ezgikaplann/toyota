package com.hastane.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "musaitlik_tarihi")
public class MusaitlikTarihi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doktor_id", nullable = false)
    private Doktor doktor;

    @Column(name = "tarih", nullable = false)
    private LocalDate tarih;

    @Column(name = "baslangic_saati", nullable = false)
    private LocalTime baslangicSaati;

    @Column(name = "bitis_saati", nullable = false)
    private LocalTime bitisSaati;

    @Column(name = "musait", nullable = false)
    private Boolean musait = true;

    // Constructors
    public MusaitlikTarihi() {}

    public MusaitlikTarihi(Doktor doktor, LocalDate tarih, LocalTime baslangicSaati, LocalTime bitisSaati) {
        this.doktor = doktor;
        this.tarih = tarih;
        this.baslangicSaati = baslangicSaati;
        this.bitisSaati = bitisSaati;
        this.musait = true;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Doktor getDoktor() {
        return doktor;
    }

    public void setDoktor(Doktor doktor) {
        this.doktor = doktor;
    }

    public LocalDate getTarih() {
        return tarih;
    }

    public void setTarih(LocalDate tarih) {
        this.tarih = tarih;
    }

    public LocalTime getBaslangicSaati() {
        return baslangicSaati;
    }

    public void setBaslangicSaati(LocalTime baslangicSaati) {
        this.baslangicSaati = baslangicSaati;
    }

    public LocalTime getBitisSaati() {
        return bitisSaati;
    }

    public void setBitisSaati(LocalTime bitisSaati) {
        this.bitisSaati = bitisSaati;
    }

    public Boolean getMusait() {
        return musait;
    }

    public void setMusait(Boolean musait) {
        this.musait = musait;
    }

    @Override
    public String toString() {
        return "MusaitlikTarihi{" +
                "id=" + id +
                ", tarih=" + tarih +
                ", baslangicSaati=" + baslangicSaati +
                ", bitisSaati=" + bitisSaati +
                ", musait=" + musait +
                '}';
    }
}
