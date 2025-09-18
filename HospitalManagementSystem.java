package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/HOSPITALDB";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Shreyash@19";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        Scanner inputScanner = new Scanner(System.in);

        try (Connection dbConnection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            Patient patientHandler = new Patient(dbConnection, inputScanner);
            Doctor doctorHandler = new Doctor(dbConnection);

            while (true) {
                System.out.println("\n==============================");
                System.out.println("     HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("==============================");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = inputScanner.nextInt();

                switch (choice) {
                    case 1:
                        patientHandler.addPatient();
                        break;
                    case 2:
                        patientHandler.viewPatients();
                        break;
                    case 3:
                        doctorHandler.viewDoctors();
                        break;
                    case 4:
                        bookAppointment(patientHandler, doctorHandler, dbConnection, inputScanner);
                        break;
                    case 5:
                        System.out.println("THANK YOU FOR USING HMS! Goodbye!");
                        return;
                    default:
                        System.out.println("⚠ Invalid choice! Try again.");
                        break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void bookAppointment(Patient patientHandler, Doctor doctorHandler,
                                       Connection dbConnection, Scanner inputScanner) {
        System.out.print("Enter Patient ID: ");
        int patientId = inputScanner.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = inputScanner.nextInt();

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String appointmentDate = inputScanner.next();

        if (patientHandler.getPatientById(patientId) && doctorHandler.getDoctorById(doctorId)) {
            if (checkDoctorAvailability(doctorId, appointmentDate, dbConnection)) {
                String insertQuery = "INSERT INTO appointment(patientId, doctorId, appointment_date) VALUES(?, ?, ?)";
                try (PreparedStatement stmt = dbConnection.prepareStatement(insertQuery)) {
                    stmt.setInt(1, patientId);
                    stmt.setInt(2, doctorId);
                    stmt.setString(3, appointmentDate);

                    int rowsInserted = stmt.executeUpdate();
                    if (rowsInserted > 0) {
                        System.out.println("✅ Appointment Booked Successfully!");
                    } else {
                        System.out.println("❌ Failed to Book Appointment!");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("⚠ Doctor not available on this date.");
            }
        } else {
            System.out.println("⚠ Either doctor or patient record not found.");
        }
    }

    public static boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection dbConnection) {
        String query = "SELECT COUNT(*) FROM appointment WHERE doctorId = ? AND appointment_date = ?";
        try (PreparedStatement stmt = dbConnection.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            stmt.setString(2, appointmentDate);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count == 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
