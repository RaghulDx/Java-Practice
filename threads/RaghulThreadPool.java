package threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/** Splits one big sum across a fixed thread pool. */
public class RaghulThreadPool {
    public static void main(String[] args) throws Exception {
        int limit = 1_000_000, parts = 4, step = limit / parts;
        ExecutorService pool = Executors.newFixedThreadPool(parts);
        try {
            List<Future<Long>> results = new ArrayList<>();
            for (int p = 0; p < parts; p++) {
                int from = p * step + 1, to = (p + 1) * step;
                results.add(pool.submit(() -> {
                    long sum = 0;
                    for (int n = from; n <= to; n++) sum += n;
                    return sum;
                }));
            }
            long total = 0;
            for (Future<Long> result : results) total += result.get();
            System.out.println("1 to " + limit + " adds up to " + total);
        } finally {
            pool.shutdown();
        }
    }
}
