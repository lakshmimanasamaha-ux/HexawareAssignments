import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Task5_LoopStreamParallelComparison {
    public static void main(String[] args) throws Exception {
        Path file = Path.of("sample.log");

        long start = System.nanoTime();
        List<String> loopErrors = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            if (line.contains("|ERROR|")) loopErrors.add(line);
        }
        long loopTime = System.nanoTime() - start;

        start = System.nanoTime();
        List<String> streamErrors;
        try (Stream<String> lines = Files.lines(file)) {
            streamErrors = lines.filter(line -> line.contains("|ERROR|")).toList();
        }
        long streamTime = System.nanoTime() - start;

        start = System.nanoTime();
        long parallelCount;
        try (Stream<String> lines = Files.lines(file)) {
            parallelCount = lines.parallel().filter(line -> line.contains("|ERROR|")).count();
        }
        long parallelTime = System.nanoTime() - start;

        System.out.println("Loop error count: " + loopErrors.size());
        System.out.println("Stream error count: " + streamErrors.size());
        System.out.println("Parallel error count: " + parallelCount);
        System.out.printf("Loop time: %.3f ms%n", loopTime / 1_000_000.0);
        System.out.printf("Stream time: %.3f ms%n", streamTime / 1_000_000.0);
        System.out.printf("Parallel stream time: %.3f ms%n", parallelTime / 1_000_000.0);
    }
}
