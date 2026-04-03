package main;


public class Main {
    public static void main(String[] args) {
        Rewolwerowiec rewolwerowiec = new Rewolwerowiec(5);
        Thread w1 = new Thread(rewolwerowiec);
        Thread w2 = new Thread(rewolwerowiec);
        Thread w3 = new Thread(rewolwerowiec);

        w1.start();
        w2.start();
        w3.start();
//
//        w1.join();
//        w2.join();
//        w3.join();
    }
}
