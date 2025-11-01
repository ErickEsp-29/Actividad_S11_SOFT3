/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.actividad_s11;

import com.mycompany.actividad_s11.Calculadora;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Erick Espinoza
 */
public class CalculadoraTest {
    
    @Test
    @DisplayName("Prueba de suma 2 + 3 = 5")
    void testSuma() {
        Calculadora calc = new Calculadora();
        assertEquals(5, calc.sumar(2, 3));
    }
    
    @Test
    @DisplayName("Prueba de resta 10 - 4 = 6")
    void testRestar() {
        Calculadora calc = new Calculadora();
        assertEquals(6, calc.restar(10, 4), "La resta 10 - 4 debe ser 6");
        assertEquals(-2, calc.restar(5, 7), "La resta 5 - 7 debe ser -2");
    }
    
}
