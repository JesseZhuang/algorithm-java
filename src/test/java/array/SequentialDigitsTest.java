package array;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SequentialDigitsTest {
    @Test
    void sequentialDigitsReturnsSortedInclusiveRangeResults() {
        assertEquals(List.of(12), SequentialDigits.sequentialDigits(12, 12));
        assertEquals(List.of(123, 234), SequentialDigits.sequentialDigits(100, 300));
        assertEquals(List.of(1234, 2345, 3456, 4567, 5678, 6789, 12345),
                SequentialDigits.sequentialDigits(1000, 13000));
        assertEquals(List.of(234, 345, 456, 567, 678), SequentialDigits.sequentialDigits(234, 678));
        assertEquals(List.of(), SequentialDigits.sequentialDigits(10, 11));
        assertEquals(List.of(12345678, 23456789, 123456789),
                SequentialDigits.sequentialDigits(12345678, 1_000_000_000));
    }

    @Test
    void sequentialDigitsBySubstringReturnsSortedInclusiveRangeResults() {
        assertEquals(List.of(12), SequentialDigits.sequentialDigitsBySubstring(12, 12));
        assertEquals(List.of(123, 234), SequentialDigits.sequentialDigitsBySubstring(100, 300));
        assertEquals(List.of(1234, 2345, 3456, 4567, 5678, 6789, 12345),
                SequentialDigits.sequentialDigitsBySubstring(1000, 13000));
        assertEquals(List.of(234, 345, 456, 567, 678),
                SequentialDigits.sequentialDigitsBySubstring(234, 678));
        assertEquals(List.of(), SequentialDigits.sequentialDigitsBySubstring(10, 11));
        assertEquals(List.of(12345678, 23456789, 123456789),
                SequentialDigits.sequentialDigitsBySubstring(12345678, 1_000_000_000));
    }
}
