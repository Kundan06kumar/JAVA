public class EmailValidator {
    public static void main(String[] args) {
        String email = "student@gmail.com";

        String pattern = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (email.matches(pattern)) {
            System.out.println("Valid Email Format");
        } else {
            System.out.println("Invalid Email Format");
        }
    }
}
