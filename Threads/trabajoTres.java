package Threads;

public class trabajoTres {
    private static int saldo = 100;

    // Con synchronized, los hilos esperan su turno
    public synchronized static void retirar(int cantidad) {
        if (saldo >= cantidad) {
            saldo -= cantidad;
            System.out.println(Thread.currentThread().getName() + " retiró. Saldo actual: " + saldo);
        }
    }

    public static void main(String[] args) {
        Runnable r = () -> retirar(50);
        new Thread(r, "Cajero 1").start();
        new Thread(r, "Cajero 2").start();
        new Thread(r, "Cajero 3").start();
    }
}