package de.weinschenker.aoc.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FileUtil {

    private static final Logger LOG = LoggerFactory.getLogger(FileUtil.class);

    private FileUtil() {
        // private constructor to prevent instantiation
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
            LOG.error("Error reading file: {}", filePath, e);
            return List.of();
        }
    }

    public static List<String> parseFileAsString(final String filePath) {
        try {
            final ClassLoader classloader = Thread.currentThread().getContextClassLoader();
            final InputStream is = Objects.requireNonNull(classloader.getResourceAsStream(filePath));
            final BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            final List<String> lines = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
            br.close();
            return lines;
        } catch (IOException e) {
            LOG.error("Error reading file: {}", filePath, e);
            return List.of();
        }
    }
}
