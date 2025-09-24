package solitaire;

import DeckOfCards.CartaInglesa;
import java.util.ArrayList;

public class WastePile {
    private Pila<CartaInglesa> cartas;

    public WastePile() {
        cartas = new Pila<>();
    }

    public void addCartas(ArrayList<CartaInglesa> nuevas) {
        for (CartaInglesa c : nuevas) cartas.apilar(c);
    }
    public void regresarCarta(CartaInglesa carta) {
        if (carta != null) {
            carta.makeFaceUp(); // Nos aseguramos que la carta esté boca arriba
            cartas.apilar(carta);
        }
    }
    public CartaInglesa getCarta() {
        return cartas.desapilar();
    }

    public CartaInglesa verCarta() {
        return cartas.verTope();
    }

    public boolean hayCartas() {
        return !cartas.estaVacio();
    }

    public ArrayList<CartaInglesa> vaciarMonticulo() {
        return cartas.vaciar();
    }

    // Nuevo método
    public ArrayList<CartaInglesa> getTodasCartas() {
        return new ArrayList<>(cartas.getElementos());
    }

    @Override
    public String toString() {
        return cartas.estaVacio() ? "-E-" : "@";
    }
}
