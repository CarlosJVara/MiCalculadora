package com.fernandopaniagua.IFCD0014_2026_06_calculadora_ws;

import com.fernandopaniagua.IFCD0014_2026_06_calculadora_ws.service.CalculadoraServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Ifcd0014202606CalculadoraWsApplicationTests {


	@BeforeEach
	void setUp() {
		CalculadoraServiceImpl calculadoraService = new CalculadoraServiceImpl();
	}
	
	@Test
	void contextLoads() {
	}


	@Test
	void testSuma_Exitoso() {
		// Given
		int sumando1 = 5;
		int sumando2 = 3;

		// When
		CalculadoraServiceImpl calculadoraService = null;
		int resultado = calculadoraService.suma(sumando1, sumando2);

		// Then
		assertEquals(8, resultado, "La suma de 5 + 3 debe ser 8");
	}

	@Test
	void testResta_Exitoso() {
		// Given
		int minuendo = 10;
		int sustraendo = 4;

		// When
		CalculadoraServiceImpl calculadoraService = null;
		int resultado = calculadoraService.resta(minuendo, sustraendo);

		// Then
		assertEquals(6, resultado, "La resta de 10 - 4 debe ser 6");
	}
}
