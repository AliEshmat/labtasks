package Task2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class StudentFileReader {

    public static ArrayList<Student> readStudentsFromFile(String fileName) {

        ArrayList<Student> students = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));

            for (String line : lines) {
                String[] parts = line.split("\t");

                String surname = parts[0];
                String name = parts[1];
                int score = Integer.parseInt(parts[2]);

                students.add(new Student(name, surname, score));
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
        }

        return students;
    }
}
