package planner;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static planner.ReadingPlanner.pagesPerDay;

class ReadingPlannerTest {
    @Test
    void roundsUpWhenPagesDoNotDivideEvenly() {
        assertEquals(35, pagesPerDay(320, 80, 7));
    }

    @Test
    void keepsExactQuotient() {
        assertEquals(30, pagesPerDay(320, 80, 8));
    }

    @Test
    void finishedBookNeedsNoReading() {
        assertEquals(0, pagesPerDay(320, 320, 7));
    }

    @Test
    void handlesMoreDaysThanPages() {
        assertEquals(1, pagesPerDay(15, 13, 30));
    }

    @Test
    void roundsUpWithoutOverflow() {
        assertEquals(1_073_741_824, pagesPerDay(Integer.MAX_VALUE, 0, 2));
    }

    @Test
    void rejectsNonPositiveBookSize() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(0, 0, 7));
    }

    @Test
    void rejectsNegativeReadCount() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, -1, 7));
    }

    @Test
    void rejectsReadCountAboveTotal() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 101, 7));
    }

    @Test
    void rejectsNonPositiveDays() {
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> pagesPerDay(100, 0, -1));
    }
}
