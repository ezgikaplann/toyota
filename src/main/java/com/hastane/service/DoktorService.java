package com.hastane.service;

import com.hastane.entity.Doktor;
import com.hastane.entity.MusaitlikTarihi;
import com.hastane.repository.DoktorRepository;
import com.hastane.repository.MusaitlikTarihiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DoktorService {

    @Autowired
    private DoktorRepository doktorRepository;

    @Autowired
    private MusaitlikTarihiRepository musaitlikTarihiRepository;

    public List<Doktor> getAllDoktorlar() {
        return doktorRepository.findAll();
    }

    public Optional<Doktor> getDoktorById(Long id) {
        return doktorRepository.findById(id);
    }

    public Doktor saveDoktor(Doktor doktor) {
        return doktorRepository.save(doktor);
    }

    public Doktor updateDoktor(Long id, Doktor doktorDetails) {
        Optional<Doktor> optionalDoktor = doktorRepository.findById(id);
        if (optionalDoktor.isPresent()) {
            Doktor doktor = optionalDoktor.get();
            doktor.setIsim(doktorDetails.getIsim());
            doktor.setSoyisim(doktorDetails.getSoyisim());
            doktor.setBrans(doktorDetails.getBrans());
            return doktorRepository.save(doktor);
        }
        throw new RuntimeException("Doktor bulunamadı: " + id);
    }

    public void deleteDoktor(Long id) {
        if (doktorRepository.existsById(id)) {
            doktorRepository.deleteById(id);
        } else {
            throw new RuntimeException("Doktor bulunamadı: " + id);
        }
    }

    public List<Doktor> searchDoktor(String searchTerm) {
        return doktorRepository.findByIsimContainingIgnoreCaseOrSoyisimContainingIgnoreCase(searchTerm, searchTerm);
    }

    public boolean isDoktorExists(String isim, String soyisim) {
        return doktorRepository.existsByIsimAndSoyisim(isim, soyisim);
    }

    public List<String> getAllBranslar() {
        return doktorRepository.findDistinctBrans();
    }

    public List<Doktor> getDoktorlarByBrans(String brans) {
        return doktorRepository.findByBrans(brans);
    }

    // Müsaitlik tarihleri yönetimi
    public MusaitlikTarihi addMusaitlikTarihi(Long doktorId, LocalDate tarih, LocalTime baslangicSaati, LocalTime bitisSaati) {
        Optional<Doktor> optionalDoktor = doktorRepository.findById(doktorId);
        if (optionalDoktor.isPresent()) {
            Doktor doktor = optionalDoktor.get();
            MusaitlikTarihi musaitlikTarihi = new MusaitlikTarihi(doktor, tarih, baslangicSaati, bitisSaati);
            return musaitlikTarihiRepository.save(musaitlikTarihi);
        }
        throw new RuntimeException("Doktor bulunamadı: " + doktorId);
    }

    public List<MusaitlikTarihi> getDoktorMusaitlikTarihleri(Long doktorId) {
        Optional<Doktor> optionalDoktor = doktorRepository.findById(doktorId);
        if (optionalDoktor.isPresent()) {
            return musaitlikTarihiRepository.findGelecekMusaitlikler(doktorId, LocalDate.now());
        }
        throw new RuntimeException("Doktor bulunamadı: " + doktorId);
    }

    public List<MusaitlikTarihi> getDoktorMusaitTarihler(Long doktorId, LocalDate baslangicTarihi, LocalDate bitisTarihi) {
        Optional<Doktor> optionalDoktor = doktorRepository.findById(doktorId);
        if (optionalDoktor.isPresent()) {
            return musaitlikTarihiRepository.findMusaitTarihler(optionalDoktor.get(), baslangicTarihi, bitisTarihi);
        }
        throw new RuntimeException("Doktor bulunamadı: " + doktorId);
    }
}
