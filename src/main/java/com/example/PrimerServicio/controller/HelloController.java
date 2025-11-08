package com.example.PrimerServicio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloController {

    // Cuando accedas a http://localhost:8085/hola se ejecutará este método
    @GetMapping("/hola")
    public String decirHola() {
        return "¡Hola mundo desde Spring Boot!";
    }
}
