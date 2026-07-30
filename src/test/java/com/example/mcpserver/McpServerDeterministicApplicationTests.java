package com.example.mcpserver;

import com.example.mcpserver.tools.CalculatorService;
import com.example.mcpserver.tools.DateTimeService;
import com.example.mcpserver.tools.TextUtilityService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class McpServerDeterministicApplicationTests {

	@Autowired
	private CalculatorService calculatorService;

	@Autowired
	private TextUtilityService textUtilityService;

	@Autowired
	private DateTimeService dateTimeService;

	@Test
	void contextLoads() {
		assertThat(calculatorService).isNotNull();
		assertThat(textUtilityService).isNotNull();
		assertThat(dateTimeService).isNotNull();
	}

	@Test
	void testCalculatorDeterministic() {
		assertThat(calculatorService.sumar(5, 7)).isEqualTo(12);
		assertThat(calculatorService.multiplicar(4, 3)).isEqualTo(12);
		assertThat(calculatorService.factorial(5)).isEqualTo(120);
	}

	@Test
	void testTextUtilityDeterministic() {
		assertThat(textUtilityService.invertirTexto("Spring AI")).isEqualTo("IA gnirpS");
		assertThat(textUtilityService.contarPalabras("Hola mundo desde MCP")).isEqualTo(4);
		assertThat(textUtilityService.calcularSha256("test"))
				.isEqualTo("9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08");
	}

	@Test
	void testDateTimeDeterministic() {
		assertThat(dateTimeService.obtenerFechaHoraActualUtc()).contains("Z");
		assertThat(dateTimeService.calcularDiferenciaDias("2026-01-01", "2026-01-10")).isEqualTo(9);
	}

}
