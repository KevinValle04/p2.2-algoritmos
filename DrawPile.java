package solitaire;

import DeckOfCards.CartaInglesa;
import java.util.ArrayList;

public class DrawPile {
    private Pila<CartaInglesa> cartas;
    private int cuantasCartasSeEntregan = 3;

    public DrawPile() {
        DeckOfCards.Mazo mazo = new DeckOfCards.Mazo();
        cartas = new Pila<>();
        for (CartaInglesa c : mazo.getCartas()) {
            cartas.apilar(c);
        }
    }

    public void setCuantasCartasSeEntregan(int n) {
        cuantasCartasSeEntregan = n;
    }

    public int getCuantasCartasSeEntregan() {
        return cuantasCartasSeEntregan;
    }

    public ArrayList<CartaInglesa> retirarCartas() {
        ArrayList<CartaInglesa> retiradas = new ArrayList<>();
        for (int i = 0; i < cuantasCartasSeEntregan && !cartas.estaVacio(); i++) {
            CartaInglesa c = cartas.desapilar();
            c.makeFaceUp();
            retiradas.add(c);
        }
        return retiradas;
    }

    public boolean hayCartas() {
        return !cartas.estaVacio();
    }

    public CartaInglesa verCarta() {
        return cartas.verTope();
    }

    public void recargar(ArrayList<CartaInglesa> cartasAgregar) {
        cartas = new Pila<>();
        for (CartaInglesa c : cartasAgregar) {
            c.makeFaceDown();
            cartas.apilar(c);
        }
    }
    public CartaInglesa retirarCartaParaSetup() {
        if (!cartas.estaVacio()) {
            return cartas.desapilar();
        }
        return null;
    }
    // --- MÉTODO AÑADIDO ---
    // Este método nos permite devolver una carta al mazo sin borrar las existentes.
    // Esencial para la función de deshacer.
    public void regresarCarta(CartaInglesa carta) {
        if (carta != null) {
            carta.makeFaceDown(); // La carta se voltea hacia abajo
            cartas.apilar(carta); // Se agrega de nuevo a la pila
        }
    }

    @Override
    public String toString() {
        return cartas.estaVacio() ? "-E-" : "@";
    }
}