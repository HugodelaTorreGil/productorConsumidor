package org.example;

import java.util.concurrent.BlockingQueue;

//CONSUMIDOR
public class Ensamblador implements Runnable{

    String nombre;
    BlockingQueue<Integer> cola;

    //Debe intentar procesar 30 piezas en total
    //En un bucle que se ejecuta 30 veces:
        //Imprimir: "CONSUME: [Nombre] esperando pieza..."
        //Utilizar metodo take() para extraer la pieza. El consumidor se bloquea si la cosa está vacía
        //Retardo de 8 a 15 segs usando Thread.sleep() para simular el ensamblaje (más lento que la producción)
        //Imprimir: "CONSUME: [Nombre] he cogido una pieza. Ahora llevo [n] piezas consumidas quedan [m] en la cola compartida"
    @Override
    public void run() {

    }
}
