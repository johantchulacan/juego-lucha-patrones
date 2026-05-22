package com.juego.patrones.decorator;

import com.juego.model.Personaje;

public class EspadaDecorator extends PersonajeDecorator {
    public EspadaDecorator(Personaje personajeDecorado) {
        super(personajeDecorado);
    }

    public String getNombre() {
        return personajeDecorado.getNombre() + " con Espada Legendaria";
    }

    public int getPoderAtaque() {
        return personajeDecorado.getPoderAtaque() + 15;
    }
}
