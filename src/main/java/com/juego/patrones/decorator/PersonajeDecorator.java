package com.juego.patrones.decorator;

import com.juego.model.Personaje;

public abstract class PersonajeDecorator extends Personaje {
    protected Personaje personajeDecorado;

    public PersonajeDecorator(Personaje personajeDecorado) {
        this.personajeDecorado = personajeDecorado;
    }

    public String getNombre() { return personajeDecorado.getNombre(); }
    public int getPuntosDeVida() { return personajeDecorado.getPuntosDeVida(); }
    public int getPoderAtaque() { return personajeDecorado.getPoderAtaque(); }
    public int getDefensa() { return personajeDecorado.getDefensa(); }
}
