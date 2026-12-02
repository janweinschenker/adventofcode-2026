package de.weinschenker.aoc.day02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NavigatorTest {

    private static final String PATH = "roygbv";

    @ParameterizedTest
    @CsvSource({
            "obbvb, 16",
            "roygbv, 11",
            "vbgyor, 30",
            "vvvvvv, 35"
    })
    void travelReturnsDistanceOfPuzzleExamples(final String program, final int expected) {
        assertEquals(expected, Navigator.travel(PATH, 0, program));
    }

    @Test
    void travelWrapsAroundWhenProgramExceedsPathLength() {
        assertEquals(6 * 100, Navigator.travel(PATH, 0, "r".repeat(100)));
    }

    @Test
    void travelRejectsUnknownColor() {
        assertThrows(IllegalArgumentException.class, () -> Navigator.travel(PATH, 0, "s"));
    }

    @Test
    void navigateReadsPathAndProgramFromFiles() {
        assertEquals(3585, Navigator.navigate("path.txt", "program.txt"));
    }

    @ParameterizedTest
    @CsvSource({
            "rybryb, 32",
            "rrbbyy, 32",
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103"
    })
    void travelFurthestReturnsDistanceOfRearrangedPuzzleExamples(final String program, final int expected) {
        assertEquals(expected, Navigator.travelFurthest(PATH, 0, program));
    }

    @Test
    void navigateFurthestReadsPathAndProgramFromFiles() {
        assertEquals(5977, Navigator.navigateFurthest("path.txt", "program.txt"));
    }
}
