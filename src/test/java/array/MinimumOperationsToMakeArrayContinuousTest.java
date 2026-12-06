package array;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MinimumOperationsToMakeArrayContinuousTest {

    @ParameterizedTest(name = "{0}")
    @MethodSource("cases")
    void findsMinimumWithSlidingWindow(String description, int[] nums, int expected) {
        assertEquals(expected, MinimumOperationsToMakeArrayContinuous.minOperations(nums));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("cases")
    void findsMinimumWithBinarySearch(String description, int[] nums, int expected) {
        assertEquals(expected, MinimumOperationsToMakeArrayContinuous.minOperationsBinarySearch(nums));
    }

    @Test
    void leavesInputUnchanged() {
        int[] nums = {8, 4, 5, 5, 7};
        int[] original = nums.clone();

        MinimumOperationsToMakeArrayContinuous.minOperations(nums);
        assertArrayEquals(original, nums);

        MinimumOperationsToMakeArrayContinuous.minOperationsBinarySearch(nums);
        assertArrayEquals(original, nums);
    }

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of("unsorted continuous example", new int[]{4, 2, 5, 3}, 0),
                Arguments.of("example with one missing value", new int[]{1, 2, 3, 5, 6}, 1),
                Arguments.of("example with widely separated values", new int[]{1, 10, 100, 1000}, 3),
                Arguments.of("already continuous", new int[]{7, 8, 9}, 0),
                Arguments.of("one duplicate in the best window", new int[]{8, 4, 5, 5, 7}, 1),
                Arguments.of("all duplicates", new int[]{7, 7, 7, 7}, 3),
                Arguments.of("single element", new int[]{8}, 0),
                Arguments.of("best window follows a gap", new int[]{1, 10, 12, 13}, 1),
                Arguments.of("best window ends at one billion", new int[]{1_000_000_000, 999_999_997, 999_999_999, 5}, 1)
        );
    }
}
