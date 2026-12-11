public class PasswordMask {
    public static void main(String[] args) {
        String password = "Kundan123";

        String masked = "*".repeat(password.length());

        System.out.println("Original Length: " + password.length());
        System.out.println("Masked Password: " + masked);
    }
}
