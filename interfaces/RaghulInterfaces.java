package interfaces;

/** Multiple, functional, nested and marker interfaces; default and static methods. */
public class RaghulInterfaces {
    interface Playable {
        String title();
        default void play() { System.out.println("Playing " + title()); }
        static Playable of(String title) { return () -> title; }

        interface Listener { void finished(String title); } // nested interface
    }

    interface Downloadable { int sizeMb(); }
    interface Offline {} // marker: no methods, only a label

    record Podcast(String title, int sizeMb) implements Playable, Downloadable, Offline {}

    @FunctionalInterface
    interface Discount { double apply(double price); }

    public static void main(String[] args) {
        Podcast episode = new Podcast("Campus Radio 12", 48);
        episode.play();
        System.out.println(episode.sizeMb() + " MB, offline: " + (episode instanceof Offline));
        Playable.of("Live stream").play();

        Playable.Listener listener = t -> System.out.println("Finished " + t);
        listener.finished(episode.title());

        Discount festival = price -> price * 0.85;
        System.out.println("200 becomes " + festival.apply(200));
    }
}
