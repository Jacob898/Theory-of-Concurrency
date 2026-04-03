package Forks;

public class ForkSynchronized implements Fork {
    private boolean isTaken = false;

    public ForkSynchronized(int id) {
    }

    @Override
    public synchronized boolean take() throws InterruptedException {
        while (isTaken) {
            wait();
        }
        isTaken = true;
        return true;
    }

    @Override
    public synchronized void putDown() {
        isTaken = false;
        notifyAll();
    }
}
