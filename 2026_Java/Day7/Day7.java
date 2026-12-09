import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day7 {

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("2026_Java/Day7/input.txt"));
        List<String> linesExample = Files.readAllLines(Path.of("2026_Java/Day7/example.txt"));

        long start = System.nanoTime();
        System.out.println("Part 1 Example: " + part1(linesExample));
        System.out.println("Part 1: " + part1(lines));
        System.out.printf("Time elapsed: %.3fs%n", (System.nanoTime() - start) / 1e9);
    }

    static String part1(List<String> lines) {
        Map<String, List<String>> linesMap = new HashMap<>();
        Map<String, Coordinate> coordinates = new HashMap<>();

        lines.forEach(line -> {
            String[] parts = line.split(" ");
            linesMap.put(parts[0], List.of(parts));
        });

        Coordinate result = getCoordinates("SHOVEL", linesMap, coordinates);

        return result.x() + "," + result.y();
    }

    static Coordinate getCoordinates(String objective, Map<String, List<String>> linesMap,
            Map<String, Coordinate> coordinates) {
        if (coordinates.containsKey(objective)) {
            return coordinates.get(objective);
        }

        List<String> objLine = linesMap.get(objective);

        if (objLine.contains("at")) {
            objLine.stream().filter(part -> part.contains(",")).forEach(part -> {
                List<String> subParts = List.of(part.split(","));
                coordinates.put(objective,
                        new Coordinate(Long.parseLong(subParts.get(0)), Long.parseLong(subParts.get(1))));
            });
        }

        if (objLine.contains("between")) {
            String firstLetter = objLine.get(objLine.size() - 3);
            String lastLetter = objLine.get(objLine.size() - 1);
            Coordinate firstCoord = getCoordinates(firstLetter, linesMap, coordinates);
            Coordinate lastCoord = getCoordinates(lastLetter, linesMap, coordinates);
            Coordinate newCoord = new Coordinate((firstCoord.x() + lastCoord.x()) / 2,
                    (firstCoord.y() + lastCoord.y()) / 2);
            coordinates.put(objective, newCoord);
        }

        if (objLine.contains("from")) {
            String lastLetter = objLine.get(objLine.size() - 1);
            Coordinate lastCoord = getCoordinates(lastLetter, linesMap, coordinates);
            Coordinate diff = objLine.stream().filter(part -> part.contains(",")).map(part -> {
                List<String> subParts = List.of(part.split(","));
                return new Coordinate(Long.parseLong(subParts.get(0)), Long.parseLong(subParts.get(1)));
            }).findFirst().orElse(new Coordinate(0, 0));

            Coordinate newCoord = new Coordinate(lastCoord.x() + diff.x(),
                    lastCoord.y() + diff.y());
            coordinates.put(objective, newCoord);
        }

        return coordinates.get(objective);
    }

    record Coordinate(long x, long y) {
    }

}