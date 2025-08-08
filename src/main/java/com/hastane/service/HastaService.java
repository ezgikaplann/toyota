package com.hastane.service;

import com.hastane.entity.Hasta;
import com.hastane.repository.HastaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HastaService {

    @Autowired
    private HastaRepository hastaRepository;

    public List<Hasta> getAllHastalar() {
        return hastaRepository.findAll();
    }

    public Optional<Hasta> getHastaById(Long id) {
        return hastaRepository.findById(id);
    }

    public Optional<Hasta> getHastaByTcKimlik(String tcKimlik) {
        return hastaRepository.findByTcKimlik(tcKimlik);
    }

    public Hasta saveHasta(Hasta hasta) {
        return hastaRepository.save(hasta);
    }

    public Hasta updateHasta(Long id, Hasta hastaDetails) {
        Optional<Hasta> optionalHasta = hastaRepository.findById(id);
        if (optionalHasta.isPresent()) {
            Hasta hasta = optionalHasta.get();
            hasta.setIsim(hastaDetails.getIsim());
            hasta.setSoyisim(hastaDetails.getSoyisim());
            hasta.setTelefon(hastaDetails.getTelefon());
            hasta.setEmail(hastaDetails.getEmail());
            hasta.setTcKimlik(hastaDetails.getTcKimlik());
            return hastaRepository.save(hasta);
        }
        throw new RuntimeException("Hasta bulunamadı: " + id);
    }

    public void deleteHasta(Long id) {
        if (hastaRepository.existsById(id)) {
            hastaRepository.deleteById(id);
        } else {
            throw new RuntimeException("Hasta bulunamadı: " + id);
        }
    }

    public List<Hasta> searchHasta(String searchTerm) {
        return hastaRepository.findByIsimContainingIgnoreCaseOrSoyisimContainingIgnoreCase(searchTerm, searchTerm);
    }

    public boolean isTcKimlikExists(String tcKimlik) {
        return hastaRepository.existsByTcKimlik(tcKimlik);
    }

    public Optional<Hasta> findByTelefon(String telefon) {
        return hastaRepository.findByTelefon(telefon);
    }

    public Optional<Hasta> findByEmail(String email) {
        return hastaRepository.findByEmail(email);
    }

    public Optional<Hasta> findByTcKimlikOrTelefonOrEmail(String tcKimlik, String telefon, String email) {
        return hastaRepository.findByTcKimlikOrTelefonOrEmail(tcKimlik, telefon, email);
    }

    // Hasta kaydı için hızlı yöntem (sadece isim-soyisim ile)
    public Hasta createQuickHasta(String isim, String soyisim) {
        Hasta hasta = new Hasta();
        hasta.setIsim(isim);
        hasta.setSoyisim(soyisim);
        return hastaRepository.save(hasta);
    }
}
