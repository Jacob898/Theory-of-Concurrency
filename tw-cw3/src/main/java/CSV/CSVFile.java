package CSV;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class CSVFile {

    private Path csvPath;

    public CSVFile( int versionNumber, int philosopherAmount, int id) {
        Path dir = Path.of("src/main/resources/version_" + versionNumber);
        csvPath = dir.resolve(philosopherAmount + "fil_" + id + ".csv");
    }

    public void createCSVFile () {
        try {
            Path dir = csvPath.getParent();
            if (Files.notExists(dir)) {
                Files.createDirectories(dir);
            }
            if (Files.exists(csvPath)) {
                Files.delete(csvPath);
            }

            Files.writeString(csvPath, "sredni_czas_oczekiwania_ms\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void write (double waitTime) {
        try (BufferedWriter writer = Files.newBufferedWriter(csvPath, StandardOpenOption.APPEND)) {
            int time = (int) Math.round(waitTime);
            writer.write(String.valueOf(time));
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
