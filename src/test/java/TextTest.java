package typesPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TextTest {

    @Test
    void testSentenceCount() {
        Text text = new Text("Hello world. How are you? I am fine!");
        assertEquals(3, text.getSentenceCount());
    }

    @Test
    void testSentenceCountSingle() {
        Text text = new Text("Only one sentence.");
        assertEquals(1, text.getSentenceCount());
    }

    @Test
    void testEqualsTrue() {
        assertEquals(
                new Text("Hello. World."),
                new Text("Hello. World."));
    }

    @Test
    void testEqualsFalse() {
        assertNotEquals(
                new Text("Hello."),
                new Text("World."));
    }

    @Test
    void testHashCodeConsistency() {
        assertEquals(
                new Text("Test text.").hashCode(),
                new Text("Test text.").hashCode());
    }
}