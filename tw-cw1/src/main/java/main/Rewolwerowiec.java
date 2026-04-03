package main;

public class Rewolwerowiec extends  Thread {
    private final int start;
    private boolean ktosStrzelil = false;
    public Rewolwerowiec(int start) {
        this.start = start;
    }

    public void run() {
        for (int i = start; i >= 1; i--) {
            if (ktosStrzelil) {
                return;
            }
            System.out.println(i);
        }
//        System.out.println("Pif paf!");


        synchronized (this) {
            if (!ktosStrzelil) {
                ktosStrzelil = true;
                System.out.println("Pif paf!");
            }
        }
    }
}
