package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Patient {
    private Connection dbConnection;
    private Scanner inputScanner;

    public Patient(Connection dbConnection, Scanner inputScanner) {
        this.dbConnection = dbConnection;
        this.inputScanner = inputScanner;
    }

    public void addPatient() {
        System.out.print("Enter Patient Name: ");
        String patientName = inputScanner.next();

        System.out.print("Enter Patient Age: ");
        int patientAge = inputScanner.nextInt();

        System.out.print("Enter Patient Gender: ");
        String patientGender = inputScanner.next();

        String insertQuery = "INSERT INTO patient(name, age, gender) VALUES(?, ?, ?)";
        try (PreparedStatement stmt = dbConnection.prepareStatement(insertQuery)) {
            stmt.setString(1, patientName);
            stmt.setInt(2, patientAge);
            stmt.setString(3, patientGender);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("✅ Patient Added Successfully!");
            } else {
                System.out.println("❌ Failed to Add Patient!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewPatients() {
        String query = "SELECT * FROM patient";
        try (PreparedStatement stmt = dbConnection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n=========== PATIENTS LIST ===========");
            System.out.printf("%-10s | %-20s | %-6s | %-10s%n", "Patient ID", "Name", "Age", "Gender");
            System.out.println("---------------------------------------------------");

            while (rs.next()) {
                int patientId = rs.getInt("id");
                String patientName = rs.getString("name");
                int patientAge = rs.getInt("age");
                String patientGender = rs.getString("gender");

                System.out.printf("%-10d | %-20s | %-6d | %-10s%n", patientId, patientName, patientAge, patientGender);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int patientId) {
        String query = "SELECT * FROM patient WHERE id = ?";
        try (PreparedStatement stmt = dbConnection.prepareStatement(query)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
