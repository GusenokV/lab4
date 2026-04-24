package typesPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class WordTest {

    @Test
    void testToStringFromString() {
        Word word = new Word("Hello");
        assertEquals("Hello", word.toString());
    }

    @Test
    void testLength() {
        Word word = new Word("Java");
        assertEquals(4, word.length());
    }

    @Test
    void testLettersCorrect() {
        Word word = new Word("Hi");
        assertEquals('H', word.getLetters()[0].getValue());
        assertEquals('i', word.getLetters()[1].getValue());
    }

    @Test
    void testEqualsTrue() {
        assertEquals(new Word("Test"), new Word("Test"));
    }

    @Test
    void testEqualsFalse() {
        assertNotEquals(new Word("abc"), new Word("xyz"));
    }

    @Test
    void testHashCodeConsistency() {
        assertEquals(new Word("code").hashCode(), new Word("code").hashCode());
    }
}