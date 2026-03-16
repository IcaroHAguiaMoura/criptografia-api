package com.example.criptografia.service;

import org.springframework.stereotype.Service;

@Service
public class CriptografiaService {

    public String criptografar(String texto, int deslocamento){

        StringBuilder resultado = new StringBuilder();

        for(char c : texto.toCharArray()){
            if (Character.isLetter(c)){
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char novaLetra = (char)((c - base + deslocamento + 26) % 26 + base);
                resultado.append(novaLetra);
            }else {
                resultado.append(c);
            }
        }
        return resultado.toString();
    }

}
