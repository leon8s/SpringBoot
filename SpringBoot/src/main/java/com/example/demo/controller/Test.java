package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("gerdoc/api")
public class Test {
    @RequestMapping("/test")
    public ResponseEntity<String>test(){return ResponseEntity.ok("ok");}
    @RequestMapping("/HolaMundo")
    public ResponseEntity<String>HolaMundo(){return ResponseEntity.ok("HolaMundo");}
    @RequestMapping("/Random")
    public ResponseEntity <String>Random(){
        Random random = new Random();
        int numero = random.nextInt(100) + 1;
        return ResponseEntity.ok("Numero aleatorio: " + numero);
    }

}
