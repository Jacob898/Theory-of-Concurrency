package main;

public class UnikalneNumery {
    private static int numerId = 0;
    synchronized public static int nowyID () {
        return numerId ++;
        }

}
