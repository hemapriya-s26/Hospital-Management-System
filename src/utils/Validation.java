package utils;
public class Validation {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean isNumber(String text) {

        if (isEmpty(text)) {
            return false;
        }

        try {
            Integer.parseInt(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isPhoneNumber(String phone) {

        if (phone == null) {
            return false;
        }

        return phone.matches("\\d{10}");
    }

    public static boolean isValidAge(String age) {

        if (!isNumber(age)) {
            return false;
        }

        int value = Integer.parseInt(age);

        return value > 0 && value <= 120;
    }

    public static boolean isValidPatientId(String id) {
        return !isEmpty(id);
    }

    public static boolean isValidDoctorId(String id) {
        return !isEmpty(id);
    }

    public static boolean isValidAdminId(String id) {
        return !isEmpty(id);
    }

    public static boolean isValidPassword(String password) {
        return !isEmpty(password) && password.length() >= 4;
    }

    private Validation() {
        // Prevent object creation
    }
}