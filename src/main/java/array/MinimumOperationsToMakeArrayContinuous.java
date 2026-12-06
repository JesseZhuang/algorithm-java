package array;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/">LeetCode 2009</a>, medium.
 * A continuous array of length n contains n distinct consecutive values.
 * Both methods preserve the input array.
 */
public final class MinimumOperationsToMakeArrayContinuous {

    private MinimumOperationsToMakeArrayContinuous() {
    }

    /** Sort and deduplicate, then scan with a sliding window. O(n log n) time, O(n) extra space. */
    public static int minOperations(int[] nums) {
        int[] sorted = nums.clone();
        int uniqueCount = sortAndCompact(sorted);
        int longestWindow = 0;
        int right = 0;
        for (int left = 0; left < uniqueCount; left++) {
            long limit = (long) sorted[left] + nums.length - 1;
            while (right < uniqueCount && sorted[right] <= limit) {
                right++;
            }
            longestWindow = Math.max(longestWindow, right - left);
        }
        return nums.length - longestWindow;
    }

    /** Sort and deduplicate, then find each window's upper bound. O(n log n) time, O(n) extra space. */
    public static int minOperationsBinarySearch(int[] nums) {
        int[] sorted = nums.clone();
        int uniqueCount = sortAndCompact(sorted);
        int longestWindow = 0;
        for (int left = 0; left < uniqueCount; left++) {
            long limit = (long) sorted[left] + nums.length - 1;
            int low = left + 1;
            int high = uniqueCount;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (sorted[mid] <= limit) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            longestWindow = Math.max(longestWindow, low - left);
        }
        return nums.length - longestWindow;
    }

    private static int sortAndCompact(int[] values) {
        Arrays.sort(values);
        int uniqueCount = 0;
        for (int value : values) {
            if (uniqueCount == 0 || values[uniqueCount - 1] != value) {
                values[uniqueCount++] = value;
            }
        }
        return uniqueCount;
    }
}
