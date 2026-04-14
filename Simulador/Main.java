package Simulador.Review; // Ajusta esto si tu carpeta se llama de otra forma

import Simulador.Service.CarreraService;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Preparamos el terreno
        Scanner scanner = new Scanner(System.in);
        CarreraService raceService = new CarreraService();

        System.out.println("========================================");
        System.out.println("   BIENVENIDO AL HIPÓDROMO VIRTUAL      ");
        System.out.println("========================================");
        System.out.println("Presiona ENTER para iniciar la carrera...");
        scanner.nextLine();

        // 2. Definimos los competidores
        List<String> competidores = Arrays.asList(
                "Rayo McQueen",
                "Tiro al Blanco",
                "Spirit",
                "Pegaso"
        );

        // 3. ¡Iniciamos la acción!
        System.out.println("¡Los caballos están en la línea de salida!");
        System.out.println("3... 2... 1... ¡FUERA!\n");

        raceService.iniciarCompeticion(competidores);

        // Mantener el main vivo un momento para que no se cierre la consola de golpe
        System.out.println("--- La carrera está en curso, mira el progreso arriba ---");
    }
}