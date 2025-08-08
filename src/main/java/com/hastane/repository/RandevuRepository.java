package com.hastane.repository;

import com.hastane.entity.Randevu;
import com.hastane.entity.Doktor;
import com.hastane.entity.Hasta;
import com.hastane.entity.MusaitlikTarihi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RandevuRepository extends JpaRepository<Randevu, Long> {
    
    // Hastanın randevularını getir
    List<Randevu> findByHastaOrderByRandevuTarihiDesc(Hasta hasta);
    
    // Doktorun randevularını getir
    List<Randevu> findByDoktorOrderByRandevuTarihiAsc(Doktor doktor);
    
    // Belirli tarihteki randevuları getir
    List<Randevu> findByRandevuTarihi(LocalDate tarih);
    
    // Doktorun belirli tarihteki randevularını getir
    List<Randevu> findByDoktorAndRandevuTarihi(Doktor doktor, LocalDate tarih);
    
    // Müsaitlik tarihine göre randevu ara
    Optional<Randevu> findByMusaitlikTarihi(MusaitlikTarihi musaitlikTarihi);
    
    // Hastanın aktif randevularını getir
    @Query("SELECT r FROM Randevu r WHERE r.hasta = :hasta AND r.durum = 'AKTIF' ORDER BY r.randevuTarihi ASC")
    List<Randevu> findAktifRandevularByHasta(@Param("hasta") Hasta hasta);
    
    // Doktorun aktif randevularını getir
    @Query("SELECT r FROM Randevu r WHERE r.doktor = :doktor AND r.durum = 'AKTIF' ORDER BY r.randevuTarihi ASC")
    List<Randevu> findAktifRandevularByDoktor(@Param("doktor") Doktor doktor);
    
    // Belirli tarih aralığındaki randevuları getir
    @Query("SELECT r FROM Randevu r WHERE r.randevuTarihi BETWEEN :baslangicTarihi AND :bitisTarihi ORDER BY r.randevuTarihi ASC")
    List<Randevu> findRandevularByTarihAraligi(@Param("baslangicTarihi") LocalDate baslangicTarihi, 
                                               @Param("bitisTarihi") LocalDate bitisTarihi);
    
    // Doktorun belirli tarih aralığındaki randevularını getir
    @Query("SELECT r FROM Randevu r WHERE r.doktor = :doktor AND r.randevuTarihi BETWEEN :baslangicTarihi AND :bitisTarihi ORDER BY r.randevuTarihi ASC")
    List<Randevu> findRandevularByDoktorAndTarihAraligi(@Param("doktor") Doktor doktor,
                                                        @Param("baslangicTarihi") LocalDate baslangicTarihi, 
                                                        @Param("bitisTarihi") LocalDate bitisTarihi);
}
