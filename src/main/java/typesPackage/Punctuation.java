package typesPackage;

public class Punctuation {

    /** The character value of this punctuation mark. */
    private final char value;

    /**
     * Constructs a new {@code Punctuation} with the given character.
     *
     * @param value the punctuation character
     */
    public Punctuation(char value) {
        this.value = value;
    }

    /**
     * Returns the character value of this punctuation mark.
     *
     * @return the punctuation character
     */
    public char getValue() {
        return value;
    }

    /**
     * Returns a string representation of this punctuation mark.
     *
     * @return single-character string
     */
    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /**
     * Checks equality based on the character value.
     *
     * @param obj the object to compare
     * @return {@code true} if the character values are equal
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Punctuation other = (Punctuation) obj;
        return value == other.value;
    }

    /**
     * Returns a hash code based on the character value.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Character.hashCode(value);
    }
}