package ex4.livelock;

import java.util.concurrent.atomic.AtomicBoolean;

public class Livelock {
   public static class Worker {
       private final String name;
       private final AtomicBoolean active = new AtomicBoolean(true);

       public Worker(String name) {
           this.name = name;
       }

       public void work(Worker partner, Object monitor) {
           while (!Thread.currentThread().isInterrupted()) {
               synchronized (monitor) {
                   active.set(true);

                   if (partner.active.get()) {
                       System.out.println(name + ": уступаю " + partner.name);
                       sleep(300);
                       monitor.notify();
                       waitQuietly(monitor);
                       continue;
                   }

                   System.out.println(name + ": выполняю работу");
                   active.set(false);
                   monitor.notify();
               }
           }
       }

       private static void waitQuietly(Object lock) {
           try {
               lock.wait();
           } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
           }
       }

       public static void sleep(long ms) {
           try {
               Thread.sleep(ms);
           } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
           }
       }
   }

   public static void run() {
       Object monitor = new Object();
       Worker w1 = new Worker("Worker-1");
       Worker w2 = new Worker("Worker-2");

       new Thread(() -> w1.work(w2, monitor)).start();
       new Thread(() -> w2.work(w1, monitor)).start();
   }
}
