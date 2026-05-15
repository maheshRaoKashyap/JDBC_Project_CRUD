package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main {

// ================= DATABASE CONFIG =================

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/mydb";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    private static final Scanner scanner = new Scanner(System.in);

// ================= MAIN METHOD =================

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(" MySQL Driver Loaded Successfully");

        } catch (ClassNotFoundException e) {
            System.out.println(" Driver Not Found");
            return;
        }

        try (Connection connection =
                     DriverManager.getConnection(URL, USERNAME, PASSWORD)) {

            System.out.println(" Database Connected Successfully");

            while (true) {

                printMenu();

                System.out.print("👉 Enter your choice: ");
                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        insertStudent(connection);
                        break;

                    case 2:
                        viewStudents(connection);
                        break;

                    case 3:
                        updateStudent(connection);
                        break;

                    case 4:
                        deleteStudent(connection);
                        break;

                    case 5:
                        batchInsertStudents(connection);
                        break;

                    case 0:
                        System.out.println("👋 Exiting Application...");
                        return;

                    default:
                        System.out.println("❌ Invalid Choice");
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Database Error: " + e.getMessage());
        }
    }

// ================= MENU =================

    private static void printMenu() {

        System.out.println("\n======================================");
        System.out.println("🎓 STUDENT MANAGEMENT SYSTEM");
        System.out.println("======================================");
        System.out.println("1️  Insert Student");
        System.out.println("2 View Students");
        System.out.println("3 Update Student Marks");
        System.out.println("4 Delete Student");
        System.out.println("5  Batch Insert Students");
        System.out.println("0 Exit");
        System.out.println("======================================");
    }

// ================= INSERT =================

    private static void insertStudent(Connection connection)
            throws SQLException {

        String query =
                "INSERT INTO students(name, age, marks) VALUES (?, ?, ?)";

        PreparedStatement ps =
                connection.prepareStatement(query);

        System.out.print("Enter Name: ");
        String name = scanner.next();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setDouble(3, marks);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println(" Student Inserted Successfully");
        } else {
            System.out.println("Insert Failed");
        }
    }

// ================= VIEW =================

    private static void viewStudents(Connection connection)
            throws SQLException {

        String query = "SELECT * FROM students";

        Statement statement = connection.createStatement();

        ResultSet rs = statement.executeQuery(query);

        System.out.println("\n========== STUDENT RECORDS ==========");

        while (rs.next()) {

            System.out.println("----------------------------------");
            System.out.println(" ID     : " + rs.getInt("id"));
            System.out.println(" Name   : " + rs.getString("name"));
            System.out.println(" Age    : " + rs.getInt("age"));
            System.out.println("Marks  : " + rs.getDouble("marks"));
        }

        System.out.println("----------------------------------");
    }

// ================= UPDATE =================

    private static void updateStudent(Connection connection)
            throws SQLException {

        String query =
                "UPDATE students SET marks=? WHERE id=?";

        PreparedStatement ps =
                connection.prepareStatement(query);

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = scanner.nextDouble();

        ps.setDouble(1, marks);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println(" Student Updated Successfully");
        } else {
            System.out.println(" No Student Found");
        }
    }

// ================= DELETE =================

    private static void deleteStudent(Connection connection)
            throws SQLException {

        String query =
                "DELETE FROM students WHERE id=?";

        PreparedStatement ps =
                connection.prepareStatement(query);

        System.out.print("Enter Student ID to Delete: ");
        int id = scanner.nextInt();

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println(" Student Deleted Successfully");
        } else {
            System.out.println(" No Student Found");
        }
    }

// ================= BATCH INSERT =================

    private static void batchInsertStudents(Connection connection)
            throws SQLException {

        String query =
                "INSERT INTO students(name, age, marks) VALUES (?, ?, ?)";

        PreparedStatement ps =
                connection.prepareStatement(query);

        while (true) {

            System.out.print("Enter Name: ");
            String name = scanner.next();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();

            System.out.print("Enter Marks: ");
            double marks = scanner.nextDouble();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setDouble(3, marks);

            ps.addBatch();

            System.out.print("➕ Add More Students? (Y/N): ");
            String choice = scanner.next();

            if (choice.equalsIgnoreCase("N")) {
                break;
            }
        }

        int[] result = ps.executeBatch();

        System.out.println(" Batch Insert Completed");
        System.out.println(" Total Records Inserted: " + result.length);
    }


}
