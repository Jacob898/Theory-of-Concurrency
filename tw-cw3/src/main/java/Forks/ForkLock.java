package Forks;

import java.util.concurrent.locks.ReentrantLock;

public class ForkLock implements Fork{
    private final ReentrantLock lock = new ReentrantLock();

    public ForkLock(int id) {
    }

    @Override
    public boolean take() {
         lock.lock();
         return true;
    }

    @Override
    public void putDown() {
        if(lock.isHeldByCurrentThread()) {
            lock.unlock();
        };
    }
}
