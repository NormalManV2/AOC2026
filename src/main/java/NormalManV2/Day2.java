package NormalManV2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {

    private final String colors = "roygbv";
    private final int cycleLength = colors.length();

    public void solve() throws IOException {
        String input = Files.readString(Path.of("src/main/resources/input2.txt")).trim();
        this.solvePart1(input);
        this.solvePart2(input);
    }

    public void solvePart1(String input) {
        int current = 0;
        long totalDistance = 0;

        for (char instruction : input.toCharArray()) {
            int target = this.colors.indexOf(instruction);

            int distance = target - current;

            if (distance <= 0) {
                distance += this.colors.length();
            }

            totalDistance += distance;
            current = target;
        }

        System.out.println("Day 2 input 1 Answer: " + totalDistance);
    }

    private void solvePart2(String input) {
        int[] frequencies = new int[this.cycleLength];

        for (char instruction : input.toCharArray()) {
            int index = this.colors.indexOf(instruction);
            frequencies[index]++;
        }

        int current = 0;
        long totalDistance = 0;

        for (int i = 0; i < input.length(); i++) {

            for (int distance = this.cycleLength; distance > 0; distance--) {
                int target = (current + distance) % this.cycleLength;

                if (frequencies[target] == 0) continue;

                frequencies[target]--;
                totalDistance += distance;
                current = target;

                break;
            }
        }

        System.out.println("Day 2 input 2 Answer: " + totalDistance);
    }

}
