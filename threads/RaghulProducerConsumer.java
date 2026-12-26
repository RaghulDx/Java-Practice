package threads;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/** Mini project: a kitchen and a waiter sharing a small counter. */
public class RaghulProducerConsumer {
    private static final String CLOSED = "closed";

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> counter = new ArrayBlockingQueue<>(2);
        Thread kitchen = new Thread(() -> {
            try {
                for (String dish : new String[]{"dosa", "idli", "pongal", "vada"}) {
                    counter.put(dish); // waits while the counter is full
                    System.out.println("cooked " + dish);
                }
                counter.put(CLOSED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        kitchen.start();
        for (String dish = counter.take(); !dish.equals(CLOSED); dish = counter.take()) System.out.println("served " + dish);
        kitchen.join();
    }
}
