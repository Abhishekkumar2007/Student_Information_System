public class Validation {
    public static boolean isValidAge(int age) {
        return age > 0 && age < 100;
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}