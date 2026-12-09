package Techstore.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;  

@RestController
public class OlaController {
    @GetMapping("/inicio")
    public String inicio() {
        return "Bem-vindo a Techstore API!";
    }
}