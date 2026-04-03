package Filozofowie;

import CSV.CSVFile;
import Forks.Fork;

public class Filozof_3 extends Thread implements FilozofActivities {
    private int id = 0;
    private final Fork leftFork;
    private final Fork rightFork;
    private final int philosophersNumber;

    private final CSVFile csvFile;


    public Filozof_3(int id, Fork leftFork, Fork rightFork, int philosophersNumber) {
        this.id = id;

        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.philosophersNumber = philosophersNumber;
        csvFile = new CSVFile(3,philosophersNumber,id);

        csvFile.createCSVFile();
    }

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

                if(id % 2 == 0 ) {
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

                } else {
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


            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
