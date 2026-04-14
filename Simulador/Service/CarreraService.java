package Simulador.Service;

import Simulador.Model.Caballo;
import Simulador.Repository.ResultadoRepository;
import java.util.ArrayList;
import java.util.List;

public class CarreraService {
    private final ResultadoRepository repo = new ResultadoRepository();

    public void iniciarCompeticion(List<String> nombres) {
        List<Caballo> caballos = new ArrayList<>();
        List<Thread> hilos = new ArrayList<>();

        // Crear los caballos e hilos
        for (String nombre : nombres) {
            Caballo c = new Caballo(nombre);
            caballos.add(c);
            hilos.add(new Thread(c));
        }

        // ¡Arrancan!
        hilos.forEach(Thread::start);

        // Hilo monitor: vigila quién llega primero
        new Thread(() -> {
            boolean alguienGano = false;
            while (!alguienGano) {
                for (Caballo c : caballos) {
                    if (c.isHaTerminado()) {
                        alguienGano = true;
                        String ganador = c.getNombre();
                        System.out.println("\n*** TENEMOS UN GANADOR: " + ganador + " ***\n");
                        repo.guardarGanador(ganador);

                        // Detener a los demás (opcional)
                        hilos.forEach(Thread::interrupt);
                        break;
                    }
                }
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }).start();
    }
}