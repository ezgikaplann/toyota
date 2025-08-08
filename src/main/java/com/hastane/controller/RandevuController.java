package com.hastane.controller;

import com.hastane.entity.Randevu;
import com.hastane.entity.Doktor;
import com.hastane.entity.Hasta;
import com.hastane.service.RandevuService;
import com.hastane.service.DoktorService;
import com.hastane.service.HastaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/randevu")
public class RandevuController {

    @Autowired
    private RandevuService randevuService;

    @Autowired
    private DoktorService doktorService;

    @Autowired
    private HastaService hastaService;

    // Randevu listesi görüntüleme
    @GetMapping("/liste")
    public String randevuListesi(Model model) {
        List<Randevu> randevular = randevuService.getAllRandevular();
        model.addAttribute("randevular", randevular);
        return "randevu-liste";
    }

    // REST API Endpoints

    // Tüm randevuları getir
    @GetMapping("/api/all")
    @ResponseBody
    public List<Randevu> getAllRandevular() {
        return randevuService.getAllRandevular();
    }

    // Randevu detaylarını getir
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Randevu> getRandevu(@PathVariable Long id) {
        Optional<Randevu> randevu = randevuService.getRandevuById(id);
        return randevu.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Randevu oluşturma (isim/soyisim ile)
    @PostMapping("/api/olustur")
    @ResponseBody
    public ResponseEntity<?> createRandevu(@RequestParam Long musaitlikTarihiId,
                                          @RequestParam String hastaIsim,
                                          @RequestParam String hastaSoyisim) {
        try {
            Randevu randevu = randevuService.createRandevu(musaitlikTarihiId, hastaIsim, hastaSoyisim);
            return ResponseEntity.ok(randevu);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorMap(e.getMessage()));
        }
    }

    // Randevu oluşturma (hasta ID ile)
    @PostMapping("/api/olustur-hasta")
    @ResponseBody
    public ResponseEntity<?> createRandevuWithHasta(@RequestParam Long musaitlikTarihiId,
                                                   @RequestParam Long hastaId) {
        try {
            Randevu randevu = randevuService.createRandevu(musaitlikTarihiId, hastaId);
            return ResponseEntity.ok(randevu);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorMap(e.getMessage()));
        }
    }

    // Randevu iptal etme
    @PostMapping("/api/{id}/iptal")
    @ResponseBody
    public ResponseEntity<?> cancelRandevu(@PathVariable Long id) {
        try {
            randevuService.cancelRandevu(id);
            return ResponseEntity.ok(createSuccessMap("Randevu başarıyla iptal edildi"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorMap(e.getMessage()));
        }
    }

    // Randevu tamamlama
    @PostMapping("/api/{id}/tamamla")
    @ResponseBody
    public ResponseEntity<?> completeRandevu(@PathVariable Long id) {
        try {
            randevuService.completeRandevu(id);
            return ResponseEntity.ok(createSuccessMap("Randevu başarıyla tamamlandı"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorMap(e.getMessage()));
        }
    }

    // Doktorun randevularını getir
    @GetMapping("/api/doktor/{doktorId}")
    @ResponseBody
    public ResponseEntity<List<Randevu>> getDoktorRandevulari(@PathVariable Long doktorId) {
        try {
            Optional<Doktor> doktor = doktorService.getDoktorById(doktorId);
            if (doktor.isPresent()) {
                List<Randevu> randevular = randevuService.getRandevularByDoktor(doktor.get());
                return ResponseEntity.ok(randevular);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Hastanın randevularını getir
    @GetMapping("/api/hasta/{hastaId}")
    @ResponseBody
    public ResponseEntity<List<Randevu>> getHastaRandevulari(@PathVariable Long hastaId) {
        try {
            Optional<Hasta> hasta = hastaService.getHastaById(hastaId);
            if (hasta.isPresent()) {
                List<Randevu> randevular = randevuService.getRandevularByHasta(hasta.get());
                return ResponseEntity.ok(randevular);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Belirli tarihteki randevuları getir
    @GetMapping("/api/tarih/{tarih}")
    @ResponseBody
    public List<Randevu> getRandevularByTarih(@PathVariable String tarih) {
        LocalDate localTarih = LocalDate.parse(tarih);
        return randevuService.getRandevularByTarih(localTarih);
    }

    // Helper methods
    private Map<String, String> createErrorMap(String message) {
        Map<String, String> map = new HashMap<>();
        map.put("error", message);
        return map;
    }

    private Map<String, String> createSuccessMap(String message) {
        Map<String, String> map = new HashMap<>();
        map.put("message", message);
        return map;
    }
}
