package org.dpk.app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.stream.Stream;

public class DataGenerator {
    public static void main(String[] args) {
        int rows = args.length > 0 ? Integer.parseInt(args[0]) : 1000;
        Path file = Path.of("trafficrecords.txt");
        Random rnd = new Random();
        LocalDateTime start = LocalDateTime.of(2025, 1, 1, 0, 0,1);

        try (var writer = Files.newBufferedWriter(file)) {
            Stream.iterate(0, i -> i + 1).limit(rows).forEach(i -> {
                LocalDateTime ts = start.plusMinutes((i * 30));
                int count = rnd.nextInt(100);
                try {
                    writer.write(ts + " " + count);
                    writer.newLine();

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        System.out.println("Generated " + rows + " rows --" + file.toAbsolutePath());
    }
}
