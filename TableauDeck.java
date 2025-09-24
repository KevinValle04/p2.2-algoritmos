package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Color;
import java.util.ArrayList;

public class TableauDeck {
    private Pila<CartaInglesa> cartas;

    public TableauDeck() {
        cartas = new Pila<>();
    }

    public void inicializar(ArrayList<CartaInglesa> cartasIniciales) {
        if (cartasIniciales == null) return;
        for (CartaInglesa c : cartasIniciales) {
            if (c != null) {
                c.makeFaceDown();
                cartas.apilar(c);
            }
        }
        if (!cartas.estaVacio()) {
            cartas.verTope().makeFaceUp();
        }
    }

    /**
     * Revisa si una carta puede ser colocada en esta columna según las reglas del Solitario.
     * NO modifica la pila, solo verifica.
     * @param c La carta a verificar.
     * @return true si el movimiento es válido.
     */
    public boolean esMovimientoValido(CartaInglesa c) {
        if (c == null) return false;

        if (cartas.estaVacio()) {
            // A una columna vacía solo puede ir un Rey (valor 13)
            return c.getValor() == 13;
        } else {
            CartaInglesa tope = cartas.verTope();
            if (!tope.isFaceUp()) return false;

            // Regla 1: Colores opuestos
            boolean coloresDiferentes = c.getColor() != tope.getColor();
            // Regla 2: El valor debe ser uno menos
            boolean valorCorrecto = c.getValor() == tope.getValor() - 1;

            return coloresDiferentes && valorCorrecto;
        }
    }

    /**
     * Añade una carta a la pila SIN verificar las reglas.
     * Se usa para añadir cartas que ya se sabe que son parte de un movimiento válido.
     */
    public void apilarCarta(CartaInglesa c) {
        if (c != null) {
            cartas.apilar(c);
        }
    }

    public CartaInglesa removerUltimaCarta() {
        return cartas.desapilar();
    }

    public CartaInglesa verUltimaCarta() {
        return cartas.verTope();
    }

    public boolean isEmpty() {
        return cartas.estaVacio();
    }

    public ArrayList<CartaInglesa> getCards() {
        return cartas.getElementos();
    }
}