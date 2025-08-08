package com.hastane.service;

import com.hastane.entity.Randevu;
import com.hastane.entity.Doktor;
import com.hastane.entity.Hasta;
import com.hastane.entity.MusaitlikTarihi;
import com.hastane.repository.RandevuRepository;
import com.hastane.repository.MusaitlikTarihiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RandevuService {

    @Autowired
    private RandevuRepository randevuRepository;

    @Autowired
    private MusaitlikTarihiRepository musaitlikTarihiRepository;

    @Autowired
    private HastaService hastaService;

    @Autowired
    private DoktorService doktorService;

    public List<Randevu> getAllRandevular() {
        return randevuRepository.findAll();
    }

    public Optional<Randevu> getRandevuById(Long id) {
        return randevuRepository.findById(id);
    }

    public List<Randevu> getRandevularByHasta(Hasta hasta) {
        return randevuRepository.findByHastaOrderByRandevuTarihiDesc(hasta);
    }

    public List<Randevu> getRandevularByDoktor(Doktor doktor) {
        return randevuRepository.findByDoktorOrderByRandevuTarihiAsc(doktor);
    }

    public List<Randevu> getAktifRandevularByHasta(Hasta hasta) {
        return randevuRepository.findAktifRandevularByHasta(hasta);
    }

    public List<Randevu> getAktifRandevularByDoktor(Doktor doktor) {
        return randevuRepository.findAktifRandevularByDoktor(doktor);
    }

    // Randevu oluşturma - sadece isim/soyisim ile
    public Randevu createRandevu(Long musaitlikTarihiId, String hastaIsim, String hastaSoyisim) {
        // Müsaitlik tarihini kontrol et
        Optional<MusaitlikTarihi> optionalMusaitlik = musaitlikTarihiRepository.findById(musaitlikTarihiId);
        if (!optionalMusaitlik.isPresent()) {
            throw new RuntimeException("Müsaitlik tarihi bulunamadı: " + musaitlikTarihiId);
        }

        MusaitlikTarihi musaitlikTarihi = optionalMusaitlik.get();
        
        // Müsaitlik durumunu kontrol et
        if (!musaitlikTarihi.getMusait()) {
            throw new RuntimeException("Bu tarih artık müsait değil!");
        }

        // Bu müsaitlik tarihine zaten randevu verilmiş mi kontrol et
        Optional<Randevu> existingRandevu = randevuRepository.findByMusaitlikTarihi(musaitlikTarihi);
        if (existingRandevu.isPresent()) {
            throw new RuntimeException("Bu tarih için zaten randevu mevcut!");
        }

        // Hastayı oluştur veya bul
        Hasta hasta = hastaService.createQuickHasta(hastaIsim, hastaSoyisim);

        // Randevu oluştur
        Randevu randevu = new Randevu(hasta, musaitlikTarihi.getDoktor(), musaitlikTarihi);
        randevu = randevuRepository.save(randevu);

        // Müsaitlik tarihini güncelle (artık müsait değil)
        musaitlikTarihi.setMusait(false);
        musaitlikTarihiRepository.save(musaitlikTarihi);

        return randevu;
    }

    // Randevu oluşturma - mevcut hasta ile
    public Randevu createRandevu(Long musaitlikTarihiId, Long hastaId) {
        // Müsaitlik tarihini kontrol et
        Optional<MusaitlikTarihi> optionalMusaitlik = musaitlikTarihiRepository.findById(musaitlikTarihiId);
        if (!optionalMusaitlik.isPresent()) {
            throw new RuntimeException("Müsaitlik tarihi bulunamadı: " + musaitlikTarihiId);
        }

        MusaitlikTarihi musaitlikTarihi = optionalMusaitlik.get();
        
        // Müsaitlik durumunu kontrol et
        if (!musaitlikTarihi.getMusait()) {
            throw new RuntimeException("Bu tarih artık müsait değil!");
        }

        // Bu müsaitlik tarihine zaten randevu verilmiş mi kontrol et
        Optional<Randevu> existingRandevu = randevuRepository.findByMusaitlikTarihi(musaitlikTarihi);
        if (existingRandevu.isPresent()) {
            throw new RuntimeException("Bu tarih için zaten randevu mevcut!");
        }

        // Hastayı kontrol et
        Optional<Hasta> optionalHasta = hastaService.getHastaById(hastaId);
        if (!optionalHasta.isPresent()) {
            throw new RuntimeException("Hasta bulunamadı: " + hastaId);
        }

        Hasta hasta = optionalHasta.get();

        // Randevu oluştur
        Randevu randevu = new Randevu(hasta, musaitlikTarihi.getDoktor(), musaitlikTarihi);
        randevu = randevuRepository.save(randevu);

        // Müsaitlik tarihini güncelle (artık müsait değil)
        musaitlikTarihi.setMusait(false);
        musaitlikTarihiRepository.save(musaitlikTarihi);

        return randevu;
    }

    // Randevu iptal etme
    public void cancelRandevu(Long randevuId) {
        Optional<Randevu> optionalRandevu = randevuRepository.findById(randevuId);
        if (!optionalRandevu.isPresent()) {
            throw new RuntimeException("Randevu bulunamadı: " + randevuId);
        }

        Randevu randevu = optionalRandevu.get();
        
        // Randevu durumunu iptal olarak işaretle
        randevu.setDurum(Randevu.RandevuDurumu.IPTAL);
        randevuRepository.save(randevu);

        // Müsaitlik tarihini tekrar müsait yap
        MusaitlikTarihi musaitlikTarihi = randevu.getMusaitlikTarihi();
        musaitlikTarihi.setMusait(true);
        musaitlikTarihiRepository.save(musaitlikTarihi);
    }

    // Randevu tamamlama
    public void completeRandevu(Long randevuId) {
        Optional<Randevu> optionalRandevu = randevuRepository.findById(randevuId);
        if (!optionalRandevu.isPresent()) {
            throw new RuntimeException("Randevu bulunamadı: " + randevuId);
        }

        Randevu randevu = optionalRandevu.get();
        randevu.setDurum(Randevu.RandevuDurumu.TAMAMLANDI);
        randevuRepository.save(randevu);
    }

    public List<Randevu> getRandevularByTarih(LocalDate tarih) {
        return randevuRepository.findByRandevuTarihi(tarih);
    }

    public List<Randevu> getRandevularByDoktorAndTarih(Doktor doktor, LocalDate tarih) {
        return randevuRepository.findByDoktorAndRandevuTarihi(doktor, tarih);
    }

    public List<Randevu> getRandevularByTarihAraligi(LocalDate baslangicTarihi, LocalDate bitisTarihi) {
        return randevuRepository.findRandevularByTarihAraligi(baslangicTarihi, bitisTarihi);
    }

    public List<Randevu> getRandevularByDoktorAndTarihAraligi(Doktor doktor, LocalDate baslangicTarihi, LocalDate bitisTarihi) {
        return randevuRepository.findRandevularByDoktorAndTarihAraligi(doktor, baslangicTarihi, bitisTarihi);
    }
}
