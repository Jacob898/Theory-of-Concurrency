package main;

public class Nic {
    public int val = 0;
    synchronized public int nicnierob(){
        val++;
        val--;
        return val;
    }
}
