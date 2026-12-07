import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.*;

public class Task3_LogGrouping {
    record LogEntry(LocalDateTime time, String level, String service, double responseTime) {}

    static Optional<LogEntry> parse(String line) {
        try {
            String[] data = line.split("\\|", -1);
            if (data.length != 5) return Optional.empty();
            return Optional.of(new LogEntry(
                    LocalDateTime.parse(data[0], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                    data[1], data[2], Double.parseDouble(data[4])));
        } catch (RuntimeException e) { return Optional.empty(); }
    }

    public static void main(String[] args) throws Exception {
        List<LogEntry> entries;
        try (Stream<String> lines = Files.lines(Path.of("sample.log"))) {
            entries = lines.map(Task3_LogGrouping::parse).flatMap(Optional::stream).toList();
        }

        Map<Integer,Long> errorsPerHour = entries.stream()
                .filter(e -> e.level().equalsIgnoreCase("ERROR"))
                .collect(Collectors.groupingBy(e -> e.time().getHour(),
                        TreeMap::new, Collectors.counting()));
        System.out.println("Errors per hour:");
        errorsPerHour.forEach((hour,count) -> System.out.println(hour + ":00 = " + count));

        Map<String,Double> averagePerService = entries.stream()
                .collect(Collectors.groupingBy(LogEntry::service,
                        TreeMap::new, Collectors.averagingDouble(LogEntry::responseTime)));
        System.out.println("Average response time per service:");
        averagePerService.forEach((service,average) ->
                System.out.printf("%s = %.2f ms%n", service, average));
    }
}
