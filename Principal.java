package view;

import controller.InversorController;
import pilha.PilhaInt;

public class Principal {
    public static void main(String[] args) {
        PilhaInt p = new PilhaInt();
        int[] vals = {1, 2, 3, 4, 5}; // base->topo
        for (int v: vals) p.push(v);
        System.out.println("Original: " + p);
        new InversorController().inverter(p);
        System.out.println("Invertida: " + p);
    }
}