package typesPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LetterTest {

    @Test
    void testGetValue() {
        Letter letter = new Letter('A');
        assertEquals('A', letter.getValue());
    }

    @Test
    void testToString() {
        Letter letter = new Letter('Z');
        assertEquals("Z", letter.toString());
    }

    @Test
    void testEqualsTrue() {
        assertEquals(new Letter('a'), new Letter('a'));
    }

    @Test
    void testEqualsFalse() {
        assertNotEquals(new Letter('a'), new Letter('b'));
    }

    @Test
    void testHashCodeConsistency() {
        assertEquals(new Letter('x').hashCode(), new Letter('x').hashCode());
    }
}