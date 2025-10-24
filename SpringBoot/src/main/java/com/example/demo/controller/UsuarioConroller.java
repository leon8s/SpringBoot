package com.example.demo.controller;

import com.example.demo.dto.UsuarioDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/gerdoc/api")
public class UsuarioConroller {
    @RequestMapping("/usuario")
    public ResponseEntity<List<UsuarioDTO>>lista(){
        List<UsuarioDTO> usuarioDTOS = new ArrayList<>();
        for (int i = 0; i<10; i++){
            usuarioDTOS.add(UsuarioDTO.builder()
                    .user("Usuario" + i)
                    .nombre("nombre" + i)
                    .contrasena("Contraseña" + i)
                    .build());
        }
        return ResponseEntity.ok(usuarioDTOS);
    }
    @GetMapping("/usuario/{id}")
    public ResponseEntity<UsuarioDTO>getByid(
            @PathVariable Integer id){
        if (UsuarioDTO == null || UsuarioDTO){

        }
    }
}
