/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentgrades;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class StudentGrades {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        int choice;
        do {
            System.out.println("\n=== STUDENT GRADE MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks to Student");
            System.out.println("3. View Report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1 : {
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    Student s = new Student(name, 10); // allow up to 10 marks
                    manager.addStudent(s);
                    System.out.println("Student " + name + " added.");
                    break;
                    
                }
                case 2 : {
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    Student s = manager.findStudent(name);
                    if (s != null) {
                        System.out.print("Enter mark (0-100): ");
                        int mark = Integer.parseInt(scanner.nextLine());
                        s.addMark(mark);
                        System.out.println("Mark added for " + name);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                }
                case 3 : manager.printReport();
                break; 
                case 4 : System.out.println("Exiting...");
                break ;
                default : System.out.println("Invalid option.");
                break;
            }
        } while (choice != 4);
    }
    }
    

/*OpenAI (2025) ChatGPT [Large language model]. Available at: https://chat.openai.com/
 (Accessed: 4 September 2025).*/