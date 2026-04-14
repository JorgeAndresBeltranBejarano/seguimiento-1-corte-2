package Threads;

public class trabajoCinco {
    public static void main(String[] args) {
        String[] tareas = {"Filtro Pro", "Renderizado 3D", "Compresión"};

        for (String nombreTarea : tareas) {
            new Thread(() -> {
                try {
                    int duracion = (int) (Math.random() * 2000) + 1000;
                    Thread.sleep(duracion);
                    System.out.println(">>> " + nombreTarea + " terminó en " + duracion + "ms");
                } catch (InterruptedException e) {}
            }).start();
        }
    }
}