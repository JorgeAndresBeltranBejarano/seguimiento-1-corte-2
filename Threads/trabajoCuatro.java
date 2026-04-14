package Threads;

public class trabajoCuatro {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
            System.out.println("Descarga de archivo completa.");
        });

        t.start();
        System.out.println("Esperando a que termine el hilo...");
        t.join(); // Bloquea el main hasta que 't' muera
        System.out.println("¡Listo! Ahora podemos abrir el archivo.");
    }
}