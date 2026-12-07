public class BinaryConverter {
    public static void main(String[] args) {
        int number = 25;
        StringBuilder binary = new StringBuilder();

        int temp = number;

        while (temp > 0) {
            binary.append(temp % 2);
            temp /= 2;
        }

        System.out.println("Binary: " +
            (number == 0 ? "0" : binary.reverse()));
    }
}
