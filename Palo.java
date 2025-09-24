// Archivo: DeckOfCards/Palo.java
package DeckOfCards;

public enum Palo {
    TREBOL(1, "♣️", Color.NEGRO),
    DIAMANTE(2, "♦️", Color.ROJO),
    CORAZON(3, "❤️", Color.ROJO),
    PICA(4, "♠️", Color.NEGRO);

    private final int peso;
    private final String figura;
    private final Color color; // <-- Cambiado de String a Color

    Palo(int peso, String figura, Color color) { // <-- Cambiado de String a Color
        this.peso = peso;
        this.figura = figura;
        this.color = color;
    }

    public int getPeso() { return peso; }
    public String getFigura() { return figura; }
    public Color getColor() { return color; } // <-- Ahora devuelve el tipo Color
}