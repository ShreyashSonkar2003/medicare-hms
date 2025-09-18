package HospitalManagementSystem;

import java.sql.*;

public class Doctor {
    private Connection dbConnection;

    public Doctor(Connection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void viewDoctors() {
        String query = "SELECT * FROM doctor";
        try (PreparedStatement stmt = dbConnection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n=========== DOCTORS LIST ===========");
            System.out.printf("%-10s | %-20s | %-20s%n", "Doctor ID", "Name", "Specialization");
            System.out.println("-----------------------------------------------");

            while (rs.next()) {
                int doctorId = rs.getInt("id");
                String doctorName = rs.getString("name");
                String specialization = rs.getString("specialization");

                System.out.printf("%-10d | %-20s | %-20s%n", doctorId, doctorName, specialization);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int doctorId) {
        String query = "SELECT * FROM doctor WHERE id = ?";
        try (PreparedStatement stmt = dbConnection.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
