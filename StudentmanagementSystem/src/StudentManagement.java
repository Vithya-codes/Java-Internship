
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagement {

    static Scanner sc = new Scanner(System.in);

    public static String getText(String message) {

        String value;

        while (true) {
            System.out.print(message);
            value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    public static int getNumber(String message, int min, int max) {

        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Enter a number between "
                        + min + " and " + max);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static String getEmail() {

        while (true) {
            String email = getText("Enter Email: ");

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid email format!");
        }
    }

    public static boolean studentExists(int id)
            throws SQLException {

        String query = "SELECT student_id FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static void addStudent() {

        String name = getText("Enter Student Name: ");
        String department = getText("Enter Department: ");
        int age = getNumber("Enter Age: ", 1, 120);
        String email = getEmail();

        String query = "INSERT INTO students "
                + "(name, department, age, email) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, age);
            ps.setString(4, email);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                System.out.println("Duplicate email or database constraint violation!");
            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    public static void viewStudents() {

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== STUDENT RECORDS ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Email: " + rs.getString("email"));

                System.out.println("-------------------------------------");
            }

            if (!found) {
                System.out.println("No student records found!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void searchStudent() {

        int id = getNumber("Enter Student ID: ", 1, Integer.MAX_VALUE);

        String query = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nStudent Found!");
                    System.out.println("ID: " + rs.getInt("student_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Department: " + rs.getString("department"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Email: " + rs.getString("email"));

                } else {
                    System.out.println("Student ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void updateStudent() {

        int id = getNumber("Enter Student ID to Update: ",
                1, Integer.MAX_VALUE);

        String name = getText("Enter New Name: ");
        String department = getText("Enter New Department: ");
        int age = getNumber("Enter New Age: ", 1, 120);
        String email = getEmail();

        String query = "UPDATE students SET name = ?, "
                + "department = ?, age = ?, email = ? "
                + "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, age);
            ps.setString(4, email);
            ps.setInt(5, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                System.out.println("Email already exists!");
            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    public static void deleteStudent() {

        int id = getNumber("Enter Student ID to Delete: ",
                1, Integer.MAX_VALUE);

        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (!studentExists(id)) {
                System.out.println("Student ID not found!");
                return;
            }

            System.out.print("Are you sure you want to delete? (yes/no): ");
            String confirmation = sc.nextLine().trim();

            if (!confirmation.equalsIgnoreCase("yes")) {
                System.out.println("Deletion cancelled!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student deleted successfully!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("=================================");

            choice = getNumber("Enter your choice: ", 1, 6);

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
                    System.out.println("Thank you for using Student Management System!");
                    break;
            }

        } while (choice != 6);

        sc.close();
    }
}
