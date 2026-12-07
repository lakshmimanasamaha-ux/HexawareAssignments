import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Task4_ReduceMaxAndJoining {
    record LogEntry(String service, double responseTime) {}

    public static void main(String[] args) throws Exception {
        List<LogEntry> entries = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("sample.log"))) {
            try {
                String[] data = line.split("\\|", -1);
                if (data.length == 5)
                    entries.add(new LogEntry(data[2], Double.parseDouble(data[4])));
            } catch (RuntimeException e) {
                // Ignore malformed log row.
            }
        }

        OptionalDouble reduceMax = entries.stream().mapToDouble(LogEntry::responseTime)
                .reduce(Double::max);
        OptionalDouble streamMax = entries.stream().mapToDouble(LogEntry::responseTime).max();

        String services = entries.stream().map(LogEntry::service).distinct()
                .sorted().collect(Collectors.joining(", "));

        System.out.println("Maximum using reduce(): " + reduceMax.orElse(0));
        System.out.println("Maximum using max(): " + streamMax.orElse(0));
        System.out.println("Services: " + services);
    }
}
