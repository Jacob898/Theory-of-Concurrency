package Filozofowie;

import CSV.CSVFile;
import Forks.Fork;

import java.util.concurrent.Semaphore;

public class Filozof_6 extends Thread implements FilozofActivities {
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final int philosophersNumber;
    private CSVFile csvFile;
    private static Semaphore arbiter;

    public Filozof_6(int id, Fork leftFork, Fork rightFork, int philosophersNumber) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.philosophersNumber = philosophersNumber;
    }

    public static void initArbiter(int philosopherCount) {
        arbiter = new Semaphore(philosopherCount - 1);
    }

    int waitCount = 0;
    long totalWaitTime = 0;

    @Override
    public void run() {
        try {
            csvFile = new CSVFile(6, philosophersNumber, id);
            csvFile.createCSVFile();

            long startTime = System.nanoTime();
            long duration = 60_000_000_000L; // 60 sekund

            while (System.nanoTime() - startTime < duration) {
                think(id);
                long waitStart = System.nanoTime();

                // jadalnia
                if (arbiter.tryAcquire()) {

                    leftFork.take();
                    rightFork.take();

                    long waitEnd = System.nanoTime();
                    totalWaitTime += (waitEnd - waitStart);
                    waitCount++;

                    double waitTime = (totalWaitTime / waitCount) / 1_000_000.0;
                    eat(id);

                    rightFork.putDown();
                    leftFork.putDown();

                    arbiter.release();

                    csvFile.write(waitTime);
                } else {
                    // Korytarz
                    rightFork.take();
                    leftFork.take();

                    long waitEnd = System.nanoTime();
                    totalWaitTime += (waitEnd - waitStart);
                    waitCount++;

                    double waitTime = (totalWaitTime / waitCount) / 1_000_000.0;
                    eat(id);

                    leftFork.putDown();
                    rightFork.putDown();

                    csvFile.write(waitTime);
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
