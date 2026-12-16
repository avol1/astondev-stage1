package ex4.deadlock;

public class Deadlock {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void run() {
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                sleep(100);
                System.out.println("Поток 1 захватил монитор 1. Пытаемся захватил монитор 2");
                synchronized (lock2) {
                    System.out.println("Поток 1 захватил монитор 2.");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                sleep(100);
                System.out.println("Поток 2 захватил монитор 1. Пытаемся захватил монитор 1");
                synchronized (lock1) {
                    System.out.println("Поток 2 захватил монитор 1.");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    public static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
