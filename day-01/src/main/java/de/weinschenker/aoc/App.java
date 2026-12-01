package de.weinschenker.aoc;

import de.weinschenker.aoc.day01.Counter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Day 1
 */
public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);
    public static final String FILE_NAME = "numbers.txt";

    public static void main(String[] args) {

        final int mostFrequent = Counter.countMostFrequentOccurrences(FILE_NAME);
        final int leastFrequent = Counter.countLeastFrequentOccurrences(FILE_NAME);

        LOG.info("The solution for most frequest is: {}", mostFrequent);
        LOG.info("The solution for least frequest is: {}", leastFrequent);
    }
}
