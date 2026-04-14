package Simulador.Repository;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ResultadoRepository {
    private final String ARCHIVO = "historial_carreras.txt";

    public void guardarGanador(String nombreCaballo) {
        try (FileWriter fw = new FileWriter(ARCHIVO, true);
             PrintWriter pw = new PrintWriter(fw)) {

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
            pw.println("GANADOR: " + nombreCaballo + " | Fecha: " + dtf.format(LocalDateTime.now()));
            System.out.println("Resultado guardado en el historial.");

        } catch (Exception e) {
            System.err.println("Error al guardar persistencia: " + e.getMessage());
        }
    }
}