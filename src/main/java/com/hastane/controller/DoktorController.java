package com.hastane.controller;

import com.hastane.entity.Doktor;
import com.hastane.entity.MusaitlikTarihi;
import com.hastane.service.DoktorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doktor")
public class DoktorController {

    @Autowired
    private DoktorService doktorService;

    // Doktor listesi görüntüleme
    @GetMapping("/liste")
    public String doktorListesi(Model model) {
        List<Doktor> doktorlar = doktorService.getAllDoktorlar();
        model.addAttribute("doktorlar", doktorlar);
        return "doktor-liste";
    }

    // Yeni doktor ekleme formu
    @GetMapping("/ekle")
    public String doktorEkleForm(Model model) {
        model.addAttribute("doktor", new Doktor());
        return "doktor-ekle";
    }

    // Yeni doktor kaydetme
    @PostMapping("/ekle")
    public String doktorKaydet(@Valid @ModelAttribute Doktor doktor, 
                              BindingResult result, 
                              Model model) {
        if (result.hasErrors()) {
            return "doktor-ekle";
        }
        
        if (doktorService.isDoktorExists(doktor.getIsim(), doktor.getSoyisim())) {
            model.addAttribute("error", "Bu isimde bir doktor zaten mevcut!");
            return "doktor-ekle";
        }
        
        doktorService.saveDoktor(doktor);
        return "redirect:/doktor/liste?success=true";
    }

    // Doktor düzenleme formu
    @GetMapping("/duzenle/{id}")
    public String doktorDuzenleForm(@PathVariable Long id, Model model) {
        Optional<Doktor> doktor = doktorService.getDoktorById(id);
        if (doktor.isPresent()) {
            model.addAttribute("doktor", doktor.get());
            return "doktor-duzenle";
        }
        return "redirect:/doktor/liste?error=notfound";
    }

    // Doktor güncelleme
    @PostMapping("/duzenle/{id}")
    public String doktorGuncelle(@PathVariable Long id, 
                                @Valid @ModelAttribute Doktor doktor, 
                                BindingResult result) {
        if (result.hasErrors()) {
            return "doktor-duzenle";
        }
        
        try {
            doktorService.updateDoktor(id, doktor);
            return "redirect:/doktor/liste?updated=true";
        } catch (RuntimeException e) {
            return "redirect:/doktor/liste?error=update";
        }
    }

    // Doktor silme
    @PostMapping("/sil/{id}")
    public String doktorSil(@PathVariable Long id) {
        try {
            doktorService.deleteDoktor(id);
            return "redirect:/doktor/liste?deleted=true";
        } catch (RuntimeException e) {
            return "redirect:/doktor/liste?error=delete";
        }
    }

    // Doktor müsaitlik takvimi
    @GetMapping("/takvim/{id}")
    public String doktorTakvim(@PathVariable Long id, Model model) {
        Optional<Doktor> doktor = doktorService.getDoktorById(id);
        if (doktor.isPresent()) {
            List<MusaitlikTarihi> musaitlikTarihleri = doktorService.getDoktorMusaitlikTarihleri(id);
            model.addAttribute("doktor", doktor.get());
            model.addAttribute("musaitlikTarihleri", musaitlikTarihleri);
            return "doktor-takvim";
        }
        return "redirect:/doktor/liste?error=notfound";
    }

    // REST API Endpoints

    // Tüm doktorları getir
    @GetMapping("/api/all")
    @ResponseBody
    public List<Doktor> getAllDoktorlar() {
        return doktorService.getAllDoktorlar();
    }

    // Doktor detaylarını getir
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Doktor> getDoktor(@PathVariable Long id) {
        Optional<Doktor> doktor = doktorService.getDoktorById(id);
        return doktor.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Doktor müsaitlik tarihlerini getir
    @GetMapping("/api/{id}/musaitlik")
    @ResponseBody
    public ResponseEntity<List<MusaitlikTarihi>> getDoktorMusaitlik(@PathVariable Long id) {
        try {
            List<MusaitlikTarihi> musaitlikTarihleri = doktorService.getDoktorMusaitlikTarihleri(id);
            return ResponseEntity.ok(musaitlikTarihleri);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Müsaitlik tarihi ekleme
    @PostMapping("/api/{id}/musaitlik")
    @ResponseBody
    public ResponseEntity<MusaitlikTarihi> addMusaitlikTarihi(@PathVariable Long id,
                                                            @RequestParam String tarih,
                                                            @RequestParam String baslangicSaati,
                                                            @RequestParam String bitisSaati) {
        try {
            LocalDate localTarih = LocalDate.parse(tarih);
            LocalTime localBaslangicSaati = LocalTime.parse(baslangicSaati);
            LocalTime localBitisSaati = LocalTime.parse(bitisSaati);
            
            MusaitlikTarihi musaitlikTarihi = doktorService.addMusaitlikTarihi(id, localTarih, localBaslangicSaati, localBitisSaati);
            return ResponseEntity.ok(musaitlikTarihi);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Doktor arama
    @GetMapping("/api/ara")
    @ResponseBody
    public List<Doktor> searchDoktor(@RequestParam String q) {
        return doktorService.searchDoktor(q);
    }
}
