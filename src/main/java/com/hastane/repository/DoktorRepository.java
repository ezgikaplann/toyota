package com.hastane.repository;

import com.hastane.entity.Doktor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoktorRepository extends JpaRepository<Doktor, Long> {

    Optional<Doktor> findByIsimAndSoyisim(String isim, String soyisim);

    List<Doktor> findByIsimContainingIgnoreCaseOrSoyisimContainingIgnoreCase(String isim, String soyisim);

    @Query("SELECT d FROM Doktor d WHERE d.brans = ?1")
    List<Doktor> findByBrans(String brans);

    @Query("SELECT DISTINCT d.brans FROM Doktor d WHERE d.brans IS NOT NULL")
    List<String> findDistinctBrans();

    boolean existsByIsimAndSoyisim(String isim, String soyisim);
}
