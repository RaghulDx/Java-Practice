package methods;

public class RaghulAccessModifiers {
    static class Locker {
        public final int id;           // visible everywhere
        protected String owner;        // package + subclasses
        String location = "Block A";   // package only
        private final String code;     // this class only (and its enclosing class)

        Locker(int id, String owner, String code) {
            this.id = id;
            this.owner = owner;
            this.code = code;
        }

        public boolean unlock(String attempt) { return code.equals(attempt); }
    }

    public static void main(String[] args) throws Exception {
        Locker locker = new Locker(7, "Raghul", "demo-code");
        System.out.println("wrong code: " + locker.unlock("guess") + ", right code: " + locker.unlock("demo-code"));
        for (var field : Locker.class.getDeclaredFields()) {
            String modifier = java.lang.reflect.Modifier.toString(field.getModifiers());
            System.out.println(field.getName() + " -> " + (modifier.isEmpty() ? "(default)" : modifier));
        }
    }
}
