package util;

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





}
