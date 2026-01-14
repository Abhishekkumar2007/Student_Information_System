public class StudentManager {
    public static void main(String[] args) {
        Student student = StudentInformation.getStudentDetails();

        if (!Validation.isValidAge(student.age)) {
            System.out.println("Invalid Age!");
            return;
        }

        if (!Validation.isValidName(student.name)) {
            System.out.println("Invalid Name!");
            return;
        }

        System.out.println("\n--- Student Details ---");
        student.displayStudent();
    }
}