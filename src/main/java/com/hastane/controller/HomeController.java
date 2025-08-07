package com.hastane.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/doktor-giris")
    public String doktorGiris() {
        return "doktor-giris";
    }

    @GetMapping("/hasta-giris")
    public String hastaGiris() {
        return "hasta-giris";
    }
}
