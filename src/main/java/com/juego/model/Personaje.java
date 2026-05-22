package com.juego.model;

public class Personaje {
    protected String nombre;
    protected int puntosDeVida;
    protected int poderAtaque;
    protected int defensa;

    public Personaje() {}

    public Personaje(String nombre, int puntosDeVida, int poderAtaque, int defensa) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.poderAtaque = poderAtaque;
        this.defensa = defensa;
    }

    public void atacar(Personaje oponente) {
        if (oponente == null) return;
        System.out.println("\n--- ¡" + this.getNombre() + " pasa al ataque! ---");
        int danoBase = this.getPoderAtaque();
        oponente.recibirDano(danoBase);
    }

    public void recibirDano(int danoInfundido) {
        int danoNeto = danoInfundido - this.getDefensa();
        if (danoNeto < 5) danoNeto = 5; 

        this.puntosDeVida -= danoNeto;
        if (this.puntosDeVida < 0) this.puntosDeVida = 0;

        System.out.println(this.getNombre() + " absorbió daño con " + this.getDefensa() + " de defensa. Perdió " + danoNeto + " HP. (Vida restante: " + this.puntosDeVida + ")");
    }

    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public String getNombre() { return nombre; }
    public int getPuntosDeVida() { return puntosDeVida; }
    public int getPoderAtaque() { return poderAtaque; }
    public int getDefensa() { return defensa; }
}
