package Simulador.Review; // O Simulador.View si le cambias el nombre a la carpeta

import Simulador.Service.CarreraService;
import java.util.Arrays;

public class SimuladorMain {
    public static void main(String[] args) {
        System.out.println("=== BIENVENIDO AL HIPÓDROMO JAVA ===");

        CarreraService race = new CarreraService();

        // Puedes poner los nombres que quieras
        race.iniciarCompeticion(Arrays.asList("Rayo McQueen", "Tiro al Blanco", "Spirit", "Pegaso"));
    }
}