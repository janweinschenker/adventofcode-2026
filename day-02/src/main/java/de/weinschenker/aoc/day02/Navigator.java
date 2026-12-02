package de.weinschenker.aoc.day02;

import de.weinschenker.aoc.common.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Navigator {

    private Navigator() {
        // private constructor to prevent instantiation
    }

    public static int navigate(final String filePathPath, final String filePathProgram ) {
        return navigate(filePathPath, filePathProgram, Navigator::travel);
    }

    public static int navigateFurthest(final String filePathPath, final String filePathProgram) {
        return navigate(filePathPath, filePathProgram, Navigator::travelFurthest);
    }

    private static int navigate(final String filePathPath, final String filePathProgram, final TravelStrategy strategy) {

        final List<String> pathList = FileUtil.parseFileAsString(filePathPath);
        final List<String> programList = FileUtil.parseFileAsString(filePathProgram);
        final String program = Objects.requireNonNull(programList.getFirst(), "Path file is empty");

        final String path = pathList.getFirst();

        return strategy.travel(path, getStart(pathList), program);
    }

    @FunctionalInterface
    private interface TravelStrategy {
        int travel(String path, int start, String program);
    }

    static int travel(final String path, final int start, final String program) {
        int position = start;
        int distance = 0;

        for (int i = 0; i < program.length(); i++) {
            final int steps = stepsToNext(path, position, program.charAt(i));
            position = (position + steps) % path.length();
            distance += steps;
        }
        return distance;
    }

    static int travelFurthest(final String path, final int start, final String program) {
        final Map<Character, Integer> remaining = new TreeMap<>();
        for (final char color : program.toCharArray()) {
            remaining.merge(color, 1, Integer::sum);
        }

        int position = start;
        int distance = 0;

        for (int i = 0; i < program.length(); i++) {
            char bestColor = 0;
            int bestSteps = 0;
            for (final char color : remaining.keySet()) {
                final int steps = stepsToNext(path, position, color);
                if (steps > bestSteps) {
                    bestSteps = steps;
                    bestColor = color;
                }
            }
            remaining.computeIfPresent(bestColor, (color, count) -> count == 1 ? null : count - 1);
            position = (position + bestSteps) % path.length();
            distance += bestSteps;
        }
        return distance;
    }

    private static int stepsToNext(final String path, final int position, final char color) {
        for (int steps = 1; steps <= path.length(); steps++) {
            if (path.charAt((position + steps) % path.length()) == color) {
                return steps;
            }
        }
        throw new IllegalArgumentException("Unknown waypoint color: " + color);
    }


    private static int getStart(final List<String> pathList) {
        String position = Objects.requireNonNull(pathList.get(1),"Path file is empty");
        return position.indexOf("^");
    }
}
