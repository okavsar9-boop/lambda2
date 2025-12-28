import java.util.List;
import java.util.OptionalDouble;

public class Main {
    public static void main(String[] args) {
        List<Student> students = StudentInfo.loadStudents("src/Students.txt");

        // 1) Find students with grade 5 and print
        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        // 2) Calculate average of all grades
        OptionalDouble avg = students.stream()
                .mapToDouble(Student::getScore)
                .average();

        System.out.println("\nAverage score: " + (avg.isPresent() ? avg.getAsDouble() : "No data"));

        // 3) Count students with grade 5
        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with grade 5: " + count);
    }
}