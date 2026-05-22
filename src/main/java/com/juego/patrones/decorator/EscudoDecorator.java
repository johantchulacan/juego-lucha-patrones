package com.juego.patrones.decorator;

import com.juego.model.Personaje;

public class EscudoDecorator extends PersonajeDecorator {
    public EscudoDecorator(Personaje personajeDecorado) {
        super(personajeDecorado);
    }

    public String getNombre() {
        return personajeDecorado.getNombre() + " protegido con Escudo";
    }

    public int getDefensa() {
        return personajeDecorado.getDefensa() + 10;
    }
}
