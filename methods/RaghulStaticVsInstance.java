package methods;

public class RaghulStaticVsInstance {
    private static int created;
    private int likes;

    RaghulStaticVsInstance() { created++; }

    void like() { likes++; }               // belongs to one object
    static int totalCreated() { return created; } // belongs to the class

    public static void main(String[] args) {
        var first = new RaghulStaticVsInstance();
        var second = new RaghulStaticVsInstance();
        first.like();
        first.like();
        second.like();
        System.out.println("likes: " + first.likes + " and " + second.likes);
        System.out.println("objects: " + totalCreated());
    }
}
