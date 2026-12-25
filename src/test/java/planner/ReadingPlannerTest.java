package planner;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static planner.ReadingPlanner.pagesPerDay;

class ReadingPlannerTest {
    @Test
    void dividesEvenly() {
        assertEquals(30, pagesPerDay(320, 80, 8));
    }

    @Test
    void roundsUp() {
        assertEquals(35, pagesPerDay(320, 80, 7));
        assertEquals(1, pagesPerDay(15, 13, 30));
    }

    @Test
    void bookIsFinished() {
        assertEquals(0, pagesPerDay(320, 320, 7));
    }

    @Test
    void invalidPages() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(0, 0, 7));
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, -1, 7));
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 101, 7));
    }

    @Test
    void invalidDays() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 0, -1));
    }
}
