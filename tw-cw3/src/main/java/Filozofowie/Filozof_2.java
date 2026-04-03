package Filozofowie;

import CSV.CSVFile;
import Forks.Fork;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Filozof_2 extends Thread implements FilozofActivities {
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final int philosophersNumber;

    private CSVFile csvFile;


    public Filozof_2(int id, Fork leftFork, Fork rightFork, int philosophersNumber) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.philosophersNumber = philosophersNumber;

    }

    int waitCount = 0;
    long totalWaitTime = 0;

    @Override
    public void run() {
        try {
            csvFile = new CSVFile(2, philosophersNumber, id);
            csvFile.createCSVFile();

            long startTime = System.nanoTime();
            long duration = 60_000_000_000L; // 60 sekund

            while (System.nanoTime() - startTime < duration) {
                think(id);

                long waitStart = System.nanoTime();
                boolean success = false;

                // Pętla prób do skutku
                while (!success && (System.nanoTime() - startTime < duration)) {
                    if (leftFork.take()) {
                        if (rightFork.take()) {
                            long waitEnd = System.nanoTime();
                            totalWaitTime += (waitEnd - waitStart);
                            waitCount++;
                            double waitTime = (totalWaitTime / waitCount) / 1_000_000.0;
                            csvFile.write(waitTime);

                            eat(id);
                            rightFork.putDown();
                            leftFork.putDown();
                            success = true;
                        } else {
                            leftFork.putDown();
                            Thread.sleep(1); // Małe opóźnienie przed kolejną próbą
                        }
                    } else {
                        Thread.sleep(1); // Małe opóźnienie przed kolejną próbą
                    }
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }



}
