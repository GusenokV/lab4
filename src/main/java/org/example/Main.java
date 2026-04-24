import java.util.Arrays;
import java.util.Comparator;

public class Main {

    /**
     * The main method — application entry point.
     *
     * <p>All variables are declared and initialized here. No external input is required.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        Student[] students = {
                new Student("Oleg",    "Ivanenko",   20, 88.5, "Computer Science"),
                new Student("Maria",   "Bondarenko", 22, 95.0, "Mathematics"),
                new Student("Dmytro",  "Kovalenko",  21, 73.4, "Physics"),
                new Student("Anna",    "Melnyk",     23, 91.2, "Informatics"),
                new Student("Serhii",  "Tkachenko",  19, 67.8, "Chemistry"),
                new Student("Yuliia",  "Savchenko",  22, 84.0, "Biology"),
                new Student("Andrii",  "Honcharenko",20, 78.3, "Computer Science"),
        };

        System.out.println("=== Initial array ===");
        printArray(students);

        Arrays.sort(students, Comparator.comparingDouble(Student::getGpa));

        System.out.println("\n=== Sorted by GPA (ascending) ===");
        printArray(students);

        Arrays.sort(students, Comparator.comparing(Student::getLastName).reversed());

        System.out.println("\n=== Sorted by last name (descending) ===");
        printArray(students);

        Student target = new Student("Anna", "Melnyk", 23, 91.2, "Informatics");

        System.out.println("\n=== Object search ===");
        System.out.println("Target: " + target);

        int foundIndex = findStudent(students, target);

        if (foundIndex != -1) {
            System.out.println("Found at index [" + foundIndex + "]: " + students[foundIndex]);
        } else {
            System.out.println("Student not found.");
        }
    }

    /**
     * Searches the given array for a student equal to {@code target}.
     *
     * <p>Uses a linear search and relies on {@link Student#equals(Object)}
     * for comparison, which requires all five fields to match exactly.
     *
     * @param students the array to search through
     * @param target   the student object to find
     * @return the index of the first matching element,
     *         or {@code -1} if no match is found
     */
    private static int findStudent(Student[] students, Student target) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Prints each element of the student array to standard output,
     * prefixed with its index in square brackets.
     *
     * @param students the array of students to display
     */
    private static void printArray(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            System.out.printf("[%d] %s%n", i, students[i]);
        }
    }
}