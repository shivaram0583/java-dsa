package collections.utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * Covers Collections, Arrays, Comparable/Comparator, and Iterator basics.
 */
public class UtilityGuide {

    private static class Student implements Comparable<Student> {
        private final String name;
        private final int score;

        private Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.score, other.score);
        }

        @Override
        public String toString() {
            return name + ":" + score;
        }
    }

    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(Arrays.asList(4, 1, 3, 2));
        Collections.sort(values);
        System.out.println("Collections.sort: " + values);
        Collections.reverse(values);
        System.out.println("Collections.reverse: " + values);

        int[] raw = {9, 7, 8};
        Arrays.sort(raw);
        System.out.println("Arrays.sort: " + Arrays.toString(raw));

        List<Student> students = new ArrayList<>();
        students.add(new Student("Ava", 92));
        students.add(new Student("Ben", 85));
        students.add(new Student("Cara", 90));
        Collections.sort(students);
        System.out.println("Comparable sort: " + students);

        students.sort(Comparator.comparing(student -> student.name));
        System.out.println("Comparator by name: " + students);

        Iterator<Student> iterator = students.iterator();
        System.out.print("Iterator traversal: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }
}