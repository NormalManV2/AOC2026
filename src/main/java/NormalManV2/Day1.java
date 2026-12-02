package NormalManV2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {

    public void solve() throws IOException {
        List<String> input = Files.readAllLines(Path.of("src/main/resources/input1.txt"));
        Map<Integer, Integer> frequencies = new HashMap<>();

        for (String line : input) {
            int id = Integer.parseInt(line.trim());

            frequencies.merge(id, 1, Integer::sum);
        }

        long result1 = frequencies.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

        long result2 = frequencies.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

        System.out.println("Day 1 input 1 Answer: " + result1);
        System.out.println("Day 1 input 2 Answer: " + result2);
    }
}