package threads;

public class RaghulThreadBasics {
    private static int unsafe;
    private static int safe;

    static synchronized void addSafely() { safe++; }

    public static void main(String[] args) throws InterruptedException {
        Runnable whoAmI = () -> System.out.println("running in " + Thread.currentThread().getName());
        Thread worker = new Thread(whoAmI, "raghul-worker");
        worker.run();   // ordinary call, stays in main
        worker.start(); // new thread
        worker.join();

        Runnable count = () -> {
            for (int i = 0; i < 100_000; i++) {
                unsafe++;
                addSafely();
            }
        };
        Thread a = new Thread(count), b = new Thread(count);
        a.setPriority(Thread.MAX_PRIORITY); // a hint, not a promise
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("synchronized " + safe + ", unsynchronized " + unsafe + " (often lower)");
    }
}
