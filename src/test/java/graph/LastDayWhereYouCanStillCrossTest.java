package graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LastDayWhereYouCanStillCrossTest {

    @Test
    void example1() {
        assertBoth(2, 2, new int[][]{{1, 1}, {2, 1}, {1, 2}, {2, 2}}, 2);
    }

    @Test
    void example2() {
        assertBoth(2, 2, new int[][]{{1, 1}, {1, 2}, {2, 1}, {2, 2}}, 1);
    }

    @Test
    void example3() {
        assertBoth(3, 3, new int[][]{
                {1, 2}, {2, 1}, {3, 3}, {2, 2}, {1, 1}, {1, 3}, {2, 3}, {3, 2}, {3, 1}
        }, 3);
    }

    @Test
    void crossingCanSurviveUntilOneDayBeforeAllCellsFlood() {
        assertBoth(2, 3, new int[][]{
                {1, 1}, {1, 2}, {1, 3}, {2, 1}, {2, 2}, {2, 3}
        }, 2);
    }

    private void assertBoth(int row, int col, int[][] cells, int expected) {
        assertEquals(expected, LastDayWhereYouCanStillCross.latestDayToCrossBfs(row, col, cells));
        assertEquals(expected, LastDayWhereYouCanStillCross.latestDayToCrossUnionFind(row, col, cells));
    }
}
