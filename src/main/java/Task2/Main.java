package Task2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Load students from file
        ArrayList<Student> students =
                StudentFileReader.readStudentsFromFile("studentsEN.txt");

        // STREAM 1: students with grade 5
        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        // STREAM 2: average grade
        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0.0);

        System.out.println("\nAverage grade: " + average);

        // STREAM 3: count students with grade 5
        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("\nNumber of students with grade 5: " + count);
    }
}

