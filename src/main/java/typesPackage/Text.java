package typesPackage;

import java.util.Arrays;

public class Text {

    /** The sentences that make up this text. */
    private final Sentence[] sentences;

    /**
     * Constructs a {@code Text} from a plain {@code String}.
     *
     * <p>The string is split into sentences wherever a '.', '!', or '?'
     * appears, and each resulting token is wrapped in a {@link Sentence}.
     *
     * @param text the source string
     */
    public Text(String text) {
        // Split on sentence-ending punctuation, keeping the delimiter
        String[] parts = text.split("(?<=[.!?])\\s*");
        sentences = new Sentence[parts.length];
        for (int i = 0; i < parts.length; i++) {
            sentences[i] = new Sentence(parts[i].trim());
        }
    }

    /**
     * Constructs a {@code Text} directly from an array of {@link Sentence} objects.
     *
     * @param sentences the sentence array
     */
    public Text(Sentence[] sentences) {
        this.sentences = Arrays.copyOf(sentences, sentences.length);
    }

    /**
     * Returns the sentences of this text.
     *
     * @return array of sentences
     */
    public Sentence[] getSentences() {
        return Arrays.copyOf(sentences, sentences.length);
    }

    /**
     * Returns the number of sentences in this text.
     *
     * @return sentence count
     */
    public int getSentenceCount() {
        return sentences.length;
    }

    /**
     * Returns the full string representation of this text,
     * reconstructed from its sentences separated by a space.
     *
     * @return the text as a plain string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sentences.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(sentences[i]);
        }
        return sb.toString();
    }

    /**
     * Checks equality by comparing all sentences.
     *
     * @param obj the object to compare
     * @return {@code true} if both texts contain the same sentences
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Text other = (Text) obj;
        return Arrays.equals(sentences, other.sentences);
    }

    /**
     * Returns a hash code based on the sentence array.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(sentences);
    }
}