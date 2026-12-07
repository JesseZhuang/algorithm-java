package dp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UniquePathsIITest {

    private static void check(int expected, int[][] grid) {
        assertEquals(expected, UniquePathsII.uniquePathsWithObstacles(grid));
        assertEquals(expected, UniquePathsII.uniquePathsWithObstacles2D(grid));
    }

    private static int[][] open(int size) {
        return new int[size][size];
    }

    @Test
    void testExample1() {
        check(2, new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}});
    }

    @Test
    void testExample2() {
        check(1, new int[][]{{0, 1}, {0, 0}});
    }

    @Test
    void testSingleCell() {
        check(1, new int[][]{{0}});
        check(0, new int[][]{{1}});
    }

    @Test
    void testStartOrEndBlocked() {
        check(0, new int[][]{{1, 0}, {0, 0}});
        check(0, new int[][]{{0, 0}, {0, 1}});
    }

    @Test
    void testSingleRowAndColumn() {
        check(0, new int[][]{{0, 1, 0}});
        check(1, new int[][]{{0}, {0}, {0}});
    }

    @Test
    void testWall() {
        check(0, new int[][]{{0, 0}, {1, 1}, {0, 0}});
    }

    @Test
    void testLarge() {
        check(601080390, open(17));
        int[][] grid = open(17);
        grid[8][8] = 1;
        check(601080390 - 12870 * 12870, grid);
    }
}
