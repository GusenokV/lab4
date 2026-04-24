package lab4;

import typesPackage.Word;

public class Student {

    /** The first name of the student. */
    private Word firstName;

    /** The last name of the student. */
    private Word lastName;

    /** The age of the student in years. */
    private int age;

    /** The grade point average of the student (0.0–100.0 scale). */
    private double gpa;

    /** The academic major of the student. */
    private Word major;

    /**
     * Constructs a new {@code Student} using {@link Word} objects for text fields.
     *
     * @param firstName the student's first name as a {@link Word}
     * @param lastName  the student's last name as a {@link Word}
     * @param age       the student's age in years
     * @param gpa       the student's grade point average
     * @param major     the student's academic major as a {@link Word}
     */
    public Student(Word firstName, Word lastName, int age, double gpa, Word major) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.age       = age;
        this.gpa       = gpa;
        this.major     = major;
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    /**
     * Returns the first name of the student.
     *
     * @return the student's first name as a {@link Word}
     */
    public Word getFirstName() { return firstName; }

    /**
     * Returns the last name of the student.
     *
     * @return the student's last name as a {@link Word}
     */
    public Word getLastName() { return lastName; }

    /**
     * Returns the age of the student.
     *
     * @return the student's age in years
     */
    public int getAge() { return age; }

    /**
     * Returns the grade point average of the student.
     *
     * @return the student's GPA
     */
    public double getGpa() { return gpa; }

    /**
     * Returns the academic major of the student.
     *
     * @return the student's major as a {@link Word}
     */
    public Word getMajor() { return major; }

    // ── Setters ────────────────────────────────────────────────────────────────

    /**
     * Sets the first name of the student.
     *
     * @param firstName the new first name as a {@link Word}
     */
    public void setFirstName(Word firstName) { this.firstName = firstName; }

    /**
     * Sets the last name of the student.
     *
     * @param lastName the new last name as a {@link Word}
     */
    public void setLastName(Word lastName) { this.lastName = lastName; }

    /**
     * Sets the age of the student.
     *
     * @param age the new age in years
     */
    public void setAge(int age) { this.age = age; }

    /**
     * Sets the grade point average of the student.
     *
     * @param gpa the new GPA value
     */
    public void setGpa(double gpa) { this.gpa = gpa; }

    /**
     * Sets the academic major of the student.
     *
     * @param major the new major as a {@link Word}
     */
    public void setMajor(Word major) { this.major = major; }

    // ── equals / hashCode / toString ──────────────────────────────────────────

    /**
     * Checks equality by comparing all five fields.
     *
     * <p>Two {@code Student} objects are equal if and only if all fields match.
     * {@code double} comparison uses {@link Double#compare} to avoid
     * floating-point equality pitfalls.
     *
     * @param obj the object to compare
     * @return {@code true} if all fields are equal; {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return age == other.age
                && Double.compare(gpa, other.gpa) == 0
                && firstName.equals(other.firstName)
                && lastName.equals(other.lastName)
                && major.equals(other.major);
    }

    /**
     * Returns a hash code based on all five fields.
     *
     * @return hash code consistent with {@link #equals(Object)}
     */
    @Override
    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + lastName.hashCode();
        result = 31 * result + age;
        result = 31 * result + Double.hashCode(gpa);
        result = 31 * result + major.hashCode();
        return result;
    }

    /**
     * Returns a human-readable string representation of this student.
     *
     * @return formatted string with all field values
     */
    @Override
    public String toString() {
        return String.format(
                "Student{firstName='%s', lastName='%s', age=%d, gpa=%.2f, major='%s'}",
                firstName, lastName, age, gpa, major);
    }
}