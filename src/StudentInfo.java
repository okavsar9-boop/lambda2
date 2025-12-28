import java.util.*;
import java.io.*;

public class StudentInfo {
    public static List<Student> loadStudents(String filename) {
        List<Student> students = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");
                if (data.length == 3) {
                    students.add(new Student(data[0].trim(), data[1].trim(), Integer.parseInt(data[2].trim())));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        }
        return students;
    }
}