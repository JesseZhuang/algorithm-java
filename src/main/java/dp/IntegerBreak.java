package dp;

/** LeetCode 343: Integer Break. */
public final class IntegerBreak {

    private IntegerBreak() {
    }

    /**
     * Greedily take factors of 3, leaving a final remainder of 2, 3, or 4.
     * Time: O(n), because each iteration removes 3 from n. Space: O(1).
     */
    public static int integerBreakGreedy(int n) {
        if (n <= 3) return n - 1;

        int product = 1;
        while (n > 4) {
            product *= 3;
            n -= 3;
        }
        return product * n;
    }

    /**
     * Try each first part and use the best product for the remainder.
     * Time: O(n^2), from the nested total/first loops. Space: O(n) for best products.
     */
    public static int integerBreakDP(int n) {
        int[] best = new int[n + 1];
        best[1] = 1;

        for (int total = 2; total <= n; total++) { // O(n) totals
            for (int first = 1; first < total; first++) { // O(n) splits per total
                int remainder = total - first;
                best[total] = Math.max(best[total], first * Math.max(remainder, best[remainder]));
            }
        }
        return best[n];
    }
}
