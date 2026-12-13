import java.util.Scanner;
import java.util.Random;

public class WordScramble {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String word = "COMPUTER";
        char[] letters = word.toCharArray();

        Random random = new Random();

        for (int i = 0; i < letters.length; i++) {
            int j = random.nextInt(letters.length);

            char temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
        }

        System.out.println("Unscramble: " + new String(letters));
        System.out.print("Your Answer: ");

        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase(word)) {
            System.out.println("Correct Answer!");
        } else {
            System.out.println("Wrong! Answer: " + word);
        }

        sc.close();
    }
}
