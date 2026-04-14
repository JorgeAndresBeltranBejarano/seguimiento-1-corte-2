package Simulador.Model;

import java.util.Random;

public class Caballo implements Runnable {
    private String nombre;
    private int distanciaRecorrida = 0;
    private final int META = 100;
    private boolean haTerminado = false;

    public Caballo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        Random rand = new Random();
        while (distanciaRecorrida < META) {
            try {
                // Avanza una distancia aleatoria entre 1 y 10
                distanciaRecorrida += rand.nextInt(10) + 1;
                System.out.println(nombre + " avanza a " + distanciaRecorrida + "m");
                Thread.sleep(300); // Pausa para simular el tiempo de carrera
            } catch (InterruptedException e) {
                System.out.println(nombre + " fue descalificado (hilo interrumpido)");
                return;
            }
        }
        haTerminado = true;
        System.out.println("¡¡¡ " + nombre + " HA CRUZADO LA META !!!");
    }

    public String getNombre() { return nombre; }
    public boolean isHaTerminado() { return haTerminado; }
}