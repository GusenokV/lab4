package typesPackage;

import java.util.Arrays;

public class Word {

    /** The letters that make up this word. */
    private final Letter[] letters;

    /**
     * Constructs a {@code Word} from a plain {@code String}.
     *
     * <p>Each character of the string is wrapped in a {@link Letter}.
     *
     * @param word the source string
     */
    public Word(String word) {
        letters = new Letter[word.length()];
        for (int i = 0; i < word.length(); i++) {
            letters[i] = new Letter(word.charAt(i));
        }
    }

    /**
     * Constructs a {@code Word} from an existing array of {@link Letter} objects.
     *
     * @param letters the array of letters
     */
    public Word(Letter[] letters) {
        this.letters = Arrays.copyOf(letters, letters.length);
    }

    /**
     * Returns the array of letters in this word.
     *
     * @return the letter array
     */
    public Letter[] getLetters() {
        return Arrays.copyOf(letters, letters.length);
    }

    /**
     * Returns the number of letters in this word.
     *
     * @return the word length
     */
    public int length() {
        return letters.length;
    }

    /**
     * Returns the plain string representation of this word.
     *
     * @return concatenated characters of all letters
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter letter : letters) {
            sb.append(letter.getValue());
        }
        return sb.toString();
    }

    /**
     * Checks equality by comparing all letters.
     *
     * @param obj the object to compare
     * @return {@code true} if both words contain the same letters in the same order
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Word other = (Word) obj;
        return Arrays.equals(letters, other.letters);
    }

    /**
     * Returns a hash code based on the letter array.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(letters);
    }
}