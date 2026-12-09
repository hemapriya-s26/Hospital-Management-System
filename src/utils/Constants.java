package utils;
public class Constants {

    // Application Details
    public static final String APP_NAME = "Hospital Management System";
    public static final String VERSION = "1.0";

    // Data Files
    public static final String PATIENT_FILE = "patients.txt";
    public static final String DOCTOR_FILE = "doctors.txt";
    public static final String ADMIN_FILE = "admins.txt";
    public static final String APPOINTMENT_FILE = "appointments.txt";
    public static final String BILL_FILE = "bills.txt";

    // Default Login Credentials
    public static final String DEFAULT_ADMIN_ID = "admin";
    public static final String DEFAULT_ADMIN_PASSWORD = "admin123";

    public static final String DEFAULT_DOCTOR_ID = "doctor";
    public static final String DEFAULT_DOCTOR_PASSWORD = "1234";

    // Window Size
    public static final int WINDOW_WIDTH = 900;
    public static final int WINDOW_HEIGHT = 600;

    private Constants() {
        // Prevent object creation
    }
}