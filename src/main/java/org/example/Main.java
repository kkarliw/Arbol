package org.example;

import java.util.*;

// -------------------- NODO -------------------------
class Nodo<T extends Comparable<T>> {
    T dato;
    Nodo<T> izquierda, derecha;

    public Nodo(T d) {
        dato = d;
    }
}

// ------------------ ÁRBOL BINARIO ------------------
class ArbolBinarioBusqueda<T extends Comparable<T>> {

    Nodo<T> raiz;

    // Insertar
    public void insertar(T dato) {
        raiz = insertarRec(raiz, dato);
    }

    private Nodo<T> insertarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return new Nodo<>(dato);

        if (dato.compareTo(nodo.dato) < 0)
            nodo.izquierda = insertarRec(nodo.izquierda, dato);
        else if (dato.compareTo(nodo.dato) > 0)
            nodo.derecha = insertarRec(nodo.derecha, dato);

        return nodo;
    }

    // Búsqueda detallada
    public void buscarConDetalle(T clave) {
        System.out.println("\n[🔎] Buscando: " + clave);
        Nodo<T> actual = raiz;

        System.out.print("   Ruta: RAÍZ");

        while (actual != null) {
            int cmp = clave.compareTo(actual.dato);

            if (cmp == 0) {
                System.out.println(" -> " + actual.dato + " (ENCONTRADO)");
                return;
            } else if (cmp < 0) {
                System.out.print(" -> Izq(" + actual.dato + ")");
                actual = actual.izquierda;
            } else {
                System.out.print(" -> Der(" + actual.dato + ")");
                actual = actual.derecha;
            }
        }

        System.out.println(" -> NO EXISTE");
    }

    // Eliminar
    public void eliminar(T clave) {
        raiz = eliminarRec(raiz, clave);
    }

    private Nodo<T> eliminarRec(Nodo<T> nodo, T clave) {
        if (nodo == null) return null;

        if (clave.compareTo(nodo.dato) < 0)
            nodo.izquierda = eliminarRec(nodo.izquierda, clave);
        else if (clave.compareTo(nodo.dato) > 0)
            nodo.derecha = eliminarRec(nodo.derecha, clave);
        else {
            if (nodo.izquierda == null) return nodo.derecha;
            else if (nodo.derecha == null) return nodo.izquierda;

            nodo.dato = valorMinimo(nodo.derecha);
            nodo.derecha = eliminarRec(nodo.derecha, nodo.dato);
        }
        return nodo;
    }

    private T valorMinimo(Nodo<T> nodo) {
        T min = nodo.dato;
        while (nodo.izquierda != null) {
            min = nodo.izquierda.dato;
            nodo = nodo.izquierda;
        }
        return min;
    }

    // ------------------ VISUALIZACIÓN BONITA ------------------
    public void imprimirArbol() {
        imprimirBonito(raiz, "", false);
    }

    private void imprimirBonito(Nodo<T> nodo, String prefijo, boolean esIzq) {
        if (nodo == null) return;

        System.out.println(prefijo + (esIzq ? "├─ " : "└─ ") + nodo.dato);

        String nuevoPrefijo = prefijo + (esIzq ? "│  " : "   ");

        if (nodo.izquierda != null || nodo.derecha != null) {
            if (nodo.izquierda != null)
                imprimirBonito(nodo.izquierda, nuevoPrefijo, true);
            else
                System.out.println(nuevoPrefijo + "├─ ( )");

            if (nodo.derecha != null)
                imprimirBonito(nodo.derecha, nuevoPrefijo, false);
            else
                System.out.println(nuevoPrefijo + "└─ ( )");
        }
    }
}

// --------------------------- MAIN -------------------------------
public class Main {
    public static void main(String[] args) {

        // ===================== ÁRBOL A =====================
        System.out.println("\n========== ÁRBOL A ==========");

        ArbolBinarioBusqueda<Integer> A = new ArbolBinarioBusqueda<>();
        int[] clavesA = {10, 43, 24, -10, 54, 0, 23, 82, 43};

        for (int n : clavesA) A.insertar(n);

        System.out.println("\n--- A (Original) ---");
        A.imprimirArbol();

        // Búsquedas solicitadas
        A.buscarConDetalle(22);
        A.buscarConDetalle(0);
        A.buscarConDetalle(24);
        A.buscarConDetalle(23);

        // Inserciones
        int[] addA = {-5, -3, 22, 44};
        for (int n : addA) A.insertar(n);

        // Eliminaciones
        int[] delA = {10, 54, 82};
        for (int n : delA) A.eliminar(n);

        System.out.println("\n--- A (Final tras insertar y eliminar) ---");
        A.imprimirArbol();



        // ===================== ÁRBOL B =====================
        System.out.println("\n========== ÁRBOL B ==========");

        ArbolBinarioBusqueda<Integer> B = new ArbolBinarioBusqueda<>();
        int[] clavesB = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};

        for (int n : clavesB) B.insertar(n);

        System.out.println("\n--- B (Original) ---");
        B.imprimirArbol();

        // Búsquedas
        B.buscarConDetalle(23);
        B.buscarConDetalle(24);
        B.buscarConDetalle(25);

        // Inserciones
        int[] addB = {24, 26, 27};
        for (int n : addB) B.insertar(n);

        System.out.println("\n--- B (Final con inserciones) ---");
        B.imprimirArbol();



        // ===================== ÁRBOL C =====================
        System.out.println("\n========== ÁRBOL C ==========");

        ArbolBinarioBusqueda<Character> C = new ArbolBinarioBusqueda<>();
        char[] clavesC = {'A','Y','E','F','G','X','W','U','Z','R','B'};

        for (char c : clavesC) C.insertar(c);

        System.out.println("\n--- C (Original) ---");
        C.imprimirArbol();

        // Búsquedas
        C.buscarConDetalle('U');
        C.buscarConDetalle('V');
        C.buscarConDetalle('W');

        // Inserciones
        char[] addC = {'L','M','N','O'};
        for (char c : addC) C.insertar(c);

        System.out.println("\n--- C (Final con inserciones) ---");
        C.imprimirArbol();
    }
}
