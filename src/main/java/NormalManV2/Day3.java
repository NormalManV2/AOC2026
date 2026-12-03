package NormalManV2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day3 {

    public void solve() throws IOException {
        Path inputPath = Path.of("src/main/resources/input3.txt");
        List<String> map = Files.readAllLines(inputPath);
        System.out.println("Day 3 input 1 Answer: " + countSquares(map));
        System.out.println("Day 3 input 2 Answer: " + countSquaresAtAnyRotation(map));
    }

    long countSquares(List<String> map) {
        if (map.isEmpty()) {
            return 0;
        }

        int height = map.size();
        int width = map.getFirst().length();
        long squares = 0;

        for (int row = 0; row < height; row++) {
            String top = map.get(row);
            for (int column = 0; column < width; column++) {
                if (top.charAt(column) != '#') {
                    continue;
                }

                int maxSide = Math.min(width - column - 1, height - row - 1);
                for (int side = 1; side <= maxSide; side++) {
                    int right = column + side;
                    String bottom = map.get(row + side);
                    if (top.charAt(right) == '#'
                            && bottom.charAt(column) == '#'
                            && bottom.charAt(right) == '#') {
                        squares++;
                    }
                }
            }
        }

        return squares;
    }

    long countSquaresAtAnyRotation(List<String> map) {
        List<Tree> trees = new ArrayList<>();
        for (int row = 0; row < map.size(); row++) {
            String line = map.get(row);
            for (int column = 0; column < line.length(); column++) {
                if (line.charAt(column) == '#') {
                    trees.add(new Tree(row, column));
                }
            }
        }

        long squares = 0;
        for (int first = 0; first < trees.size(); first++) {
            Tree top = trees.get(first);
            for (int second = first + 1; second < trees.size(); second++) {
                Tree right = trees.get(second);
                int rowStep = right.row() - top.row();
                int columnStep = right.column() - top.column();
                if (columnStep <= 0) {
                    continue;
                }

                if (hasTree(map, top.row() + columnStep, top.column() - rowStep)
                        && hasTree(map, right.row() + columnStep, right.column() - rowStep)) {
                    squares++;
                }
            }
        }

        return squares;
    }

    private boolean hasTree(List<String> map, int row, int column) {
        if (row < 0 || row >= map.size()) {
            return false;
        }

        String line = map.get(row);
        return column >= 0 && column < line.length() && line.charAt(column) == '#';
    }

    private record Tree(int row, int column) {
    }
}
