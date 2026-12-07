import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Task2_DistinctErrorMessages {
    public static void main(String[] args) throws Exception {
        try (Stream<String> lines = Files.lines(Path.of("sample.log"))) {
            List<String> messages = lines
                    .filter(line -> line.contains("|ERROR|"))
                    .map(line -> line.split("\\|", -1))
                    .filter(data -> data.length == 5)
                    .map(data -> data[3])
                    .flatMap(message -> Arrays.stream(message.split(";")))
                    .map(String::strip)
                    .distinct()
                    .sorted()
                    .limit(10)
                    .toList();

            System.out.println("First 10 distinct error messages:");
            messages.forEach(System.out::println);
        }
    }
}
