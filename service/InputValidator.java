package service;

public class InputValidator {

    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]{3,}");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10,13}");
    }

    public static boolean isValidCity(String city) {
        return city != null && city.matches("[A-Za-z ]{3,}");
    }

    public static boolean isValidBloodGroup(String bg) {
        return bg != null &&
               bg.matches("A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-");
    }
}
