public class Student {

    /** The first name of the student. */
    private String firstName;

    /** The last name of the student. */
    private String lastName;

    /** The age of the student in years. */
    private int age;

    /** The grade point average of the student (0.0–100.0 scale). */
    private double gpa;

    /** The academic major of the student. */
    private String major;

    /**
     * Constructs a new {@code Student} with the specified field values.
     *
     * @param firstName the student's first name
     * @param lastName  the student's last name
     * @param age       the student's age in years
     * @param gpa       the student's grade point average
     * @param major     the student's academic major
     */
    public Student(String firstName, String lastName, int age, double gpa, String major) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.age       = age;
        this.gpa       = gpa;
        this.major     = major;
    }


    /**
     * Returns the first name of the student.
     *
     * @return the student's first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Returns the last name of the student.
     *
     * @return the student's last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the age of the student.
     *
     * @return the student's age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the grade point average of the student.
     *
     * @return the student's GPA
     */
    public double getGpa() {
        return gpa;
    }

    /**
     * Returns the academic major of the student.
     *
     * @return the student's major
     */
    public String getMajor() {
        return major;
    }


    /**
     * Sets the first name of the student.
     *
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the last name of the student.
     *
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the age of the student.
     *
     * @param age the new age in years
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Sets the grade point average of the student.
     *
     * @param gpa the new GPA value
     */
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    /**
     * Sets the academic major of the student.
     *
     * @param major the new major name
     */
    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * Compares this student to the specified object for equality.
     *
     * <p>Two {@code Student} objects are considered equal if and only if
     * all five fields ({@code firstName}, {@code lastName}, {@code age},
     * {@code gpa}, and {@code major}) are equal.
     *
     * @param obj the object to compare with
     * @return {@code true} if all fields match; {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Student other = (Student) obj;
        return age == other.age
                && Double.compare(gpa, other.gpa) == 0
                && firstName.equals(other.firstName)
                && lastName.equals(other.lastName)
                && major.equals(other.major);
    }

    /**
     * Returns a hash code for this student based on all five fields.
     *
     * <p>Consistent with {@link #equals(Object)}: two students that are
     * equal will always produce the same hash code.
     *
     * @return the hash code value for this student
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
     * <p>Format: {@code Student{firstName='...', lastName='...', age=..., gpa=..., major='...'}}
     *
     * @return a formatted string with all field values
     */
    @Override
    public String toString() {
        return String.format(
                "Student{firstName='%s', lastName='%s', age=%d, gpa=%.2f, major='%s'}",
                firstName, lastName, age, gpa, major);
    }
}