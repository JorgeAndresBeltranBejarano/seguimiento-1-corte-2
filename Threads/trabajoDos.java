package Threads;

public class trabajoDos implements Runnable {
    @Override
    public void run() {
        System.out.println("Ejecutando desde Runnable en trabajoDos");
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new trabajoDos());
        t1.start();
    }
}