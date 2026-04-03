package Filozofowie;

public interface FilozofActivities {

    default void think(int id) throws InterruptedException {
        System.out.println("Filozof " + id + " mysli.");
        try {
            Thread.sleep(Math.round(Math.random() * 1000));
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    default void eat(int id) throws InterruptedException {
        System.out.println("Filozof " + id + " je.");
        try {
            Thread.sleep(Math.round(Math.random() * 2000));
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
