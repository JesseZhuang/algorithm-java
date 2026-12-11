package binary_search;

import java.util.Arrays;

/**
 * LeetCode 1552, medium, tags: array, binary search, sorting.
 * Place m balls in distinct baskets to maximize the minimum distance between any two balls.
 */
public final class MagneticForce {

    private MagneticForce() {
    }

    /**
     * Sorts position in place. O(n log n + n log(R + 1)) time for coordinate range R.
     * The search uses O(1) extra space apart from the sort.
     */
    public static int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int low = 1;
        // The m - 1 gaps must fit within the full coordinate range.
        int high = (position[position.length - 1] - position[0]) / (m - 1);
        while (low < high) {
            int gap = low + (high - low + 1) / 2;
            if (canPlaceBalls(position, m, gap)) {
                low = gap;
            } else {
                high = gap - 1;
            }
        }
        return low;
    }

    private static boolean canPlaceBalls(int[] position, int m, int gap) {
        int placed = 1;
        int last = position[0];
        for (int i = 1; i < position.length; i++) {
            // The earliest eligible basket leaves the most room for remaining balls.
            if (position[i] - last >= gap) {
                last = position[i];
                placed++;
                if (placed == m) {
                    return true;
                }
            }
        }
        return false;
    }
}
