package de.weinschenker.aoc.day02;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        final int navigate = Navigator.navigate("path.txt", "program.txt");
        final int navigateFurthest = Navigator.navigateFurthest("path.txt", "program.txt");

        LOG.info("Result: {}", navigate);
        LOG.info("Result (rearranged program): {}", navigateFurthest);

    }
}
