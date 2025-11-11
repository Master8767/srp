package srp;

import java.io.FileWriter;
import java.util.*;

class Student {
    String name;
    List<Integer> marks;

    Student(String name, List<Integer> marks) {
        this.name = name;
        this.marks = marks;
    }
}

class GradeCalculator {
    double calculateAverage(List<Integer> marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.size();
    }

    String findGrade(double avg) {
        if (avg >= 75) return "A";
        else if (avg >= 60) return "B";
        else if (avg >= 40) return "C";
        else return "F";
    }
}

class StudentRepository {
    void saveData(Student s, double avg, String grade) {
        try {
            FileWriter fw = new FileWriter("student_data.txt", true);
            fw.write(s.name + " " + s.marks + " Avg:" + avg + " Grade:" + grade + "\n");
            fw.close();
        } catch (Exception e) {
            // No exception message (as per request)
        }
    }
}

public class Srp {
    public static void main(String[] args) {
        // 🔹 Hard-coded data instead of user input
        String name = "Divya";
        List<Integer> marks = Arrays.asList(85, 90, 78, 88, 92);

        // 🔹 Create objects
        Student s = new Student(name, marks);
        GradeCalculator gc = new GradeCalculator();

        // 🔹 Calculate average and grade
        double avg = gc.calculateAverage(marks);
        String grade = gc.findGrade(avg);

        // 🔹 Display results
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);

        // 🔹 Save to file
        StudentRepository repo = new StudentRepository();
        repo.saveData(s, avg, grade);
    }
}
