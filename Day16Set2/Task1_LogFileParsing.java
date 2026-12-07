import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.*;

public class Task1_LogFileParsing {
    record LogEntry(LocalDateTime time, String level, String service,
                    String message, double responseTime) {}

    static Optional<LogEntry> parseLine(String line) {
        try {
            String[] data = line.split("\\|", -1);
            if (data.length != 5) return Optional.empty();
            LocalDateTime time = LocalDateTime.parse(data[0],
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            return Optional.of(new LogEntry(time, data[1], data[2],
                    data[3], Double.parseDouble(data[4])));
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    public static void main(String[] args) throws Exception {
        try (Stream<String> lines = Files.lines(Path.of("sample.log"))) {
            List<LogEntry> entries = lines.map(Task1_LogFileParsing::parseLine)
                    .flatMap(Optional::stream).toList();
            entries.forEach(System.out::println);
            System.out.println("Valid records: " + entries.size());
        }
    }
}
