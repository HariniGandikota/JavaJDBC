package com.StaticCon;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Test1 {

    public static Connection myCon() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/ksrm";
            String user = "root";
            String pass = "root";
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.err.println("Connection Error: " + e.getMessage());
        }
        return con;
    }

    public static int insert() {
        int res = 0;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try (Connection con = Test1.myCon()) {
            if (con == null) return 0;
            System.out.println("--- Enter Student Details ---");
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(br.readLine());
            System.out.print("Enter Name: ");
            String name = br.readLine();
            System.out.print("Enter Marks: ");
            float marks = Float.parseFloat(br.readLine());
            System.out.print("Enter Gender: ");
            String gender = br.readLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(br.readLine());

            String sql = "INSERT INTO students VALUES(?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setFloat(3, marks);
            pst.setString(4, gender);
            pst.setInt(5, age);
            res = pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    public static int update() {
        int res = 0;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try (Connection con = Test1.myCon()) {
            if (con == null) return 0;
            System.out.print("\nEnter Student ID to update: ");
            int id = Integer.parseInt(br.readLine());
            System.out.print("Enter New Name: ");
            String name = br.readLine();
            System.out.print("Enter New Marks: ");
            float marks = Float.parseFloat(br.readLine());
            System.out.print("Enter New Gender: ");
            String gender = br.readLine();
            System.out.print("Enter New Age: ");
            int age = Integer.parseInt(br.readLine());

            String sql = "UPDATE students SET name=?, marks=?, gender=?, age=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setFloat(2, marks);
            pst.setString(3, gender);
            pst.setInt(4, age);
            pst.setInt(5, id);
            res = pst.executeUpdate();
        } catch (Exception e) {
            System.err.println("Update Error: " + e.getMessage());
        }
        return res;
    }

    public static int delete() {
        int res = 0;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try (Connection con = Test1.myCon()) {
            if (con == null) return 0;
            System.out.print("\nEnter Student ID to delete: ");
            int id = Integer.parseInt(br.readLine());
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            res = pst.executeUpdate();
        } catch (Exception e) {
            System.err.println("Delete Error: " + e.getMessage());
        }
        return res;
    }

    public static void select() {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // Use try-with-resources for the connection
        try (Connection con = Test1.myCon()) {
            if (con == null) return;

            System.out.print("Enter Student Id to Search: ");
            int std_id = Integer.parseInt(br.readLine());

            String qry1 = "SELECT * FROM students WHERE id=?";
            PreparedStatement pst = con.prepareStatement(qry1);
            pst.setInt(1, std_id);

            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                System.out.println("\n--- Student Details ---");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Marks: " + rs.getFloat("marks"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Age: " + rs.getInt("age"));
            } else {
                System.out.println("No record found for ID: " + std_id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean exit = false;

        System.out.println("=== Student Management System 2025 ===");

        while (!exit) {
            System.out.println("\nSelect an Operation:");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Select/Search Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(br.readLine());
                switch (choice) {
                    case 1:
                        if (insert() > 0) System.out.println("Record Inserted!");
                        break;
                    case 2:
                        if (update() > 0) System.out.println("Record Updated!");
                        break;
                    case 3:
                        if (delete() > 0) System.out.println("Record Deleted!");
                        break;
                    case 4:
                        select();
                        break;
                    case 5:
                        System.out.println("Exiting System. Goodbye!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
