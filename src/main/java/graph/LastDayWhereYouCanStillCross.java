package graph;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 1970: Last Day Where You Can Still Cross.
 *
 * <p>Cells are flooded in the given 1-based order. Return the last day on which a land path can
 * connect any cell in the top row to any cell in the bottom row.</p>
 */
public final class LastDayWhereYouCanStillCross {

    private LastDayWhereYouCanStillCross() {
    }

    /**
     * Binary search the last feasible day; BFS checks whether a land crossing remains.
     * Time: O(row * col * log(row * col)); space: O(row * col).
     */
    public static int latestDayToCrossBfs(int row, int col, int[][] cells) {
        int[][] floodDay = new int[row][col];
        for (int i = 0; i < cells.length; i++) {
            floodDay[cells[i][0] - 1][cells[i][1] - 1] = i + 1;
        }

        int low = 0;
        int high = cells.length;
        int latest = 0;
        while (low <= high) {
            int day = low + (high - low) / 2;
            if (canCross(day, row, col, floodDay)) {
                latest = day;
                low = day + 1;
            } else {
                high = day - 1;
            }
        }
        return latest;
    }

    private static boolean canCross(int day, int row, int col, int[][] floodDay) {
        boolean[][] visited = new boolean[row][col];
        Queue<Integer> queue = new ArrayDeque<>();
        for (int c = 0; c < col; c++) {
            if (floodDay[0][c] > day) {
                visited[0][c] = true;
                queue.offer(c);
            }
        }

        int[] rowStep = {-1, 1, 0, 0};
        int[] colStep = {0, 0, -1, 1};
        while (!queue.isEmpty()) {
            int cell = queue.remove();
            int r = cell / col;
            int c = cell % col;
            if (r == row - 1) {
                return true;
            }

            for (int direction = 0; direction < rowStep.length; direction++) {
                int nextRow = r + rowStep[direction];
                int nextCol = c + colStep[direction];
                if (nextRow < 0 || nextRow >= row || nextCol < 0 || nextCol >= col
                        || visited[nextRow][nextCol] || floodDay[nextRow][nextCol] <= day) {
                    continue;
                }
                visited[nextRow][nextCol] = true;
                queue.offer(nextRow * col + nextCol);
            }
        }
        return false;
    }

    /**
     * Reverse the flood order and join adjacent land cells with union-find.
     * Time: O(row * col * alpha(row * col)); space: O(row * col).
     */
    public static int latestDayToCrossUnionFind(int row, int col, int[][] cells) {
        int totalCells = row * col;
        int top = totalCells;
        int bottom = totalCells + 1;
        boolean[][] land = new boolean[row][col];
        DisjointSet sets = new DisjointSet(totalCells + 2);
        int[] rowStep = {-1, 1, 0, 0};
        int[] colStep = {0, 0, -1, 1};

        for (int i = cells.length - 1; i >= 0; i--) {
            int r = cells[i][0] - 1;
            int c = cells[i][1] - 1;
            land[r][c] = true;
            int cell = r * col + c;
            if (r == 0) {
                sets.union(cell, top);
            }
            if (r == row - 1) {
                sets.union(cell, bottom);
            }

            for (int direction = 0; direction < rowStep.length; direction++) {
                int nextRow = r + rowStep[direction];
                int nextCol = c + colStep[direction];
                if (nextRow >= 0 && nextRow < row && nextCol >= 0 && nextCol < col
                        && land[nextRow][nextCol]) {
                    sets.union(cell, nextRow * col + nextCol);
                }
            }

            if (sets.connected(top, bottom)) {
                // Reopening cells[i] restores the grid after day i (0-indexed).
                return i;
            }
        }
        return 0;
    }

    private static final class DisjointSet {
        private final int[] parent;
        private final int[] size;

        private DisjointSet(int count) {
            parent = new int[count];
            size = new int[count];
            for (int i = 0; i < count; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        private int find(int value) {
            if (parent[value] != value) {
                parent[value] = find(parent[value]);
            }
            return parent[value];
        }

        private void union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return;
            }
            if (size[firstRoot] < size[secondRoot]) {
                int swap = firstRoot;
                firstRoot = secondRoot;
                secondRoot = swap;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
        }

        private boolean connected(int first, int second) {
            return find(first) == find(second);
        }
    }
}
