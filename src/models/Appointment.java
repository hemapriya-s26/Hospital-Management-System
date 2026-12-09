package models;
public class Appointment {

    private String patientId;
    private String doctorName;
    private String appointmentDate;
    private String appointmentTime;

    public Appointment() {
    }

    public Appointment(String patientId, String doctorName,
                       String appointmentDate, String appointmentTime) {

        this.patientId = patientId;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    @Override
    public String toString() {
        return patientId + "," +
               doctorName + "," +
               appointmentDate + "," +
               appointmentTime;
    }
}