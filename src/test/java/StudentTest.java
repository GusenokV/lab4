package lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import typesPackage.Word;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student alice;
    private Student bob;
    private Student carol;

    @BeforeEach
    void setUp() {
        alice = new Student(new Word("Alice"), new Word("Smith"),   22, 91.5, new Word("Informatics"));
        bob   = new Student(new Word("Bob"),   new Word("Johnson"), 20, 74.0, new Word("Physics"));
        carol = new Student(new Word("Carol"), new Word("Adams"),   23, 88.0, new Word("Mathematics"));
    }

    // ── Constructor & Getters ──────────────────────────────────────────────────

    @Test
    @DisplayName("Constructor sets all fields correctly")
    void testConstructorAndGetters() {
        assertEquals("Alice",       alice.getFirstName().toString());
        assertEquals("Smith",       alice.getLastName().toString());
        assertEquals(22,            alice.getAge());
        assertEquals(91.5,          alice.getGpa(), 0.001);
        assertEquals("Informatics", alice.getMajor().toString());
    }

    // ── Setters ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Setters update each field correctly")
    void testSetters() {
        alice.setFirstName(new Word("Alicia"));
        alice.setLastName(new Word("Brown"));
        alice.setAge(25);
        alice.setGpa(95.0);
        alice.setMajor(new Word("CS"));

        assertEquals("Alicia", alice.getFirstName().toString());
        assertEquals("Brown",  alice.getLastName().toString());
        assertEquals(25,       alice.getAge());
        assertEquals(95.0,     alice.getGpa(), 0.001);
        assertEquals("CS",     alice.getMajor().toString());
    }

    // ── equals() ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("equals() returns true for identical students")
    void testEqualsTrue() {
        Student copy = new Student(new Word("Alice"), new Word("Smith"), 22, 91.5, new Word("Informatics"));
        assertEquals(alice, copy);
    }

    @Test
    @DisplayName("equals() returns false for different GPA")
    void testEqualsDifferentGpa() {
        Student other = new Student(new Word("Alice"), new Word("Smith"), 22, 55.0, new Word("Informatics"));
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false for different last name")
    void testEqualsDifferentLastName() {
        Student other = new Student(new Word("Alice"), new Word("Jones"), 22, 91.5, new Word("Informatics"));
        assertNotEquals(alice, other);
    }

    @Test
    @DisplayName("equals() returns false when compared to null")
    void testEqualsNull() {
        assertNotEquals(null, alice);
    }

    // ── hashCode() ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("hashCode() equal for identical students")
    void testHashCodeEqual() {
        Student copy = new Student(new Word("Alice"), new Word("Smith"), 22, 91.5, new Word("Informatics"));
        assertEquals(alice.hashCode(), copy.hashCode());
    }

    // ── Sorting ───────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Sort by GPA ascending")
    void testSortByGpaAscending() {
        Student[] students = {alice, bob, carol};
        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));

        assertEquals(74.0, students[0].getGpa(), 0.001);
        assertEquals(88.0, students[1].getGpa(), 0.001);
        assertEquals(91.5, students[2].getGpa(), 0.001);
    }

    @Test
    @DisplayName("Sort by last name descending")
    void testSortByLastNameDescending() {
        Student[] students = {alice, bob, carol};
        Arrays.sort(students, Comparator.comparing(
                s -> s.getLastName().toString(), Comparator.reverseOrder()));

        assertEquals("Smith",   students[0].getLastName().toString());
        assertEquals("Johnson", students[1].getLastName().toString());
        assertEquals("Adams",   students[2].getLastName().toString());
    }

    // ── Search ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findStudent() returns correct index when found")
    void testFindStudentFound() {
        Student[] students = {alice, bob, carol};
        Student target = new Student(new Word("Bob"), new Word("Johnson"), 20, 74.0, new Word("Physics"));
        assertEquals(1, findStudent(students, target));
    }

    @Test
    @DisplayName("findStudent() returns -1 when not found")
    void testFindStudentNotFound() {
        Student[] students = {alice, bob, carol};
        Student target = new Student(new Word("Dave"), new Word("Wilson"), 25, 60.0, new Word("Chemistry"));
        assertEquals(-1, findStudent(students, target));
    }

    @Test
    @DisplayName("findStudent() returns -1 for empty array")
    void testFindStudentEmptyArray() {
        assertEquals(-1, findStudent(new Student[]{}, alice));
    }

    // ── Helper ────────────────────────────────────────────────────────────────

    private int findStudent(Student[] students, Student target) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(target)) return i;
        }
        return -1;
    }
}