package Forks;

public interface Fork {

    boolean take() throws InterruptedException;
    void putDown();

}
