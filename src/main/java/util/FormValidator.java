package util;

import java.time.LocalDate;

public class FormValidator {

    /* Common Validation */

    public static boolean isEmpty(String value){
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidName(String name){
        return name != null && name.trim().matches("[a-zA-z ]+");
    }

    public static boolean isValidEmail(String email){
        return email != null && email.trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    public static boolean isValidPhone(String phone){
        return phone != null && phone.trim().matches("^07[0-9]{8}$");
    }

    public static boolean isValidAddress(String address){
        return address != null && !address.trim().isEmpty()
                && address.trim().matches("[\\p{L}\\p{N}\\s,./-]+");
    }

    public static boolean isValidInteger(String value){
        if (value == null || value.trim().isEmpty()){
            return false;
        }

        try {
            Integer.parseInt(value.trim());
                return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidDecimal(String value){
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        try {
            Double.parseDouble(value.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isPositiveNumber(String value){
        if(!isValidDecimal(value)){
            return false;
        }

        return Double.parseDouble(value.trim()) > 0;
    }

    public static boolean isNonNegativeNumber(String value) {
        if (!isValidDecimal(value)) {
            return false;
        }

        return Double.parseDouble(value.trim()) >= 0;
    }

    public static boolean isValidDate(LocalDate date){
        return date != null;
    }

    public static boolean isFutureDate(LocalDate date){
        return date != null && date.isAfter(LocalDate.now());
    }

    public static boolean isPastOrPresentDate(LocalDate date) {
        return date != null && !date.isAfter(LocalDate.now());
    }

    public static boolean isValidUsername(String username) {
        return username != null &&
                username.matches("^[a-zA-Z0-9_]{4,20}$");
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
                password.length() >= 8 &&
                !password.contains(" ");
    }

}
