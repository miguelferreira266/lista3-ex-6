package controller;

import pilha.PilhaInt;

public class InversorController {
    // Usa apenas 1 variável escalar (tmp) e 1 pilha auxiliar
    public void inverter(PilhaInt original) {
        PilhaInt aux = new PilhaInt();
        System.out.println("Transferindo original -> aux");
        while (!original.isEmpty()) { int tmp = original.pop(); aux.push(tmp); System.out.println("pop=" + tmp + " -> push aux"); }
        System.out.println("Transferindo aux -> original (invertendo)");
        while (!aux.isEmpty()) { int tmp = aux.pop(); original.push(tmp); System.out.println("pop aux=" + tmp + " -> push original"); }
    }
}