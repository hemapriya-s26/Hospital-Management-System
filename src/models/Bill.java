package models;
public class Bill {

    private String patientId;
    private double consultationFee;
    private double medicineFee;
    private double testFee;
    private double totalAmount;

    public Bill() {
    }

    public Bill(String patientId,
                double consultationFee,
                double medicineFee,
                double testFee) {

        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
        this.testFee = testFee;
        calculateTotal();
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
        calculateTotal();
    }

    public double getMedicineFee() {
        return medicineFee;
    }

    public void setMedicineFee(double medicineFee) {
        this.medicineFee = medicineFee;
        calculateTotal();
    }

    public double getTestFee() {
        return testFee;
    }

    public void setTestFee(double testFee) {
        this.testFee = testFee;
        calculateTotal();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    private void calculateTotal() {
        totalAmount = consultationFee + medicineFee + testFee;
    }

    @Override
    public String toString() {
        return patientId + "," +
               consultationFee + "," +
               medicineFee + "," +
               testFee + "," +
               totalAmount;
    }
}