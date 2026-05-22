package com.juego.patrones.builder;

import com.juego.model.Personaje;

public class PersonajeBuilder {
    private String nombre = "Guerrero Genérico";
    private int puntosDeVida = 100;
    private int poderAtaque = 20;
    private int defensa = 5;

    public PersonajeBuilder setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public PersonajeBuilder setPuntosDeVida(int puntosDeVida) {
        this.puntosDeVida = puntosDeVida;
        return this;
    }

    public PersonajeBuilder setPoderAtaque(int poderAtaque) {
        this.poderAtaque = poderAtaque;
        return this;
    }

    public PersonajeBuilder setDefensa(int defensa) {
        this.defensa = defensa;
        return this;
    }

    public Personaje build() {
        return new Personaje(nombre, puntosDeVida, poderAtaque, defensa);
    }
}
