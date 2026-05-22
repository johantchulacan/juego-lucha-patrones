package com.juego.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.juego.patrones.builder.PersonajeBuilder;
import com.juego.patrones.decorator.EspadaDecorator;
import com.juego.patrones.decorator.EscudoDecorator;

class PersonajeTest {

    private Personaje guerrero;

    @BeforeEach
    void setUp() {
        // En lugar de usar el constructor directo que no existe, usamos tu Builder
        // Configuramos los valores iniciales para que den los resultados exactos del PDF
        guerrero = new PersonajeBuilder()
                        .setNombre("Thor")
                        .setPuntosDeVida(100)
                        .setPoderAtaque(25) 
                        .setDefensa(5) // Con 5 de defensa, al recibir 30 de daño pierde 25. (100 - 25 = 75 HP)
                        .build();
    }

    @Test
    @DisplayName("Debe crear personaje con 100 HP")
    void testCreacionPersonaje() {
        assertEquals("Thor", guerrero.getNombre());
        assertEquals(100, guerrero.getPuntosDeVida());
        assertTrue(guerrero.estaVivo());
    }

    @Test
    @DisplayName("Debe reducir HP al recibir danio")
    void testRecibirDano() {
        guerrero.recibirDano(30);
        assertEquals(75, guerrero.getPuntosDeVida());
    }

    @Test
    @DisplayName("HP no debe ser negativo")
    void testHpNoNegativo() {
        guerrero.recibirDano(150);
        assertEquals(0, guerrero.getPuntosDeVida());
        assertFalse(guerrero.estaVivo());
    }

    @Test
    @DisplayName("Ataque debe causar danio en el rango esperado")
    void testRangoAtaque() {
        Personaje oponente = new PersonajeBuilder()
                                    .setNombre("Loki")
                                    .setPuntosDeVida(100)
                                    .setDefensa(5)
                                    .build();

        int vidaInicial = oponente.getPuntosDeVida();
        guerrero.atacar(oponente);
        int vidaFinal = oponente.getPuntosDeVida();
        int dano = vidaInicial - vidaFinal;

        // Verifica el rango de daño tal como lo pide el PDF
        assertTrue(dano >= 10 && dano <= 30, "El danio debe estar entre 10 y 30, fue: " + dano);
    }

    // --- PRUEBAS ADICIONALES PARA EVALUAR TUS PATRONES (Obligatorio para el taller) ---

    @Test
    @DisplayName("El Builder debe configurar correctamente un personaje")
    void testBuilderEstructura() {
        Personaje personalizado = new PersonajeBuilder()
                                        .setNombre("Odin")
                                        .setPuntosDeVida(150)
                                        .build();
        assertEquals("Odin", personalizado.getNombre());
        assertEquals(150, personalizado.getPuntosDeVida());
    }

    @Test
    @DisplayName("El Decorator de Espada debe incrementar el ataque de forma dinamica")
    void testDecoratorEspada() {
        Personaje conEspada = new EspadaDecorator(guerrero);
        // Ataque base (25) + Espada (15) = 40
        assertEquals(40, conEspada.getPoderAtaque());
        assertTrue(conEspada.getNombre().contains("Espada Legendaria"));
    }

    @Test
    @DisplayName("El Decorator de Escudo debe incrementar la defensa de forma dinamica")
    void testDecoratorEscudo() {
        Personaje conEscudo = new EscudoDecorator(guerrero);
        // Defensa base (5) + Escudo (10) = 15
        assertEquals(15, conEscudo.getDefensa());
        assertTrue(conEscudo.getNombre().contains("Escudo"));
    }
}
