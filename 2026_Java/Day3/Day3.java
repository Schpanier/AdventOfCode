private static final String EXAMPLE = """
        #..#..#
                       .......
                       .......
                       #..#..#
                       .......
                       .......
                       #..#..#
        """;

void main() throws IOException {
    List<String> lines = Files.readAllLines(Path.of("2026_Java/Day3/input.txt"));

    long start = System.nanoTime();
    IO.println("Part 1 Example: " + part1(EXAMPLE.lines().toList()));
    IO.println("Part 1: " + part1(lines));
    IO.println("Part 2 Example: " + part2(EXAMPLE.lines().toList()));
    IO.println("Part 2: " + part2(lines));
    System.out.printf("Time elapsed: %.3fs%n", (System.nanoTime() - start) / 1e9);
}

static String part1(List<String> lines) {

    Set<Coordinate> coordinates = getCoordinates(lines);

    Set<Carre> result = new HashSet<>();

    for (Coordinate coordinate1 : coordinates) {
        for (Coordinate coordinate2 : coordinates) {
            if (coordinate1.x() < coordinate2.x() && coordinate1.y() == coordinate2.y()) {
                int d = coordinate2.x() - coordinate1.x();
                Coordinate coordinate3 = new Coordinate(coordinate1.x(), coordinate1.y() + d);
                Coordinate coordinate4 = new Coordinate(coordinate2.x(), coordinate2.y() + d);
                if (coordinates.contains(coordinate3) &&
                        coordinates.contains(coordinate4)) {
                    //  System.out.println("Trouvé : " + " " + coordinate1 + " " + coordinate2 + " " + coordinate3 + " " + coordinate4);
                    result.add(new Carre(new HashSet<>(List.of(coordinate1, coordinate2, coordinate3, coordinate4))));
                }
            }
        }
    }

    return String.valueOf((long) result.size());
}

static String part2(List<String> lines) {

    Set<Coordinate> coordinates = getCoordinates(lines);

    Set<Carre> result = new HashSet<>();

    for (Coordinate coordinate1 : coordinates) {
        for (Coordinate coordinate2 : coordinates) {
            if (coordinate1.equals(coordinate2)) {
                continue;
            }
            int dx = coordinate2.x() - coordinate1.x();
            int dy = coordinate2.y() - coordinate1.y();
            Coordinate coordinate3 = new Coordinate(coordinate1.x() - dy, coordinate1.y() + dx);
            Coordinate coordinate4 = new Coordinate(coordinate2.x() - dy, coordinate2.y() + dx);
            if (coordinates.contains(coordinate3) && coordinates.contains(coordinate4)) {
                result.add(new Carre(new HashSet<>(List.of(coordinate1, coordinate2, coordinate3, coordinate4))));
            }
        }
    }

    return String.valueOf((long) result.size());
}

private static Set<Coordinate> getCoordinates(List<String> lines) {
    Set<Coordinate> coordinates = new HashSet<>();

    for (int i = 0; i < lines.size(); i++) {
        String line = lines.get(i).strip();
        for (int j = 0; j < line.length(); j++) {
            char c = line.charAt(j);
            if (c == '#') {
                coordinates.add(new Coordinate(j, i));
            }
        }
    }
    return coordinates;
}

record Coordinate(int x, int y) {
}

record Carre(Set<Coordinate> coordonees) {
}


