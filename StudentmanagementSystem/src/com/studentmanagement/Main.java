
package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addStudent() {

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter department: ");
        String department = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        Student student = new Student(0, name, department, age, email);

        if (service.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    static void viewStudents() {

        List<Student> students = service.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println("\nID: " + s.getStudentId());
            System.out.println("Name: " + s.getName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Age: " + s.getAge());
            System.out.println("Email: " + s.getEmail());
        }
    }

    static void searchStudent() {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = service.getStudentById(id);

        if (s != null) {
            System.out.println("Name: " + s.getName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Age: " + s.getAge());
            System.out.println("Email: " + s.getEmail());
        } else {
            System.out.println("Student not found.");
        }
    }

    static void updateStudent() {

        System.out.print("Enter student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student existing = service.getStudentById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new department: ");
        String department = sc.nextLine();

        System.out.print("Enter new age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        Student updated = new Student(id, name, department, age, email);

        if (service.updateStudent(updated)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Update failed.");
        }
    }

    static void deleteStudent() {

        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (service.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found or delete failed.");
        }
    }
}
