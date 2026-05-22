package com.juego.juego;

import com.juego.model.Personaje;
import com.juego.patrones.builder.PersonajeBuilder;
import com.juego.patrones.decorator.EspadaDecorator;
import com.juego.patrones.decorator.EscudoDecorator;

public class JuegoLucha {
    public static void main(String[] args) {
        // Uso del patrón Builder para fabricar personajes únicos
        Personaje p1 = new PersonajeBuilder()
                            .setNombre("Kratos")
                            .setPuntosDeVida(120)
                            .setPoderAtaque(25)
                            .setDefensa(8)
                            .build();

        Personaje p2 = new PersonajeBuilder()
                            .setNombre("Thor")
                            .setPuntosDeVida(100)
                            .setPoderAtaque(22)
                            .setDefensa(6)
                            .build();

        System.out.println("=== ESTADO INICIAL DE LOS COMBATIENTES ===");
        System.out.println(p1.getNombre() + " -> HP: " + p1.getPuntosDeVida() + " | ATK: " + p1.getPoderAtaque() + " | DEF: " + p1.getDefensa());
        System.out.println(p2.getNombre() + " -> HP: " + p2.getPuntosDeVida() + " | ATK: " + p2.getPoderAtaque() + " | DEF: " + p2.getDefensa());

        // Uso del patrón Decorator para equipar los personajes de forma dinámica
        System.out.println("\n... ¡Los gladiadores se equipan antes de la batalla! ...");
        p1 = new EspadaDecorator(p1); 
        p2 = new EscudoDecorator(p2); 

        System.out.println("\n=== ESTADO POST-EQUIPAMIENTO ===");
        System.out.println(p1.getNombre() + " -> ATK Total: " + p1.getPoderAtaque());
        System.out.println(p2.getNombre() + " -> DEF Total: " + p2.getDefensa());

        System.out.println("\n=== ¡EMPIEZA LA PELEA! ===");
        int ronda = 1;
        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.println("\n[Ronda " + ronda + "]");
            p1.atacar(p2);
            if (p2.estaVivo()) {
                p2.atacar(p1);
            }
            ronda++;
        }

        System.out.println("\n=== FIN DE LA BATALLA ===");
        if (p1.estaVivo()) {
            System.out.println("¡El vencedor es " + p1.getNombre() + "!");
        } else {
            System.out.println("¡El vencedor es " + p2.getNombre() + "!");
        }
    }
}
