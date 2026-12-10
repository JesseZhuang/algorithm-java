package heap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IPOTest {

    @Test
    void example1() {
        IPO.Solution solution = new IPO.Solution();

        assertEquals(4, solution.findMaximizedCapital(
                2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1}));
    }

    @Test
    void noProjectsAreAffordable() {
        IPO.Solution solution = new IPO.Solution();

        assertEquals(0, solution.findMaximizedCapital(
                2, 0, new int[]{5, 10}, new int[]{3, 5}));
    }

    @Test
    void allProjectsAreAffordable() {
        IPO.Solution solution = new IPO.Solution();

        assertEquals(7, solution.findMaximizedCapital(
                2, 2, new int[]{1, 2, 3}, new int[]{0, 1, 2}));
    }

    @Test
    void kExceedsNumberOfProjects() {
        IPO.Solution solution = new IPO.Solution();

        assertEquals(3, solution.findMaximizedCapital(
                5, 0, new int[]{1, 2}, new int[]{0, 0}));
    }
}
