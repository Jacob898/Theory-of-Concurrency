package Filozofowie;

import CSV.CSVFile;
import Forks.Fork;

import java.util.concurrent.ThreadLocalRandom;

public class Filozof_4 extends Thread implements FilozofActivities{
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final int philosophersNumber;
    private CSVFile csvFile;


    public Filozof_4(int id, Fork leftFork, Fork rightFork, int philosophersNumber) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.philosophersNumber = philosophersNumber;
        csvFile = new CSVFile(4,philosophersNumber,id); //zmiana philosopherAmount przy zmianie ilości filozofów

        csvFile.createCSVFile();

    }

    int coinThrow = 0;
    int waitCount = 0;
    long totalWaitTime = 0;

    @Override
    public void run() {
        try {
            long startTime = System.nanoTime();
            long duration = 60_000_000_000L;

            while (System.nanoTime() - startTime < duration) {
                think(id);
                long waitStart = System.nanoTime();
                coinThrow = ThreadLocalRandom.current().nextInt(0, 2);
                if  (coinThrow == 0) {
                    leftFork.take();
                    rightFork.take();

                    long waitEnd = System.nanoTime();
                    totalWaitTime += (waitEnd - waitStart);
                    waitCount++;

                    double waitTime = (totalWaitTime / waitCount) / 1_000_000.0;

                    eat(id);
                    rightFork.putDown();
                    leftFork.putDown();

                    csvFile.write(waitTime);
                }
                else if (coinThrow == 1) {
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
