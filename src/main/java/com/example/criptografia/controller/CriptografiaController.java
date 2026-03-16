package com.example.criptografia.controller;

import com.example.criptografia.dto.SenhaDTO;
import com.example.criptografia.service.CriptografiaService;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/criptografia")
@CrossOrigin(origins = "http://localhost:4200")
public class CriptografiaController {

    @Autowired
    private CriptografiaService service;


    @PostMapping("/criptografar")
    public Map<String,String> criptografar(@RequestBody SenhaDTO dto){

        String resultado = service.criptografar(dto.getSenha(),3);

        Map<String,String> resposta = new HashMap<>();
        resposta.put("resultado", resultado);

        return resposta;
    }

    @PostMapping("/descriptografar")
    public Map<String,String> descriptografar(@RequestBody SenhaDTO dto){

        String resultado = service.criptografar(dto.getSenha(),-3);

        Map<String,String> resposta = new HashMap<>();
        resposta.put("resultado", resultado);

        return resposta;
    }
}
