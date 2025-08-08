package com.hastane.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "randevu")
public class Randevu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hasta_id", nullable = false)
    private Hasta hasta;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "doktor_id", nullable = false)
    private Doktor doktor;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "musaitlik_tarihi_id", nullable = false)
    private MusaitlikTarihi musaitlikTarihi;

    @Column(name = "randevu_tarihi", nullable = false)
    private LocalDate randevuTarihi;

    @Column(name = "randevu_saati", nullable = false)
    private LocalTime randevuSaati;

    @Column(name = "olusturulma_zamani", nullable = false)
    private LocalDateTime olusturulmaZamani;

    @Enumerated(EnumType.STRING)
    @Column(name = "durum", nullable = false)
    private RandevuDurumu durum;

    @Column(name = "notlar")
    private String notlar;

    // Enum for appointment status
    public enum RandevuDurumu {
        AKTIF,
        IPTAL,
        TAMAMLANDI
    }

    // Constructors
    public Randevu() {
        this.olusturulmaZamani = LocalDateTime.now();
        this.durum = RandevuDurumu.AKTIF;
    }

    public Randevu(Hasta hasta, Doktor doktor, MusaitlikTarihi musaitlikTarihi) {
        this();
        this.hasta = hasta;
        this.doktor = doktor;
        this.musaitlikTarihi = musaitlikTarihi;
        this.randevuTarihi = musaitlikTarihi.getTarih();
        this.randevuSaati = musaitlikTarihi.getBaslangicSaati();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public void setHasta(Hasta hasta) {
        this.hasta = hasta;
    }

    public Doktor getDoktor() {
        return doktor;
    }

    public void setDoktor(Doktor doktor) {
        this.doktor = doktor;
    }

    public MusaitlikTarihi getMusaitlikTarihi() {
        return musaitlikTarihi;
    }

    public void setMusaitlikTarihi(MusaitlikTarihi musaitlikTarihi) {
        this.musaitlikTarihi = musaitlikTarihi;
    }

    public LocalDate getRandevuTarihi() {
        return randevuTarihi;
    }

    public void setRandevuTarihi(LocalDate randevuTarihi) {
        this.randevuTarihi = randevuTarihi;
    }

    public LocalTime getRandevuSaati() {
        return randevuSaati;
    }

    public void setRandevuSaati(LocalTime randevuSaati) {
        this.randevuSaati = randevuSaati;
    }

    public LocalDateTime getOlusturulmaZamani() {
        return olusturulmaZamani;
    }

    public void setOlusturulmaZamani(LocalDateTime olusturulmaZamani) {
        this.olusturulmaZamani = olusturulmaZamani;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void setDurum(RandevuDurumu durum) {
        this.durum = durum;
    }

    public String getNotlar() {
        return notlar;
    }

    public void setNotlar(String notlar) {
        this.notlar = notlar;
    }

    @Override
    public String toString() {
        return "Randevu{" +
                "id=" + id +
                ", randevuTarihi=" + randevuTarihi +
                ", randevuSaati=" + randevuSaati +
                ", durum=" + durum +
                ", olusturulmaZamani=" + olusturulmaZamani +
                '}';
    }
}
