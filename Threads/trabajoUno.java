package Threads;

public class trabajoUno extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Hilo 1 ejecutando paso " + i);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }

    public static void main(String[] args) {
        trabajoUno h1 = new trabajoUno();
        h1.start();
    }
}