// Archivo: DeckOfCards/Carta.java (Versión Final Abstracta)
package DeckOfCards;

public abstract class Carta implements Comparable<Carta> {

    protected final int valor;
    protected final Palo palo;

    public Carta(int valor, Palo palo) {
        this.valor = valor;
        this.palo = palo;
    }

    // Getters que todas las cartas tendrán
    public int getValor() {
        return valor;
    }

    public Palo getPalo() {
        return palo;
    }

    // Método abstracto: Obliga a TODAS las clases hijas a implementar un método
    // que devuelva el enum Color.
    public abstract Color getColor();

    /**
     * El método de comparación ahora vive en la clase padre,
     * así todas las cartas se pueden comparar de la misma manera.
     */
    @Override
    public int compareTo(Carta otra) {
        // Primero, ordena por el palo
        int comparacionPalo = this.getPalo().getPeso() - otra.getPalo().getPeso();
        if (comparacionPalo != 0) {
            return comparacionPalo;
        } else {
            // Si el palo es el mismo, ordena por valor
            return this.getValor() - otra.getValor();
        }
    }
}