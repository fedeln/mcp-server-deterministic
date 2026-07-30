package com.example.mcpserver.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;

@Service
public class DateTimeService {

    @Tool(description = "Obtiene la fecha y hora actual en formato ISO-8601 UTC")
    public String obtenerFechaHoraActualUtc() {
        return OffsetDateTime.now(ZoneOffset.UTC).toString();
    }

    @Tool(description = "Calcula la diferencia en días entre dos fechas en formato YYYY-MM-DD")
    public long calcularDiferenciaDias(String fechaInicio, String fechaFin) {
        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);
        return ChronoUnit.DAYS.between(inicio, fin);
    }
}
