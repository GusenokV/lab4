package typesPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PunctuationTest {

    @Test
    void testGetValue() {
        Punctuation p = new Punctuation('.');
        assertEquals('.', p.getValue());
    }

    @Test
    void testToString() {
        Punctuation p = new Punctuation('!');
        assertEquals("!", p.toString());
    }

    @Test
    void testEqualsTrue() {
        assertEquals(new Punctuation(','), new Punctuation(','));
    }

    @Test
    void testEqualsFalse() {
        assertNotEquals(new Punctuation('.'), new Punctuation('!'));
    }

    @Test
    void testHashCodeConsistency() {
        assertEquals(new Punctuation('?').hashCode(), new Punctuation('?').hashCode());
    }
}