package strings;

public class RaghulBuilderVsBuffer {
    public static void main(String[] args) throws InterruptedException {
        StringBuilder text = new StringBuilder("Java");
        text.append(" practice").insert(0, "My ").replace(3, 7, "JAVA").reverse();
        System.out.println(text + " / " + text.reverse());

        // StringBuffer is synchronized, so two threads can append without losing characters.
        StringBuffer shared = new StringBuffer();
        Runnable writer = () -> {
            for (int i = 0; i < 50_000; i++) shared.append('x');
        };
        Thread one = new Thread(writer), two = new Thread(writer);
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("StringBuffer length: " + shared.length());

        long start = System.nanoTime();
        String slow = "";
        for (int i = 0; i < 10_000; i++) slow += 'x';
        long middle = System.nanoTime();
        StringBuilder fast = new StringBuilder();
        for (int i = 0; i < 10_000; i++) fast.append('x');
        long end = System.nanoTime();
        System.out.printf("String += %d us, StringBuilder %d us%n", (middle - start) / 1000, (end - middle) / 1000);
    }
}
