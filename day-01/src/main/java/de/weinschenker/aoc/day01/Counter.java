package de.weinschenker.aoc.day01;

import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Counter {

    private Counter() {
        // private constructor to prevent instantiation
    }


    public static int countLeastFrequentOccurrences(final String filePath) {
        final var numbers = parseFile(filePath);
        final Map<Integer, Long> numbersFromFile = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        final List<Map.Entry<Integer, Long>> sorted = numbersFromFile.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        final var a = sorted.get(0).getKey();
        final var b = sorted.get(1).getKey();
        final var c = sorted.get(2).getKey();

        return a * b * c;
    }

    public static int countMostFrequentOccurrences(final String filePath) {
        final var numbers = parseFile(filePath);
        final Map<Integer, Long> numbersFromFile = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        final List<Map.Entry<Integer, Long>> sorted = numbersFromFile.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());
        Collections.reverse(sorted);

        final var a = sorted.get(0).getKey();
        final var b = sorted.get(1).getKey();
        final var c = sorted.get(2).getKey();

        return a * b * c;
    }


    public static List<Integer> parseFile(final String filePath) {
        try {
            final ClassLoader classloader = Thread.currentThread().getContextClassLoader();
            final InputStream is = Objects.requireNonNull(classloader.getResourceAsStream(filePath));
            final BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            final List<Integer> numbers = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                numbers.add(Integer.parseInt(line));
            }
            br.close();
            return numbers;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
