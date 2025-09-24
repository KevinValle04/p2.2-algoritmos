package solitaire;

import java.util.ArrayList;

public class Pila<T> {
    private ArrayList<T> elementos;

    public Pila() {
        elementos = new ArrayList<>();
    }

    public void apilar(T elemento) {
        elementos.add(elemento);
    }

    public T desapilar() {
        if (!estaVacio()) return elementos.remove(elementos.size() - 1);
        return null;
    }

    public T verTope() {
        if (!estaVacio()) return elementos.get(elementos.size() - 1);
        return null;
    }

    public boolean estaVacio() {
        return elementos.isEmpty();
    }

    public ArrayList<T> vaciar() {
        ArrayList<T> copia = new ArrayList<>(elementos);
        elementos.clear();
        return copia;
    }

    public int size() {
        return elementos.size();
    }

    public ArrayList<T> getElementos() {
        // Devuelve una COPIA para proteger la lista interna (encapsulación)
        return new ArrayList<>(elementos);
    }
}