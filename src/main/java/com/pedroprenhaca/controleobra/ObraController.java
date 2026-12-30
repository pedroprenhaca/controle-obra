package com.pedroprenhaca.controleobra;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/obras")
public class ObraController {

    @GetMapping()
    public ResponseEntity<String> getRespostaMinhasObras() {
        return ResponseEntity.ok("Minhas obras");
    }
}

