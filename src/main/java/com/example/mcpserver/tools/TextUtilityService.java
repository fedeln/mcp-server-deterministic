package com.example.mcpserver.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Service
public class TextUtilityService {

    @Tool(description = "Invierte una cadena de texto de forma determinística")
    public String invertirTexto(String texto) {
        if (texto == null) {
            return "";
        }
        return new StringBuilder(texto).reverse().toString();
    }

    @Tool(description = "Cuenta el número de palabras en un texto")
    public int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        return texto.trim().split("\\s+").length;
    }

    @Tool(description = "Genera el hash SHA-256 de un texto dado de forma determinística")
    public String calcularSha256(String texto) {
        if (texto == null) {
            texto = "";
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 no disponible", e);
        }
    }
}
