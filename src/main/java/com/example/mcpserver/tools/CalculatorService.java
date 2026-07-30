package com.example.mcpserver.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    @Tool(description = "Suma dos números enteros de forma determinística")
    public int sumar(int a, int b) {
        return a + b;
    }

    @Tool(description = "Multiplica dos números enteros de forma determinística")
    public int multiplicar(int a, int b) {
        return a * b;
    }

    @Tool(description = "Calcula el factorial de un número entero no negativo de forma determinística")
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El número debe ser no negativo");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
