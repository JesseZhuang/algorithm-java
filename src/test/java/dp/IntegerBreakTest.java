package dp;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntegerBreakTest {

    @ParameterizedTest
    @CsvSource({
            "2, 1",
            "3, 2",
            "4, 4",
            "5, 6",
            "7, 12",
            "8, 18",
            "10, 36",
            "58, 1549681956",
    })
    void greedyAndDynamicProgrammingMatchExpectedProducts(int n, int expected) {
        assertEquals(expected, IntegerBreak.integerBreakGreedy(n));
        assertEquals(expected, IntegerBreak.integerBreakDP(n));
    }
}
