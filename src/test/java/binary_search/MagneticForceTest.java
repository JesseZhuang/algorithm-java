package binary_search;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MagneticForceTest {

    @Test
    void matchesFirstExample() {
        assertEquals(3, MagneticForce.maxDistance(new int[]{1, 2, 3, 4, 7}, 3));
    }

    @Test
    void sortsUnorderedBasketPositions() {
        assertEquals(4, MagneticForce.maxDistance(new int[]{9, 2, 5, 1, 4}, 3));
    }

    @Test
    void usesBothEndpointsForTwoBalls() {
        assertEquals(13, MagneticForce.maxDistance(new int[]{3, 6, 7, 16}, 2));
    }

    @Test
    void usesMinimumAdjacentGapWhenEveryBasketIsNeeded() {
        assertEquals(1, MagneticForce.maxDistance(new int[]{1, 5, 6, 12}, 4));
    }

    @Test
    void handlesMaximumCoordinateRange() {
        assertEquals(999_999_999, MagneticForce.maxDistance(new int[]{5, 4, 3, 2, 1, 1_000_000_000}, 2));
    }

    @Test
    void skipsNearbyBasketsAndAcceptsTheExactGap() {
        assertEquals(5, MagneticForce.maxDistance(new int[]{1, 2, 6, 7, 11, 12}, 3));
    }
}
