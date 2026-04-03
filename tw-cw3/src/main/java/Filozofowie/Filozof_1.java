package Filozofowie;

import Forks.Fork;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Filozof_1 extends Thread implements FilozofActivities {
    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final int philosophersNumber;

    private Path csvPath;


    public Filozof_1(int id, Fork leftFork, Fork rightFork, int philosophersNumber) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.philosophersNumber = philosophersNumber;

        try {
            Path dir = Path.of("src/main/resources/version_1");
            if (Files.notExists(dir)) {
                Files.createDirectories(dir);
            }
            csvPath = dir.resolve(philosophersNumber + "fil_" + id + ".csv");

            if (Files.exists(csvPath)) {
                Files.delete(csvPath);
            }

            Files.writeString(csvPath, "sredni_czas_oczekiwania_ms\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    int waitCount = 0;
    long totalWaitTime = 0;

    @Override
    public void run() {
        try {

            long startTime = System.nanoTime();
            long duration = 60_000_000_000L; // 60 sekund

            while (System.nanoTime() - startTime < duration) {
                think(id);

                long waitStart = System.nanoTime();

                leftFork.take();
                rightFork.take();

                long waitEnd = System.nanoTime();
                totalWaitTime += (waitEnd - waitStart);
                waitCount++;

                double waitTime = (totalWaitTime / waitCount) / 1_000_000.0;

                eat(id);

                leftFork.putDown();
                rightFork.putDown();


                try (BufferedWriter writer = Files.newBufferedWriter(csvPath, StandardOpenOption.APPEND)) {
                    int time = (int) Math.round(waitTime);
                    writer.write(String.valueOf(time));
                    writer.newLine();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
