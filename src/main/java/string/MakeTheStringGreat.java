package string;

public final class MakeTheStringGreat {
    private MakeTheStringGreat() {}

    /** Time O(n) and space O(n), where n is the string length. */
    public static String makeGood(String s) {
        int caseDifference = 'a' - 'A';
        StringBuilder stack = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int top = stack.length() - 1;
            if (top >= 0 && Math.abs(stack.charAt(top) - current) == caseDifference) {
                stack.setLength(top);
            } else {
                stack.append(current);
            }
        }
        return stack.toString();
    }
}
