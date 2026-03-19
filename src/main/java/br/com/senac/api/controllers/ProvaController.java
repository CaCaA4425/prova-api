package br.com.senac.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/prova")

public class ProvaController {

    @GetMapping("/parImpar")
    public ResponseEntity<String> parImpar(@RequestParam int numero) {
        if ((numero % 2) == 0) {
            return ResponseEntity.ok("par");
        }
        return ResponseEntity.ok("Impar");
    }

}
