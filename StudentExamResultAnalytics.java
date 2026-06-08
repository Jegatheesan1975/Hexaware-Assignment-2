import java.util.*;
import java.util.stream.Collectors;

public class StudentExamResultAnalytics {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student(101, "Anu", "Java", 82, true),
                new Student(102, "Bala", "Java", 45, false),
                new Student(103, "Charan", "Python", 91, true),
                new Student(104, "Divya", "Java", 67, true),
                new Student(105, "Esha", "Python", 38, false),
                new Student(106, "Farhan", "DevOps", 74, true),
                new Student(107, "Gokul", "DevOps", 88, true),
                new Student(108, "Hari", "Java", 53, true),
                new Student(109, "Isha", "Python", 79, true),
                new Student(110, "John", "DevOps", 62, true),
                new Student(111, "Kavya", "Java", 95, true),
                new Student(112, "Lokesh", "Python", 49, false)
        );

        Set<String> courses = students.stream()
                .map(Student::getCourse)
                .collect(Collectors.toSet());

        System.out.println("Unique Courses:");
        System.out.println(courses);

        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse));

        System.out.println("\nStudents Grouped by Course:");
        grouped.forEach((course, list) -> {
            String names = list.stream()
                    .map(Student::getStudentName)
                    .collect(Collectors.joining(", "));
            System.out.println(course + " -> [" + names + "]");
        });

        List<Student> passedStudents = students.stream()
                .filter(Student::isPassed)
                .collect(Collectors.toList());

        System.out.println("\nPassed Students:");
        passedStudents.forEach(s -> System.out.print(s.getStudentName() + ", "));

        int totalMarks = passedStudents.stream()
                .mapToInt(Student::getMarks)
                .sum();

        System.out.println("\n\nTotal Marks of Passed Students:");
        System.out.println(totalMarks);

        double averageMarks = passedStudents.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);

        System.out.println("\nAverage Marks:");
        System.out.printf("%.1f%n", averageMarks);

        Student topper = passedStudents.stream()
                .max(Comparator.comparingInt(Student::getMarks))
                .orElse(null);

        System.out.println("\nHighest Marks Scorer:");
        System.out.println(topper.getStudentName() + " - " + topper.getMarks());

        List<Student> sortedStudents = passedStudents.stream()
                .sorted(Comparator.comparingInt(Student::getMarks)
                        .reversed()
                        .thenComparing(Student::getStudentName))
                .collect(Collectors.toList());

        System.out.println("\nSorted Passed Students:");
        sortedStudents.forEach(System.out::println);

        Map<String, Integer> courseWiseMarks = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getCourse,
                        Collectors.summingInt(Student::getMarks)));

        System.out.println("\nCourse-wise Total Marks:");
        courseWiseMarks.forEach((course, total) ->
                System.out.println(course + " -> " + total));

        Optional<Student> student110 = students.stream()
                .filter(s -> s.getStudentId() == 110)
                .findFirst();

        System.out.println("\nOptional Search Result:");
        student110.ifPresent(s ->
                System.out.println("Student Found: " +
                        s.getStudentName() + " - " +
                        s.getCourse() + " - " +
                        s.getMarks()));

        MarksFilter filter = s -> s.getMarks() >= 75;

        System.out.println("\nStudents with Marks >= 75:");
        students.stream()
                .filter(filter::filter)
                .forEach(System.out::println);

        System.out.println("\nFinal Report:");
        sortedStudents.forEach(System.out::println);
    }
}
