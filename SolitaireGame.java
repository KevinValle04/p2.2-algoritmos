package solitaire;

import DeckOfCards.CartaInglesa;
import DeckOfCards.Palo;
import java.util.ArrayList;
import java.util.Collections;

public class SolitaireGame {
    private ArrayList<TableauDeck> tableau = new ArrayList<>();
    private ArrayList<FoundationDeck> foundation = new ArrayList<>();
    private DrawPile drawPile;
    private WastePile wastePile;
    private Pila<AccionUndo> historial = new Pila<>();

    public SolitaireGame() {
        drawPile = new DrawPile();
        wastePile = new WastePile();
        createFoundations();
        createTableaux();
    }

    public void registrarAccion(AccionUndo accion) {
        historial.apilar(accion);
    }

    public boolean undo() {
        if (historial.estaVacio()) return false;
        AccionUndo accion = historial.desapilar();
        if (accion == null) return false;

        switch (accion.tipo) {
            case MAZO_A_CEMENT:
                CartaInglesa cartaRobada = wastePile.getCarta();
                drawPile.regresarCarta(cartaRobada);
                break;
            case CEMENT_A_TABL:
                CartaInglesa cartaDeTabla = tableau.get(accion.destino).removerUltimaCarta();
                wastePile.regresarCarta(cartaDeTabla);
                break;
            case TABL_A_TABL:
                TableauDeck sourceUndo = tableau.get(accion.fuente);
                TableauDeck destUndo = tableau.get(accion.destino);
                ArrayList<CartaInglesa> blockToUndo = new ArrayList<>();
                for (int i = 0; i < accion.bloqueMovido.size(); i++) {
                    blockToUndo.add(destUndo.removerUltimaCarta());
                }
                Collections.reverse(blockToUndo);
                for (CartaInglesa card : blockToUndo) {
                    sourceUndo.apilarCarta(card);
                }
                if (accion.seVolteoCarta && sourceUndo.getCards().size() > blockToUndo.size()) {
                    sourceUndo.getCards().get(sourceUndo.getCards().size() - blockToUndo.size() - 1).makeFaceDown();
                }
                break;
            case TABL_A_FUND:
                CartaInglesa cartaDeFundacion = foundation.get(accion.destino).removerUltimaCarta();
                tableau.get(accion.fuente).apilarCarta(cartaDeFundacion);
                break;
            case WASTE_A_FUND:
                CartaInglesa cartaDeFundacionWaste = foundation.get(accion.destino).removerUltimaCarta();
                wastePile.regresarCarta(cartaDeFundacionWaste);
                break;
        }
        return true;
    }

    public boolean moveTableauToTableau(int sourceIdx, int destIdx, int cardIdx) {
        if (sourceIdx < 0 || sourceIdx >= 7 || destIdx < 0 || destIdx >= 7 || sourceIdx == destIdx) return false;

        TableauDeck sourcePile = tableau.get(sourceIdx);
        TableauDeck destPile = tableau.get(destIdx);

        if (sourcePile.isEmpty() || cardIdx >= sourcePile.getCards().size() || !sourcePile.getCards().get(cardIdx).isFaceUp()) {
            return false;
        }

        CartaInglesa topCardOfBlock = sourcePile.getCards().get(cardIdx);

        // 1. VERIFICA si el movimiento es válido ANTES de hacer cambios
        if (destPile.esMovimientoValido(topCardOfBlock)) {
            ArrayList<CartaInglesa> blockToMove = new ArrayList<>(sourcePile.getCards().subList(cardIdx, sourcePile.getCards().size()));

            // 2. Quita el bloque de la pila de origen
            for (int i = 0; i < blockToMove.size(); i++) {
                sourcePile.removerUltimaCarta();
            }

            // 3. Añade el bloque a la pila de destino (sin verificar reglas)
            for (CartaInglesa card : blockToMove) {
                destPile.apilarCarta(card);
            }

            // 4. Voltea la carta descubierta y registra la acción
            boolean cardFlipped = false;
            if (!sourcePile.isEmpty() && !sourcePile.verUltimaCarta().isFaceUp()) {
                sourcePile.verUltimaCarta().makeFaceUp();
                cardFlipped = true;
            }

            registrarAccion(new AccionUndo(AccionUndo.Tipo.TABL_A_TABL, sourceIdx, destIdx, blockToMove, cardFlipped));
            return true;
        }

        return false;
    }

    public boolean moveTableauToFoundation(int sourceIdx) {
        if (sourceIdx < 0 || sourceIdx >= tableau.size()) return false;
        TableauDeck sourcePile = tableau.get(sourceIdx);
        if (sourcePile.isEmpty()) return false;
        CartaInglesa card = sourcePile.verUltimaCarta();
        int foundationIdx = card.getPalo().ordinal();
        FoundationDeck destPile = foundation.get(foundationIdx);

        if (destPile.agregarCarta(card)) {
            sourcePile.removerUltimaCarta();
            if (!sourcePile.isEmpty() && !sourcePile.verUltimaCarta().isFaceUp()) {
                sourcePile.verUltimaCarta().makeFaceUp();
            }
            registrarAccion(new AccionUndo(AccionUndo.Tipo.TABL_A_FUND, sourceIdx, foundationIdx, card));
            return true;
        }
        return false;
    }

    public void drawCards() {
        if (!drawPile.hayCartas()) { reloadDrawPile(); return; }
        ArrayList<CartaInglesa> cartasRobadas = drawPile.retirarCartas();
        if (!cartasRobadas.isEmpty()) {
            wastePile.addCartas(cartasRobadas);
            for (CartaInglesa c : cartasRobadas) { registrarAccion(new AccionUndo(AccionUndo.Tipo.MAZO_A_CEMENT, -1, -1, c)); }
        }
    }

    public void reloadDrawPile() { ArrayList<CartaInglesa> cartas = wastePile.vaciarMonticulo(); Collections.reverse(cartas); drawPile.recargar(cartas); }

    public boolean moveWasteToTableau(int destIdx) { CartaInglesa carta = wastePile.verCarta(); if (carta != null) { TableauDeck destino = tableau.get(destIdx); if (destino.esMovimientoValido(carta)) { wastePile.getCarta(); destino.apilarCarta(carta); registrarAccion(new AccionUndo(AccionUndo.Tipo.CEMENT_A_TABL, -1, destIdx, carta)); return true; } } return false; }

    public boolean moveWasteToFoundation() { CartaInglesa card = wastePile.verCarta(); if (card == null) return false; int foundationIdx = card.getPalo().ordinal(); FoundationDeck destPile = foundation.get(foundationIdx); if (destPile.agregarCarta(card)) { wastePile.getCarta(); registrarAccion(new AccionUndo(AccionUndo.Tipo.WASTE_A_FUND, -1, foundationIdx, card)); return true; } return false; }

    public boolean isGameOver() { return foundation.stream().allMatch(f -> !f.estaVacio() && f.getUltimaCarta().getValor() == 13); }

    public DrawPile getDrawPile() { return drawPile; }
    public WastePile getWastePile() { return wastePile; }
    public ArrayList<TableauDeck> getTableau() { return tableau; }
    public ArrayList<FoundationDeck> getFoundation() { return foundation; }

    private void createFoundations() { for (Palo palo : Palo.values()) { foundation.add(new FoundationDeck(palo)); } }

    private void createTableaux() { for(int i = 0; i < 7; i++) { tableau.add(new TableauDeck()); } ArrayList<CartaInglesa> deck = new ArrayList<>(); while(drawPile.hayCartas()){ deck.add(drawPile.retirarCartaParaSetup()); } Collections.reverse(deck); int cardIndex = 0; for (int i = 0; i < 7; i++) { ArrayList<CartaInglesa> cardsToInit = new ArrayList<>(); for (int j = 0; j <= i; j++) { if (cardIndex < deck.size()) { cardsToInit.add(deck.get(cardIndex++)); } } tableau.get(i).inicializar(cardsToInit); } while(cardIndex < deck.size()){ drawPile.regresarCarta(deck.get(cardIndex++)); } }
}