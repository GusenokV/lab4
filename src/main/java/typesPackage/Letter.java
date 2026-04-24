package typesPackage;
public class Letter {

    /** The character value of this letter. */
    private final char value;

    /**
     * Constructs a new {@code Letter} with the given character.
     *
     * @param value the character value
     */
    public Letter(char value) {
        this.value = value;
    }

    /**
     * Returns the character value of this letter.
     *
     * @return the character
     */
    public char getValue() {
        return value;
    }

    /**
     * Returns a string representation of this letter.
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
        Letter other = (Letter) obj;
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