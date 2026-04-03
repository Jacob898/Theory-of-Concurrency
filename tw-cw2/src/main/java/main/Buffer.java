package main;

import java.util.LinkedList;
import java.util.Queue;

public class Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;

    public Buffer(int capacity) {
        this.capacity = capacity;
    }


    public synchronized void put (int number, String producerName ) {
        while (queue.size() == capacity) {
            try {
                System.out.println("Buffer full, " + producerName + " is waiting");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        queue.add(number);
        System.out.println(producerName + " produced item nr: " + number);

        notifyAll();
    }


    public synchronized int get (String consumerName) {
        while (queue.isEmpty()) {
            try {
                System.out.println("Buffer empty, " + consumerName + " is waiting");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int itemNumber = queue.remove();
        System.out.println(consumerName + " consumed item nr: " + itemNumber);

        notifyAll();
        return itemNumber;
    }

}
