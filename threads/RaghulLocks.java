package threads;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/** Avoids deadlock by always locking the lower id first. */
public class RaghulLocks {
    static class Wallet {
        final int id;
        final Lock lock = new ReentrantLock();
        int coins = 1000;
        Wallet(int id) { this.id = id; }
    }

    static void send(Wallet from, Wallet to, int coins) {
        Wallet first = from.id < to.id ? from : to;
        Wallet second = first == from ? to : from;
        first.lock.lock();
        try {
            second.lock.lock();
            try {
                if (from.coins < coins) return;
                from.coins -= coins;
                to.coins += coins;
            } finally {
                second.lock.unlock();
            }
        } finally {
            first.lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Wallet a = new Wallet(1), b = new Wallet(2);
        Thread there = new Thread(() -> { for (int i = 0; i < 5000; i++) send(a, b, 3); });
        Thread back = new Thread(() -> { for (int i = 0; i < 5000; i++) send(b, a, 2); });
        there.start();
        back.start();
        there.join();
        back.join();
        System.out.println("no deadlock, total still " + (a.coins + b.coins));
    }
}
