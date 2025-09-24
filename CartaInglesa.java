// Archivo: DeckOfCards/CartaInglesa.java (Versión Final Sincronizada)
package DeckOfCards;

public class CartaInglesa extends Carta {

    private boolean faceUp = false;

    public CartaInglesa(int valor, Palo palo, Color color) {
        // El constructor ahora solo necesita llamar al constructor del padre.
        // El 'color' viene del enum Palo, así que no es necesario pasarlo aquí.
        super(valor, palo);
    }

    // --- Métodos de estado ---
    public void makeFaceUp() { this.faceUp = true; }
    public void makeFaceDown() { this.faceUp = false; }
    public boolean isFaceUp() { return this.faceUp; }

    /**
     * Este método AHORA cumple la promesa de la clase 'Carta'
     * y devuelve el tipo de dato correcto (Color).
     */
    @Override
    public Color getColor() {
        return this.palo.getColor();
    }

    // El método compareTo ya no es necesario aquí, porque se hereda de 'Carta'.
    // El método toString es útil para la depuración.
    @Override
    public String toString() {
        String valorStr;
        switch (getValor()) {
            case 1: valorStr = "A"; break;
            case 11: valorStr = "J"; break;
            case 12: valorStr = "Q"; break;
            case 13: valorStr = "K"; break;
            default: valorStr = String.valueOf(getValor()); break;
        }
        return valorStr + getPalo().getFigura();
    }
}