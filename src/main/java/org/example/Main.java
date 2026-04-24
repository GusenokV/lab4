package lab4;

import typesPackage.Word;

import java.util.Arrays;
import java.util.Comparator;
public class Main {

    public static void main(String[] args) {

        Student[] items = new Student[]{
                new Student(new Word("Oleg"),   new Word("Ivanenko"),    20, 88.5, new Word("Computer Science")),
                new Student(new Word("Maria"),  new Word("Bondarenko"),  22, 95.0, new Word("Mathematics")),
                new Student(new Word("Dmytro"), new Word("Kovalenko"),   21, 73.4, new Word("Physics")),
                new Student(new Word("Anna"),   new Word("Melnyk"),      23, 91.2, new Word("Informatics")),
                new Student(new Word("Serhii"), new Word("Tkachenko"),   19, 67.8, new Word("Chemistry")),
                new Student(new Word("Yuliia"), new Word("Savchenko"),   22, 84.0, new Word("Biology")),
                new Student(new Word("Andrii"), new Word("Honcharenko"), 20, 78.3, new Word("Computer Science")),
        };

        System.out.println("=== Initial array ===");
        linesOut(items);

        Arrays.sort(items, Comparator.comparingDouble(Student::getGpa));
        System.out.println("\n=== Sorted by GPA (ascending) ===");
        linesOut(items);

        Arrays.sort(items, Comparator.comparing(s -> s.getLastName().toString(),
                Comparator.reverseOrder()));
        System.out.println("\n=== Sorted by last name (descending) ===");
        linesOut(items);

        Student neededObj = new Student(
                new Word("Anna"),
                new Word("Melnyk"),
                23, 91.2,
                new Word("Informatics"));

        System.out.println("\n=== Object search ===");
        for (Student item : items) {
            if (neededObj.equals(item)) {
                System.out.println(item + " is equal to " + "\n" + neededObj);
            }
        }
    }

    /**
     * Prints each student in the array on a separate line.
     *
     * @param items the array of students to display
     */
    public static void linesOut(Student[] items) {
        for (Student s : items) {
            System.out.println(s);
        }
    }
}