package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Palo;

public class FoundationDeck {
    private Palo palo;
    private Pila<CartaInglesa> cartas;

    public FoundationDeck(Palo palo) {
        this.palo = palo;
        cartas = new Pila<>();
    }

    /**
     * Agrega una carta a la pila de fundación si cumple las reglas.
     * @param c La carta a agregar.
     * @return true si el movimiento fue exitoso.
     */
    public boolean agregarCarta(CartaInglesa c) {
        if (c == null) {
            return false;
        }

        // La carta debe ser del mismo palo que la fundación
        if (c.getPalo() != this.palo) {
            return false;
        }

        if (cartas.estaVacio()) {
            // Si la pila está vacía, solo se acepta un As (valor 1)
            if (c.getValor() == 1) {
                cartas.apilar(c);
                return true;
            }
        } else {
            // Si no está vacía, la carta debe ser un valor consecutivo
            CartaInglesa tope = cartas.verTope();
            if (c.getValor() == tope.getValor() + 1) {
                cartas.apilar(c);
                return true;
            }
        }

        return false;
    }

    public boolean estaVacio() {
        return cartas.estaVacio();
    }

    public CartaInglesa getUltimaCarta() {
        return cartas.verTope();
    }

    public CartaInglesa removerUltimaCarta() {
        if (!cartas.estaVacio()) {
            return cartas.desapilar();
        }
        return null;
    }

    @Override
    public String toString() {
        return cartas.estaVacio() ? "---" : cartas.verTope().toString();
    }
}