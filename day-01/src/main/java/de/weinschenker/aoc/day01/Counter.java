package de.weinschenker.aoc.day01;

import de.weinschenker.aoc.common.FileUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Counter {

    private static final Logger LOG = LoggerFactory.getLogger(Counter.class);

    private Counter() {
        // private constructor to prevent instantiation
    }


    public static int countLeastFrequentOccurrences(final String filePath) {
        final List<Map.Entry<Integer, Long>> sorted = getSorted(filePath);

        final var a = sorted.get(0).getKey();
        final var b = sorted.get(1).getKey();
        final var c = sorted.get(2).getKey();

        return a * b * c;
    }

    public static int countMostFrequentOccurrences(final String filePath) {
        final List<Map.Entry<Integer, Long>> sorted = getSorted(filePath);
        Collections.reverse(sorted);

        final var a = sorted.get(0).getKey();
        final var b = sorted.get(1).getKey();
        final var c = sorted.get(2).getKey();

        return a * b * c;
    }


    @SuppressWarnings("java:S6204")
    private static List<Map.Entry<Integer, Long>> getSorted(String filePath) {
        final List<Integer> numbers = Objects.requireNonNull(FileUtil.parseFile(filePath));
        final Map<Integer, Long> numbersFromFile = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return numbersFromFile.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());
    }

}
