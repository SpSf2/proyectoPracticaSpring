package com.kvm.service;

import org.springframework.stereotype.Service;

@Service
public class HolaServiceImpl implements HolaService {

    @Override
    public String saludar() {
        return "Hola, Spring Boot 2";
    }
}
