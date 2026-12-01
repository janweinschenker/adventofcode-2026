package de.weinschenker.aoc;

import de.weinschenker.aoc.day01.Counter;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        final int mostFrequent = Counter.countMostFrequentOccurrences("numbers.txt");
        final int leastFrequent = Counter.countLeastFrequentOccurrences("numbers.txt");

        System.out.println(String.format("The solution for most frequest is: %d", mostFrequent));
        System.out.println(String.format("The solution for lest frequest is: %d", leastFrequent));
    }
}
