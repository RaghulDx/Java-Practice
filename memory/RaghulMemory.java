package memory;

import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;

/** Stack vs heap, garbage collection and the collectors in use. */
public class RaghulMemory {
    static int depth;

    static void dive() {
        depth++;
        dive();
    }

    static long usedMb() {
        Runtime rt = Runtime.getRuntime();
        return (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
    }

    static void change(int number, int[] box) {
        number = 99;  // changes this stack frame's copy
        box[0] = 99;  // changes the shared heap object
    }

    public static void main(String[] args) {
        int number = 1;
        int[] box = {1};
        change(number, box);
        System.out.println("primitive " + number + ", array " + box[0]);

        try {
            dive();
        } catch (StackOverflowError e) {
            System.out.println("stack filled after " + depth + " calls");
        }

        byte[] block = new byte[60 * 1024 * 1024];
        WeakReference<byte[]> watcher = new WeakReference<>(block);
        System.out.println("holding " + block.length / (1024 * 1024) + " MB, used " + usedMb() + " MB");
        block = null; // nothing strong points to it now
        System.gc();  // only a request
        System.out.println("collected: " + (watcher.get() == null) + ", used " + usedMb() + " MB");

        ManagementFactory.getGarbageCollectorMXBeans().forEach(gc -> System.out.println("collector: " + gc.getName()));
    }
}
