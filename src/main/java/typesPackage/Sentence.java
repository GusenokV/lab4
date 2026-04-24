package typesPackage;

import java.util.Arrays;

public class Sentence {

    /**
     * The tokens that make up this sentence.
     * Each element is either a {@link Word} or a {@link Punctuation}.
     */
    private final Object[] tokens;

    /**
     * Constructs a {@code Sentence} from a plain {@code String}.
     *
     * <p>Consecutive spaces and tab characters are first replaced with a single
     * space, then the string is split into word and punctuation tokens.
     *
     * @param sentence the source string
     */
    public Sentence(String sentence) {
        // Replace sequences of spaces/tabs with a single space
        String normalized = sentence.replaceAll("[ \\t]+", " ").trim();

        // Split into tokens: sequences of letters or individual punctuation marks
        String[] parts = normalized.split("(?<=\\p{Punct})|(?=\\p{Punct})|\\s+");

        tokens = new Object[parts.length];
        for (int i = 0; i < parts.length; i++) {
            if (parts[i].length() == 1 && !Character.isLetterOrDigit(parts[i].charAt(0))) {
                tokens[i] = new Punctuation(parts[i].charAt(0));
            } else {
                tokens[i] = new Word(parts[i]);
            }
        }
    }

    /**
     * Constructs a {@code Sentence} directly from an array of tokens.
     *
     * @param tokens array of {@link Word} and {@link Punctuation} objects
     */
    public Sentence(Object[] tokens) {
        this.tokens = Arrays.copyOf(tokens, tokens.length);
    }

    /**
     * Returns the tokens (words and punctuation marks) of this sentence.
     *
     * @return array of token objects
     */
    public Object[] getTokens() {
        return Arrays.copyOf(tokens, tokens.length);
    }

    /**
     * Returns the number of {@link Word} tokens in this sentence.
     *
     * @return word count
     */
    public int getWordCount() {
        int count = 0;
        for (Object token : tokens) {
            if (token instanceof Word) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the full string representation of this sentence,
     * reconstructed from its tokens.
     *
     * @return the sentence as a plain string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tokens.length; i++) {
            if (i > 0 && tokens[i] instanceof Word) {
                sb.append(" ");
            }
            sb.append(tokens[i]);
        }
        return sb.toString();
    }

    /**
     * Checks equality by comparing all tokens.
     *
     * @param obj the object to compare
     * @return {@code true} if both sentences contain the same tokens
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Sentence other = (Sentence) obj;
        return Arrays.equals(tokens, other.tokens);
    }

    /**
     * Returns a hash code based on the token array.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(tokens);
    }
}