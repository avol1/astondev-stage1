package ex4;
import ex4.deadlock.Deadlock;
import ex4.infinityloop.InfinityLoop;
import ex4.livelock.Livelock;

public class Main {
    public static void main(String[] args) {

        // Deadlock.run();
        // Livelock.run();

        InfinityLoop.run();
    }
}