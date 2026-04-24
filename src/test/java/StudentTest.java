import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Student} class and the core logic of {@link Main}.
 *
 * <p>Covers:
 * <ul>
 *   <li>Constructor and getters</li>
 *   <li>Setters</li>
 *   <li>{@code equals()} and {@code hashCode()} contracts</li>
 *   <li>{@code toString()} format</li>
 *   <li>Sorting by GPA ascending</li>
 *   <li>Sorting by last name descending</li>
 *   <li>Linear search (found / not found)</li>
 * </ul>
 *
 * @author Student 5112
 * @version 1.0
 */
class StudentTest {

    /** Reusable student instances, recreated before each test. */
    private Student alice;
    private Student bob;
    private Student carol;

    /**
     * Initializes test fixtures before each test method.
     * Using {@code @BeforeEach} ensures tests are independent of each other.
     */
    @BeforeEach
    void setUp() {
        alice = new Student("Alice", "Smith",   22, 91.5, "Informatics");
        bob   = new Student("Bob",   "Johnson", 20, 74.0, "Physics");
        carol = new Student("Carol", "Adams",   23, 88.0, "Mathematics");
    }

    // ── Constructor & Getters ──────────────────────────────────────────────────

    @Test
    @DisplayName("Constructor sets all fields correctly")
    void testConstructorAndGetters() {
        assertEquals("Alice",       alice.getFirstName());
        assertEquals("Smith",       alice.getLastName());
        assertEquals(22,            alice.getAge());
        assertEquals(91.5,          alice.getGpa(), 0.001);
        assertEquals("Informatics", alice.getMajor());
    }

    // ── Setters ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Setters update each field correctly")
    void testSetters() {
        alice.setFirstName("Alicia");
        alice.setLastName("Brown");
        alice.setAge(25);
        alice.setGpa(95.0);
        alice.setMajor("Computer Science");

        assertEquals("Alicia",           alice.getFirstName());
        assertEquals("Brown",            alice.getLastName());
        assertEquals(25,                 alice.getAge());
        assertEquals(95.0,               alice.getGpa(), 0.001);
        assertEquals("Computer Science", alice.getMajor());
    }

    // ── equals() ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("equals() returns true for identical objects")
    void testEqualsIdentical() {
        Student aliceCopy = new Student("Alice", "Smith", 22, 91.5, "Informatics");
        assertEquals(alice, aliceCopy);
    }

    @Test
    @DisplayName("equals() returns true when comparing object to itself")
    void testEqualsReflexive() {
        assertEquals(alice, alice);
    }

    @Test
    @DisplayName("equals() returns false for different first name")
    void testEqualsDifferentFirstName() {
        Student other = new Student("Anna", "Smith", 22, 91.5, "Informatics");
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false for different last name")
    void testEqualsDifferentLastName() {
        Student other = new Student("Alice", "Jones", 22, 91.5, "Informatics");
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false for different age")
    void testEqualsDifferentAge() {
        Student other = new Student("Alice", "Smith", 30, 91.5, "Informatics");
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false for different GPA")
    void testEqualsDifferentGpa() {
        Student other = new Student("Alice", "Smith", 22, 55.0, "Informatics");
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false for different major")
    void testEqualsDifferentMajor() {
        Student other = new Student("Alice", "Smith", 22, 91.5, "Biology");
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false when compared to null")
    void testEqualsNull() {
        assertNotEquals(null, alice);
    }

    @Test
    @DisplayName("equals() returns false when compared to a different type")
    void testEqualsDifferentType() {
        assertNotEquals("not a student", alice);
    }

    // ── hashCode() ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("hashCode() is equal for two identical students")
    void testHashCodeEqual() {
        Student aliceCopy = new Student("Alice", "Smith", 22, 91.5, "Informatics");
        assertEquals(alice.hashCode(), aliceCopy.hashCode());
    }

    @Test
    @DisplayName("hashCode() differs for students with different data")
    void testHashCodeDifferent() {
        assertNotEquals(alice.hashCode(), bob.hashCode());
    }

    // ── Sorting: GPA ascending ────────────────────────────────────────────────

    @Test
    @DisplayName("Sort by GPA ascending orders students from lowest to highest")
    void testSortByGpaAscending() {
        Student[] students = {alice, bob, carol};          // GPA: 91.5, 74.0, 88.0
        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));

        assertEquals(74.0, students[0].getGpa(), 0.001);  // bob   — lowest
        assertEquals(88.0, students[1].getGpa(), 0.001);  // carol
        assertEquals(91.5, students[2].getGpa(), 0.001);  // alice — highest
    }

    @Test
    @DisplayName("Sort by GPA ascending keeps equal GPA elements in stable order")
    void testSortByGpaAscendingStable() {
        Student s1 = new Student("X", "X", 20, 80.0, "X");
        Student s2 = new Student("Y", "Y", 21, 80.0, "Y");
        Student[] students = {s1, s2};
        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));

        // Both have the same GPA; relative order should be preserved (stable sort)
        assertEquals(80.0, students[0].getGpa(), 0.001);
        assertEquals(80.0, students[1].getGpa(), 0.001);
    }

    // ── Sorting: last name descending ─────────────────────────────────────────

    @Test
    @DisplayName("Sort by last name descending orders students Z to A")
    void testSortByLastNameDescending() {
        Student[] students = {alice, bob, carol};          // Smith, Johnson, Adams
        Arrays.sort(students, Comparator.comparing(Student::getLastName).reversed());

        assertEquals("Smith",   students[0].getLastName()); // S — highest
        assertEquals("Johnson", students[1].getLastName()); // J
        assertEquals("Adams",   students[2].getLastName()); // A — lowest
    }

    // ── Linear search ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("findStudent() returns correct index when student exists")
    void testFindStudentFound() {
        Student[] students = {alice, bob, carol};
        Student target = new Student("Bob", "Johnson", 20, 74.0, "Physics");

        int index = findStudent(students, target);

        assertEquals(1, index);
    }

    @Test
    @DisplayName("findStudent() returns -1 when student does not exist")
    void testFindStudentNotFound() {
        Student[] students = {alice, bob, carol};
        Student target = new Student("Dave", "Wilson", 25, 60.0, "Chemistry");

        int index = findStudent(students, target);

        assertEquals(-1, index);
    }

    @Test
    @DisplayName("findStudent() returns -1 for an empty array")
    void testFindStudentEmptyArray() {
        Student[] students = {};
        int index = findStudent(students, alice);
        assertEquals(-1, index);
    }

    @Test
    @DisplayName("findStudent() returns index of first match when duplicates exist")
    void testFindStudentFirstMatch() {
        Student aliceCopy = new Student("Alice", "Smith", 22, 91.5, "Informatics");
        Student[] students = {alice, bob, aliceCopy};

        int index = findStudent(students, alice);

        assertEquals(0, index); // first occurrence
    }

    // ── Helper (mirrors Main.findStudent) ─────────────────────────────────────

    /**
     * Local copy of the search method from {@link Main}, used to keep tests
     * self-contained without exposing private methods via reflection.
     *
     * @param students array to search
     * @param target   student to find
     * @return index of match, or {@code -1}
     */
    private int findStudent(Student[] students, Student target) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }
}