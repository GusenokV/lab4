package typesPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SentenceTest {

    @Test
    void testWordCount() {
        Sentence sentence = new Sentence("Hello world.");
        assertEquals(2, sentence.getWordCount());
    }

    @Test
    void testNormalizesMultipleSpaces() {
        Sentence s1 = new Sentence("Hello   world.");
        Sentence s2 = new Sentence("Hello world.");
        assertEquals(s1.getWordCount(), s2.getWordCount());
    }

    @Test
    void testNormalizesTabCharacters() {
        Sentence sentence = new Sentence("Hello\t\tworld.");
        assertEquals(2, sentence.getWordCount());
    }

    @Test
    void testEqualsTrue() {
        assertEquals(new Sentence("Hi there."), new Sentence("Hi there."));
    }

    @Test
    void testEqualsFalse() {
        assertNotEquals(new Sentence("Hello."), new Sentence("World."));
    }

    @Test
    void testHashCodeConsistency() {
        assertEquals(
                new Sentence("Same.").hashCode(),
                new Sentence("Same.").hashCode());
    }
}