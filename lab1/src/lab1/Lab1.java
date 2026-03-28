/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab1;

/**
 *
 * @author umg
 */

class Nodo {
    int valor;
    int altura;
    Nodo izquierda;
    Nodo derecha;

    public Nodo(int valor) {
        this.valor = valor;
        this.altura = 1;
    }
}

class ArbolAVL {
    Nodo raiz;

    int obtenerAltura(Nodo nodo) {
        if (nodo == null) return 0;
        return nodo.altura;
    }

    int obtenerBalance(Nodo nodo) {
        if (nodo == null) return 0;
        return obtenerAltura(nodo.izquierda) - obtenerAltura(nodo.derecha);
    }

    Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izquierda;
        Nodo T2 = x.derecha;

        x.derecha = y;
        y.izquierda = T2;

        y.altura = Math.max(obtenerAltura(y.izquierda), obtenerAltura(y.derecha)) + 1;
        x.altura = Math.max(obtenerAltura(x.izquierda), obtenerAltura(x.derecha)) + 1;

        return x;
    }

    Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.derecha;
        Nodo T2 = y.izquierda;

        y.izquierda = x;
        x.derecha = T2;

        x.altura = Math.max(obtenerAltura(x.izquierda), obtenerAltura(x.derecha)) + 1;
        y.altura = Math.max(obtenerAltura(y.izquierda), obtenerAltura(y.derecha)) + 1;

        return y;
    }

    Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) return new Nodo(valor);

        if (valor < nodo.valor)
            nodo.izquierda = insertar(nodo.izquierda, valor);
        else if (valor > nodo.valor)
            nodo.derecha = insertar(nodo.derecha, valor);
        else
            return nodo; // ignorar duplicados

        nodo.altura = 1 + Math.max(obtenerAltura(nodo.izquierda), obtenerAltura(nodo.derecha));

        int balance = obtenerBalance(nodo);

        // LL
        if (balance > 1 && valor < nodo.izquierda.valor)
            return rotarDerecha(nodo);

        // RR
        if (balance < -1 && valor > nodo.derecha.valor)
            return rotarIzquierda(nodo);

        // LR
        if (balance > 1 && valor > nodo.izquierda.valor) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // RL
        if (balance < -1 && valor < nodo.derecha.valor) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    void insertar(int valor) {
        raiz = insertar(raiz, valor);
    }

    void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierda);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.derecha);
        }
    }

    void imprimirArbol(Nodo nodo, String prefijo, boolean esIzquierda) {
        if (nodo != null) {
            System.out.println(prefijo + (esIzquierda ? "L-- " : "R-- ") + nodo.valor);
            imprimirArbol(nodo.izquierda, prefijo + "   ", true);
            imprimirArbol(nodo.derecha, prefijo + "   ", false);
        }
    }
}

public class Lab1 {

    public static void main(String[] args) {

        System.out.println("===== CASO LL (30, 20, 10) =====");
        probarCaso(new int[]{30, 20, 10});

        System.out.println("\n===== CASO RR (10, 20, 30) =====");
        probarCaso(new int[]{10, 20, 30});

        System.out.println("\n===== CASO LR (30, 10, 20) =====");
        probarCaso(new int[]{30, 10, 20});

        System.out.println("\n===== CASO RL (10, 30, 20) =====");
        probarCaso(new int[]{10, 30, 20});
    }

    static void probarCaso(int[] valores) {
        ArbolAVL arbol = new ArbolAVL();

        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.print("Recorrido inOrden: ");
        arbol.inOrden(arbol.raiz);

        System.out.println("\nEstructura del árbol:");
        arbol.imprimirArbol(arbol.raiz, "", false);
    }
}