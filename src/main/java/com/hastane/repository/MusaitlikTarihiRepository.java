package com.hastane.repository;

import com.hastane.entity.MusaitlikTarihi;
import com.hastane.entity.Doktor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MusaitlikTarihiRepository extends JpaRepository<MusaitlikTarihi, Long> {

    List<MusaitlikTarihi> findByDoktorAndMusaitTrue(Doktor doktor);

    List<MusaitlikTarihi> findByDoktorAndTarihAndMusaitTrue(Doktor doktor, LocalDate tarih);

    @Query("SELECT m FROM MusaitlikTarihi m WHERE m.doktor = :doktor AND m.tarih >= :baslangicTarihi AND m.tarih <= :bitisTarihi AND m.musait = true ORDER BY m.tarih, m.baslangicSaati")
    List<MusaitlikTarihi> findMusaitTarihler(@Param("doktor") Doktor doktor, 
                                           @Param("baslangicTarihi") LocalDate baslangicTarihi, 
                                           @Param("bitisTarihi") LocalDate bitisTarihi);

    List<MusaitlikTarihi> findByDoktorOrderByTarihAscBaslangicSaatiAsc(Doktor doktor);

    @Query("SELECT m FROM MusaitlikTarihi m WHERE m.doktor.id = :doktorId AND m.tarih >= :bugün AND m.musait = true ORDER BY m.tarih, m.baslangicSaati")
    List<MusaitlikTarihi> findGelecekMusaitlikler(@Param("doktorId") Long doktorId, @Param("bugün") LocalDate bugün);

    boolean existsByDoktorAndTarih(Doktor doktor, LocalDate tarih);
}
