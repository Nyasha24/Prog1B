package studentgrades;

import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudent(String name) { // method to find the student 
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) { 
            }
        }
        return null;
    }

    public void printReport() { // method to print the report 
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n=== STUDENT REPORT ===");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("======================");
    }

    public int getTotalStudents() { // method to get the total number of students 
        return students.size();
    }
}