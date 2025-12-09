package org.example;

import java.util.concurrent.BlockingQueue;

//PRODUCTOR
public class GeneradorPiezas implements Runnable{

    int idProductor;
    ContadorPiezas contadorPiezas;
    BlockingQueue<Integer> cola;

    //Generar 10 piezas (numero entero incremental)
    //Cada pieza generada imprime: "PRODUCE: [Nombre] fabricando su [n]ª pieza. "
    //Retardo aleatorio de 5 a 10 segs con Thread.sleep
    //Usar el metodo put() para añadir la pieza (el productor se bloquea si la cola está llena (5 como máx)
    //Imprimir: "PRODUCE: [Nombre] añade la pieza, ahora hay [m] piezas en la cola compartida
    @Override
    public void run() {

    }
}
