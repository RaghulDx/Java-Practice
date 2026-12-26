package basics;

public class RaghulHello {
    public static void main(String[] args) {
        String name = args.length > 0 ? String.join(" ", args) : "Raghul";
        System.out.println("Vanakkam, " + name + "! Java " + System.getProperty("java.version") + " is ready.");
    }
}
