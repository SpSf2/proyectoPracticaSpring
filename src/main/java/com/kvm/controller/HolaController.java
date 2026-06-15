package com.kvm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kvm.service.HolaService;

@RestController
public class HolaController {

    private final HolaService holaService;

    public HolaController(HolaService holaService) {
        this.holaService = holaService;
    }

    @GetMapping("/hola")
    public String hola() {
        return holaService.saludar();
    }
}
