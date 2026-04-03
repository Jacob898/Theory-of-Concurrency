package Forks;

import java.util.concurrent.locks.ReentrantLock;

public class ForkTryLock implements Fork{
    private final ReentrantLock lock = new ReentrantLock();

    public ForkTryLock(int id) {
    }

    @Override
    public boolean take() {
        return lock.tryLock();
    }

    @Override
    public void putDown() {
        if(lock.isHeldByCurrentThread()) {
            lock.unlock();
        };
    }
}
