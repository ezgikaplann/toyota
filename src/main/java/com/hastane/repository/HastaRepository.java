package com.hastane.repository;

import com.hastane.entity.Hasta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HastaRepository extends JpaRepository<Hasta, Long> {
    
    // TC kimlik numarasına göre hasta bulma
    Optional<Hasta> findByTcKimlik(String tcKimlik);
    
    // TC kimlik numarası varlığını kontrol etme
    boolean existsByTcKimlik(String tcKimlik);
    
    // İsim ve soyisime göre arama
    List<Hasta> findByIsimContainingIgnoreCaseOrSoyisimContainingIgnoreCase(String isim, String soyisim);
    
    // Telefon numarasına göre hasta bulma
    Optional<Hasta> findByTelefon(String telefon);
    
    // E-mail adresine göre hasta bulma
    Optional<Hasta> findByEmail(String email);
    
    // TC kimlik, telefon veya e-mail ile hasta arama
    @Query("SELECT h FROM Hasta h WHERE h.tcKimlik = :tcKimlik OR h.telefon = :telefon OR h.email = :email")
    Optional<Hasta> findByTcKimlikOrTelefonOrEmail(@Param("tcKimlik") String tcKimlik, 
                                                   @Param("telefon") String telefon, 
                                                   @Param("email") String email);
}
