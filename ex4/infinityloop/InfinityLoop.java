package ex4.infinityloop;

import java.util.concurrent.atomic.AtomicInteger;

public class InfinityLoop {
    private static final AtomicInteger turn = new AtomicInteger(1);

    public static void run() {
        Thread thread1 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                if (turn.get() == 1) {
                    System.out.println(turn.getAndIncrement());
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                if (turn.get() == 2) {
                    System.out.println(turn.getAndDecrement());
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
