package array;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/** LeetCode 1291: return numbers whose digits increase consecutively. */
public final class SequentialDigits {
    private static final String DIGITS = "123456789";

    private SequentialDigits() {}

    public static List<Integer> sequentialDigits(int low, int high) {
        // O(1) time and space for the fixed 9-digit input limit (at most 45 BFS states).
        List<Integer> result = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        for (int digit = 1; digit <= 9; digit++) {
            queue.add(digit);
        }

        while (!queue.isEmpty()) {
            int value = queue.remove();
            if (value >= low && value <= high) {
                result.add(value);
            }

            int lastDigit = value % 10;
            if (lastDigit < 9) {
                int next = value * 10 + lastDigit + 1;
                if (next <= high) {
                    queue.add(next);
                }
            }
        }

        Collections.sort(result);
        return result;
    }

    public static List<Integer> sequentialDigitsBySubstring(int low, int high) {
        // O(1) time and space for the fixed 9-digit input limit (at most 36 substrings).
        List<Integer> result = new ArrayList<>();
        for (int length = 2; length <= DIGITS.length(); length++) {
            for (int start = 0; start + length <= DIGITS.length(); start++) {
                int value = Integer.parseInt(DIGITS.substring(start, start + length));
                if (value >= low && value <= high) {
                    result.add(value);
                }
            }
        }
        return result;
    }
}
