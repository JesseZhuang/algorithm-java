package string;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MakeTheStringGreatTest {

    @Test void preservesAlreadyGoodString() {
        assertEquals("aBcD", MakeTheStringGreat.makeGood("aBcD"));
    }

    @Test void cancelsAdjacentOppositeCaseLetters() {
        assertEquals("leetcode", MakeTheStringGreat.makeGood("leEeetcode"));
    }

    @Test void cancelsNewlyAdjacentPairs() {
        assertEquals("xY", MakeTheStringGreat.makeGood("xabBAzZY"));
    }

    @Test void preservesRepeatedSameCaseLetters() {
        assertEquals("aaBB", MakeTheStringGreat.makeGood("aaBB"));
    }

    @Test void preservesSingleCharacter() {
        assertEquals("s", MakeTheStringGreat.makeGood("s"));
    }

    @Test void canCancelEntireString() {
        assertEquals("", MakeTheStringGreat.makeGood("abBAcC"));
    }
}
