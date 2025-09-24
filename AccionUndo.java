package solitaire;

import DeckOfCards.CartaInglesa;
import java.util.ArrayList;

public class AccionUndo {
    public enum Tipo { MAZO_A_CEMENT, CEMENT_A_TABL, TABL_A_TABL, TABL_A_FUND, WASTE_A_FUND }

    public Tipo tipo;
    public int fuente;
    public int destino;
    public CartaInglesa cartaMovida;
    public ArrayList<CartaInglesa> bloqueMovido;
    public boolean seVolteoCarta;

    /**
     * Constructor para movimientos simples de una sola carta.
     */
    public AccionUndo(Tipo tipo, int fuente, int destino, CartaInglesa carta) {
        this.tipo = tipo;
        this.fuente = fuente;
        this.destino = destino;
        this.cartaMovida = carta;
        this.bloqueMovido = new ArrayList<>();
        if (carta != null) {
            this.bloqueMovido.add(carta);
        }
        this.seVolteoCarta = false;
    }

    /**
     * Constructor para movimientos complejos de bloques de cartas (Tablero a Tablero).
     */
    public AccionUndo(Tipo tipo, int fuente, int destino, ArrayList<CartaInglesa> bloque, boolean seVolteo) {
        this.tipo = tipo;
        this.fuente = fuente;
        this.destino = destino;
        this.bloqueMovido = bloque;
        this.seVolteoCarta = seVolteo;
        if (bloque != null && !bloque.isEmpty()) {
            this.cartaMovida = bloque.get(0);
        }
    }
}