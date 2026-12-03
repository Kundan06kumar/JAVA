public class EmailDomain {
    public static void main(String[] args) {
        String email = "kundan@gmail.com";

        int position = email.lastIndexOf('@');

        if (position > 0 && position < email.length() - 1) {
            String domain = email.substring(position + 1);
            System.out.println("Email Domain: " + domain);
        } else {
            System.out.println("Invalid Email");
        }
    }
}
